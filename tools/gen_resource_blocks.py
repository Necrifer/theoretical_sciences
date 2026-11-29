"""
1.4.2: generates the storage blocks listed in resource_blocks.py.

For every block: its registration (QHContentList, QHBlockSounds), blockstate, models, a 16 by 16 texture drawn from the
colours of its source item, its name and description, loot table, tags, and three recipes:
  * the Extreme Assembly Table, in the same 9 by 9 pattern as the Omnium Block: 40 of the resource around 41 others;
  * the Sintering Press: 9 of the resource into 1 block, cheaply (the vanilla rate);
  * a crafting grid: 1 block back into 9.
Run from the repository root:  python3 tools/gen_resource_blocks.py
"""
import collections, glob, json, os, random, re, sys

sys.path.insert(0, os.path.dirname(__file__))
from resource_blocks import BLOCKS
from PIL import Image

NS = "theoreticalsciences"
SRC = "src/main/resources/"
ASSETS = SRC + "assets/" + NS + "/"
DATA = SRC + "data/" + NS + "/"
JAVA = "src/main/java/com/theoreticalsciences/registry/"

# ---------------------------------------------------------------- extras for the Extreme Assembly Table
GROUPS = [
    # the Earth and the planets
    ["aluminium_ingot", "bloomery_steel_ingot", "lithium_ingot", "lithium_6_ingot", "corundum", "garnet", "peridot", "moissanite",
     "fluorspar", "raw_amber", "raw_pitchblende", "rich_copper_chunk", "rich_gold_chunk", "rich_iron_chunk", "ringwoodite", "bridgmanite",
     "fossil_fragment", "stromatolite_fragment", "organic_evaporite", "exoplanet_core_sample"],
    # stars and space
    ["interstellar_dust", "accretion_disk_fragment", "brown_dwarf_core", "degenerate_matter_chunk", "magnetar_crust_fragment",
     "cosmic_ray_shard", "pulsar_timing_crystal", "einstein_ring_lens", "frozen_photon", "stellar_iron_ingot", "hypernova_alloy_ingot",
     "metallic_hydrogen_ingot", "tidal_alloy_scrap", "primordial_ejecta", "fission_fragment_mix", "flerovium_ingot", "unbihexium_ingot"],
    # the Antiverse and the vacuum
    ["antigold_ingot", "antiiron_ingot", "raw_antigold", "raw_antiiron", "anticarbon_crystal", "antisilicon_shard", "mirror_alloy_ingot",
     "virtual_graviton", "virtual_monopole", "virtual_photon", "virtual_quark", "negative_mass_ingot", "retrocausal_crystal"],
    # the Bulk and mathematics
    ["dilaton_crystal", "kaluza_klein_shard", "moduli_crystal", "hypersphere_fragment", "euclidean_shard", "fractal_dust", "epsilon_dust",
     "prime_shard", "ordinal_shard", "cardinal_shard", "tautology_shard", "transcendental_crystal", "geodesic_thread", "diagonal_ingot",
     "crystalline_matrix_ingot"],
]
# the last metals: what they are already made beside
ENDGAME = {
    "apeiron_ingot": ["logos_thread", "pleroma_crystal", "transcendental_crystal", "law_crystal", "omnipotence_dust"],
    "omnipotent_ingot": ["pleroma_crystal", "transcendence_crystal", "logos_thread", "law_crystal", "apeiron_ingot"],
    "pure_concept_ingot": ["lex_prima", "distilled_axiom", "compiled_law", "logos_thread", "pleroma_crystal"],
    "transcendent_metal_ingot": ["law_crystal", "logos_thread", "cosmic_flux_coupler", "temporal_knot", "pleroma_crystal"],
}
PATTERN = ["IDIDIDIDI", "DICICICID", "ICIBIBICI", "DIBIAIBID", "ICIAZAICI", "DIBIAIBID", "ICIBIBICI", "DICICICID", "IDIDIDIDI"]


def extras(src):
    """Z (1), A (4), B (8), C (12), D (16): five neighbours of the same family, rarest first."""
    if src in ENDGAME:
        return ENDGAME[src]
    for g in GROUPS:
        if src in g:
            i = g.index(src)
            return [g[(i + k) % len(g)] for k in range(1, 6)]
    raise KeyError(src)


# ---------------------------------------------------------------- textures
def lum(c):
    return c[0] * 0.3 + c[1] * 0.59 + c[2] * 0.11


def palette(src):
    im = Image.open(ASSETS + "textures/item/" + src + ".png").convert("RGBA")
    w = im.size[0]
    w0 = min(w, im.size[1])
    a = lambda x, y: 0 <= x < w and 0 <= y < w0 and im.getpixel((x, y))[3] >= 128
    # the inside of the first frame only: the dark outline would make every block look burnt
    px = [im.getpixel((x, y))[:3] for y in range(w0) for x in range(w)
          if a(x, y) and a(x + 1, y) and a(x - 1, y) and a(x, y + 1) and a(x, y - 1)]
    s = Image.new("RGB", (len(px), 1))
    s.putdata(px)
    q = s.quantize(colors=6, method=Image.Quantize.MEDIANCUT)
    pc = q.getpalette()
    used = collections.Counter(q.get_flattened_data() if hasattr(q, 'get_flattened_data') else q.getdata())
    cols = sorted((tuple(pc[i * 3:i * 3 + 3]) for i in used), key=lum)
    # drop the outline (darkest) if there is enough else; spread to five shades, dark to light
    if len(cols) > 5:
        cols = cols[1:]
    while len(cols) < 5:
        cols.append(tuple(min(255, int(v * 1.25 + 12)) for v in cols[-1]))
    lo, hi = cols[0], cols[-1]
    if lum(hi) - lum(lo) < 70:                       # too flat: open the range up
        cols = [tuple(max(0, min(255, int(v * f))) for v in c) for c, f in zip(cols, (0.55, 0.8, 1.0, 1.18, 1.38))]
    return cols


def voronoi(rng, n, size=16):
    pts = [(rng.random() * size, rng.random() * size) for _ in range(n)]
    cell = [[0] * size for _ in range(size)]
    edge = [[False] * size for _ in range(size)]
    for y in range(size):
        for x in range(size):
            best = sorted(((min(abs(x + .5 - px), size - abs(x + .5 - px)) ** 2 + min(abs(y + .5 - py), size - abs(y + .5 - py)) ** 2, i)
                           for i, (px, py) in enumerate(pts)))
            cell[y][x] = best[0][1]
            edge[y][x] = best[1][0] - best[0][0] < 9
    return cell, edge


def texture(look, pal, seed):
    rng = random.Random(seed)
    p0, p1, p2, p3, p4 = pal
    im = Image.new("RGBA", (16, 16))
    put = lambda x, y, c: im.putpixel((x, y), c + (255,))
    if look in ("metal", "exotic"):
        for y in range(16):
            for x in range(16):
                c = p3 if rng.random() > 0.12 else rng.choice((p2, p4))
                if x in (0, 15) or y in (0, 15):
                    c = p1
                elif x == 1 or y == 1:
                    c = p4
                elif x == 14 or y == 14:
                    c = p2
                elif y == 7:
                    c = p2                       # the seam between two cast plates
                elif y == 8:
                    c = p4
                put(x, y, c)
        if look == "exotic":                         # a glowing lattice runs through the strange metals
            for y in range(2, 14):
                for x in range(2, 14):
                    if (x + y) % 6 == 0 and y not in (7, 8):
                        put(x, y, p4)
        for x, y in ((3, 3), (12, 3), (3, 11), (12, 11)):  # rivets
            put(x, y, p4)
            put(x + 1, y + 1, p1)
    elif look == "gem":
        for y in range(16):
            for x in range(16):
                c = p3 if rng.random() > 0.1 else p2
                if (x + y) % 6 == 0:
                    c = p4
                elif (x - y) % 6 == 0:
                    c = p2
                if x in (0, 15) or y in (0, 15):
                    c = p1
                elif (x == 1 or y == 1) and c != p2:
                    c = p4
                put(x, y, c)
    elif look in ("crystal", "raw"):
        cell, edge = voronoi(rng, 7 if look == "crystal" else 9)
        shade = {i: rng.choice((p2, p3, p3, p4) if look == "crystal" else (p2, p2, p3, p3)) for i in range(10)}
        for y in range(16):
            for x in range(16):
                c = shade[cell[y][x]]
                if edge[y][x]:
                    c = p1
                elif look == "raw" and rng.random() < 0.18:
                    c = rng.choice((p2, p4))
                elif look == "crystal" and (x + 2 * y) % 7 == 0:
                    c = p4                       # the bright cleavage planes
                put(x, y, c)
        # light from the top left on each lump
        for y in range(1, 16):
            for x in range(1, 16):
                if not edge[y][x] and edge[y - 1][x] and look == "raw":
                    put(x, y, p3 if shade[cell[y][x]] != p3 else p4)
    elif look == "dust":
        for y in range(16):
            for x in range(16):
                r = rng.random()
                put(x, y, p1 if r < 0.12 else p2 if r < 0.42 else p3 if r < 0.85 else p4)
    elif look == "organic":
        off = [rng.randint(0, 1) for _ in range(16)]
        for y in range(16):
            for x in range(16):
                band = (y + off[x] + (1 if (x // 4) % 2 else 0)) // 2 % 4
                c = (p1, p2, p3, p4)[band]
                if rng.random() < 0.1:
                    c = rng.choice((p1, p2, p3))
                put(x, y, c)
    return im


# ---------------------------------------------------------------- write everything
def dump(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(obj, f, indent=2, ensure_ascii=False)
        f.write("\n")


def tag_add(path, values):
    d = json.load(open(path, encoding="utf-8")) if os.path.exists(path) else {"replace": False, "values": []}
    for v in values:
        if v not in d["values"]:
            d["values"].append(v)
    dump(path, d)


def main():
    lang_path = ASSETS + "lang/en_us.json"
    lang = json.load(open(lang_path, encoding="utf-8"))
    names = lambda t: {v for v in json.load(open(DATA + "tags/item/" + t + ".json"))["values"] if isinstance(v, str)}
    radio = names("radioactive") | names("strongly_radioactive")
    magnetic = names("ferromagnetic") | {NS + ":rich_iron_chunk"}
    defs, sounds = [], collections.defaultdict(list)
    pick, iron, diamond, storage, hot, mag = [], [], [], [], [], []
    for bid, src, tag, name, look, sound, tool, light, lore in BLOCKS:
        full = NS + ":" + bid
        hardness = "5.0F" if tool == "iron" else "8.0F"
        defs.append(f'        new BlockDef("{bid}", "simple", {light}, {hardness}, "{tool}", ""),          // 1.4.2 storage block')
        sounds[sound].append(bid)
        dump(ASSETS + f"blockstates/{bid}.json", {"variants": {"": {"model": f"{NS}:block/{bid}"}}})
        dump(ASSETS + f"models/block/{bid}.json", {"parent": "minecraft:block/cube_all", "textures": {"all": f"{NS}:block/{bid}"}})
        dump(ASSETS + f"models/item/{bid}.json", {"parent": f"{NS}:block/{bid}"})
        texture(look, palette(src), sum(map(ord, bid))).save(ASSETS + f"textures/block/{bid}.png")
        lang[f"block.{NS}.{bid}"] = name
        lang[f"block.{NS}.{bid}.lore"] = lore
        dump(DATA + f"loot_table/blocks/{bid}.json", {"type": "minecraft:block", "pools": [{"rolls": 1, "entries": [{"type": "minecraft:item", "name": full}],
                                                                                         "conditions": [{"condition": "minecraft:survives_explosion"}]}]})
        ing = {"tag": tag} if tag else {"item": NS + ":" + src}
        z, a, b, c, d = extras(src)
        key = {"I": ing, "Z": {"item": NS + ":" + z}, "A": {"item": NS + ":" + a}, "B": {"item": NS + ":" + b},
               "C": {"item": NS + ":" + c}, "D": {"item": NS + ":" + d}}
        dump(DATA + f"recipe/extreme/{bid}.json", {"type": NS + ":extreme_shaped", "pattern": PATTERN, "key": key, "result": {"id": full, "count": 1}})
        dump(DATA + f"recipe/sintering/{bid}.json", {"type": NS + ":sintering", "item_inputs": [dict(ing, count=9)],
                                                      "item_outputs": [{"id": full, "count": 1}], "energy": 64, "duration": 80, "unscaled": True})
        dump(DATA + f"recipe/crafting/{bid}_unpacked.json", {"type": "minecraft:crafting_shapeless", "category": "misc", "ingredients": [{"item": full}],
                                                              "result": {"id": NS + ":" + src, "count": 9}})
        pick.append(full)
        (iron if tool == "iron" else diamond).append(full)
        storage.append(full)
        mat = bid[:-6]
        tag_add(SRC + f"data/c/tags/block/storage_blocks/{mat}.json", [full])
        tag_add(SRC + f"data/c/tags/item/storage_blocks/{mat}.json", [full])
        if NS + ":" + src in radio:
            hot.append(full)
        if NS + ":" + src in magnetic:
            mag.append(full)
    tag_add(SRC + "data/minecraft/tags/block/mineable/pickaxe.json", pick)
    tag_add(SRC + "data/minecraft/tags/block/needs_iron_tool.json", iron)
    tag_add(SRC + "data/minecraft/tags/block/needs_diamond_tool.json", diamond)
    tag_add(SRC + "data/c/tags/block/storage_blocks.json", storage)
    tag_add(SRC + "data/c/tags/item/storage_blocks.json", storage)
    tag_add(DATA + "tags/item/strongly_radioactive.json", hot)
    tag_add(DATA + "tags/item/ferromagnetic.json", mag)
    with open(lang_path, "w", encoding="utf-8") as f:
        json.dump(lang, f, indent=1, ensure_ascii=False)
        f.write("\n")
    # registrations
    p = JAVA + "QHContentList.java"
    s = open(p, encoding="utf-8").read()
    anchor = '        new BlockDef("void_lattice_block", "simple", 3, 8.0F, "diamond", ""),\n'
    if '// 1.4.2 storage block' not in s:
        s = s.replace(anchor, anchor + "\n".join(defs) + "\n", 1)
        open(p, "w", encoding="utf-8").write(s)
    p = JAVA + "QHBlockSounds.java"
    s = open(p, encoding="utf-8").read()
    if "1.4.2 storage blocks" not in s:
        lines = []
        for snd, ids in sorted(sounds.items()):
            lines.append("            case " + ", ".join(f'"{i}"' for i in ids) + f" -> SoundType.{snd};          // 1.4.2 storage blocks")
        s = s.replace("        return switch (id) {\n", "        return switch (id) {\n" + "\n".join(lines) + "\n", 1)
        open(p, "w", encoding="utf-8").write(s)
    print(len(BLOCKS), "blocks")


if __name__ == "__main__":
    main()
