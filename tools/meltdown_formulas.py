"""
1.4.2: the formula each machine asks before it will melt down on purpose.

Every machine that can fail (it has a tuning profile) gets one equation from the science it runs on. Each time the
screen opens, the inputs are drawn at random inside their ranges and rounded as shown, the answer is worked out from
those shown values, and anything within 1 % (or within "abs", for answers that can be near zero) counts.

Row: machine id, concept (one plain sentence), what to find, unit of the answer, display lhs, display rhs (the FORM
notation the consoles typeset: tokens separated by spaces), expression (the physics model grammar, over the var ids),
vars: (id, display symbol, name, unit, min, max, decimals[, extra])
  extra may hold "below": "<var id>" (an integer drawn below that one) or "abs" for the answer's absolute tolerance.
gen writes src/main/resources/data/theoreticalsciences/ts_meltdown/formulas.json
"""
import json, os

F = []


def f(machine, concept, ask, unit, lhs, rhs, expr, vars, abs_tol=0.0):
    F.append({"machine": machine, "concept": concept, "ask": ask, "unit": unit, "lhs": lhs, "rhs": rhs, "expr": expr,
              "abs": abs_tol,
              "vars": [dict(zip(("id", "sym", "name", "unit", "min", "max", "dp"), v[:7]), **(v[7] if len(v) > 7 else {})) for v in vars]})


# ---------------------------------------------------------------- the deep physics machines
f("quark_gluon_collider", "Two beams meet head on; the energy free to make new particles is the centre of mass energy.",
  "the collision energy √s", "GeV", "sqrt ( s )", "2 * sqrt ( E _ 1 * E _ 2 )", "2*sqrt(E1*E2)",
  [("E1", "E _ 1", "energy of beam one", "GeV", 450, 6800, 0), ("E2", "E _ 2", "energy of beam two", "GeV", 450, 6800, 0)])
f("dark_matter_collector", "Stars orbit a galaxy as fast as the dark matter halo inside their orbit pulls them.",
  "the orbital speed v", "km/s", "v", "sqrt ( G * M / r )", "sqrt(G*M/r)",
  [("G", "G", "gravitational constant", "kpc·(km/s)²/M☉", 4.3009e-6, 4.3009e-6, 0, {"sig": 5}),
   ("M", "M", "halo mass inside the orbit", "M☉", 1e11, 2e12, 0, {"sig": 3}), ("r", "r", "orbit radius", "kpc", 5, 50, 1)])
f("kugelblitz_chamber", "Light packed tightly enough becomes a black hole; its horizon is the Schwarzschild radius.",
  "the Schwarzschild radius rₛ", "km", "r _ s", "2 * G * M / c ^ 2", "2*k*M",
  [("k", "G / c ^ 2", "gravity over light speed squared", "km/M☉", 1.477, 1.477, 3),
   ("M", "M", "mass of the trapped light (E/c²)", "M☉", 1, 50, 1)])
f("penrose_ergosphere", "A spinning black hole drags space round with it; up to this fraction of a mass can be won back as energy.",
  "the largest efficiency η", "(a fraction)", "η", "1 - sqrt ( ( 1 + sqrt ( 1 - a ^ 2 ) ) / 2 )", "1 - sqrt((1 + sqrt(1 - a^2))/2)",
  [("a", "a", "spin of the hole (0 to 1)", "", 0.5, 0.99, 2)])
f("white_hole_emitter", "A white hole is a black hole run backwards; both glow at the Hawking temperature, colder the heavier they are.",
  "the Hawking temperature T", "nK", "T", "ħ * c ^ 3 / ( 8 * π * G * M * k _ B )", "K/M",
  [("K", "ħ * c ^ 3 / ( 8 * π * G * k _ B )", "the constants together", "nK·M☉", 61.7, 61.7, 1), ("M", "M", "mass", "M☉", 1, 30, 1)])
f("tesseract_assembler", "A cube in n dimensions has n edges at each of its 2ⁿ corners, each edge shared by two corners.",
  "the number of edges", "edges", "E", "n * 2 ^ ( n - 1 )", "n*2^(n-1)", [("n", "n", "dimensions", "", 3, 12, 0)])
f("multiverse_rift", "Momentum around a tiny hidden dimension comes in steps: a tower of heavier copies of each particle.",
  "the mass energy of level n", "MeV", "m _ n * c ^ 2", "n * ħ * c / R", "n*hc/R",
  [("n", "n", "level of the tower", "", 1, 5, 0), ("hc", "ħ * c", "Planck's constant times light speed", "MeV·fm", 197.3, 197.3, 1),
   ("R", "R", "radius of the hidden dimension", "fm", 0.1, 2, 2)])
f("universe_forge", "A universe expanding at rate H is flat only at the critical density.",
  "the critical density ρ_c", "10⁻²⁵ kg/m³", "ρ _ c", "3 * H ^ 2 / ( 8 * π * G )", "3*H^2/(8*pi*G)",
  [("H", "H", "expansion rate", "10⁻¹⁸ 1/s", 1.5, 2.5, 2), ("G", "G", "gravitational constant", "10⁻¹¹ m³/(kg·s²)", 6.674, 6.674, 3)])
f("matrioshka_brain", "Erasing one bit of memory costs at least this much heat: the Landauer limit.",
  "the energy per bit erased", "10⁻²³ J", "E", "k _ B * T * ln ( 2 )", "k*T*ln(2)",
  [("k", "k _ B", "Boltzmann's constant", "10⁻²³ J/K", 1.381, 1.381, 3), ("T", "T", "temperature of the shell", "K", 3, 300, 0)])
f("dyson_array", "A star's light spreads over a sphere; a collector at distance d gets this much per square metre.",
  "the flux F", "10⁴ W/m²", "F", "L / ( 4 * π * r ^ 2 )", "L/(4*pi*d^2)",
  [("L", "L", "luminosity of the star", "10²⁶ W", 1, 10, 2), ("d", "r", "distance from the star", "10¹¹ m", 0.5, 3, 2)])
f("annihilation_reactor", "Matter meeting the same mass of antimatter turns all of both into energy.",
  "the energy released", "10¹⁶ J", "E", "2 * m * c ^ 2", "2*m*c2",
  [("m", "m", "mass of antimatter", "kg", 0.001, 0.5, 3), ("c2", "c ^ 2", "light speed squared", "10¹⁶ m²/s²", 8.988, 8.988, 3)])
f("neutron_star_forge", "A neutron star packs more than the Sun's mass into a ball the size of a city.",
  "the mean density ρ", "10¹⁸ kg/m³", "ρ", "M / ( 4 / 3 * π * R ^ 3 )", "M/(4/3*pi*R^3)",
  [("M", "M", "mass", "10³⁰ kg", 2.4, 4.4, 2), ("R", "R", "radius", "10⁴ m", 1.0, 1.4, 2)])
f("wormhole_projector", "Holding a wormhole's throat open takes negative mass, more the wider the throat.",
  "the size of the negative mass needed", "10²⁶ kg", "M", "c ^ 2 * b / ( 2 * G )", "k*b",
  [("k", "c ^ 2 / ( 2 * G )", "light speed squared over twice G", "10²⁶ kg/m", 6.733, 6.733, 3), ("b", "b", "throat radius", "m", 0.5, 10, 2)])
f("causality_loop_engine", "A clock flown round a loop at speed v ages less than one left behind.",
  "the time the moving clock shows", "s", "τ", "t * sqrt ( 1 - β ^ 2 )", "t*sqrt(1 - b^2)",
  [("t", "t", "time for the clock left behind", "s", 10, 1000, 0), ("b", "β", "speed as a fraction of light", "", 0.5, 0.999, 3)])
f("dark_energy_siphon", "Matter slows the universe's expansion and dark energy speeds it up; a negative q means it is speeding up.",
  "the deceleration parameter q", "", "q", "Ω _ m / 2 - Ω _ Λ", "Om/2 - OL",
  [("Om", "Ω _ m", "matter fraction", "", 0.2, 0.4, 2), ("OL", "Ω _ Λ", "dark energy fraction", "", 0.6, 0.8, 2)], abs_tol=0.005)
f("reality_compiler", "No computer of mass m can process more than mc²/h bits a second: Bremermann's limit.",
  "the largest rate of computation", "10⁵⁰ bits/s", "R", "m * c ^ 2 / h", "m*k",
  [("m", "m", "mass of the computer", "kg", 0.001, 1, 3), ("k", "c ^ 2 / h", "light speed squared over Planck's constant", "10⁵⁰ 1/(kg·s)", 1.356, 1.356, 3)])
f("axiomatic_breach_engine", "Every way to answer true or false for each row of an n input truth table is its own logical rule.",
  "how many different rules there are", "", "N", "2 ^ ( 2 ^ n )", "2^(2^n)", [("n", "n", "inputs", "", 1, 4, 0)])
f("omnilex_engine", "The fine structure constant sets how strongly light and charge couple; the Omnilex rewrites it by changing the charge.",
  "the coupling α", "10⁻³", "α", "e ^ 2 / ( 4 * π * ε _ 0 * ħ * c )", "1000*e^2/(4*pi*eps*hb*c)",
  [("e", "e", "charge of the electron here", "10⁻¹⁹ C", 1.0, 2.5, 3), ("eps", "ε _ 0", "vacuum permittivity", "10⁻¹² F/m", 8.854, 8.854, 3),
   ("hb", "ħ", "reduced Planck constant", "10⁻³⁴ J·s", 1.055, 1.055, 3), ("c", "c", "light speed", "10⁸ m/s", 2.998, 2.998, 3)])
f("femtoscale_assembly_line", "A nucleus is about as big as the cube root of its nucleon count: its nucleons pack like marbles.",
  "the radius of the nucleus R", "fm", "R", "r _ 0 * A ^ ( 1 / 3 )", "r0*A^(1/3)",
  [("r0", "r _ 0", "radius per nucleon", "fm", 1.2, 1.2, 1), ("A", "A", "nucleons", "", 1, 250, 0)])
f("stellar_plasma_crucible", "Temperature in a plasma is energy per particle; fusion people count it in keV.",
  "the thermal energy k_B·T", "keV", "E", "k _ B * T", "k*T",
  [("k", "k _ B", "Boltzmann's constant", "keV/K", 8.617e-8, 8.617e-8, 0, {"sig": 4}), ("T", "T", "temperature", "K", 1e7, 1.5e8, 0, {"sig": 3})])
f("fractionation_spire", "The Fenske equation gives the fewest stages a column needs for the purity wanted at each end.",
  "the minimum number of stages N", "", "N", "ln ( x _ D / ( 1 - x _ D ) * ( 1 - x _ B ) / x _ B ) / ln ( α )",
  "ln(xD/(1 - xD)*(1 - xB)/xB)/ln(a)",
  [("xD", "x _ D", "light fraction in the top product", "", 0.9, 0.99, 2), ("xB", "x _ B", "light fraction in the bottom product", "", 0.01, 0.1, 2),
   ("a", "α", "relative volatility", "", 1.5, 4, 2)])
f("synchrotron", "A magnet of field B bends a beam round a ring of radius ρ only if its momentum matches.",
  "the beam momentum p", "GeV/c", "p", "0.2998 * B * ρ", "0.2998*B*rho",
  [("B", "B", "dipole field", "T", 1, 8, 1), ("rho", "ρ", "bending radius", "m", 10, 1000, 0)])
f("transcendent_plasma_forge", "Electrons in a plasma ring at the plasma frequency, set only by how many there are.",
  "the plasma frequency fₚ", "GHz", "f _ p", "8.98 * sqrt ( n _ e )", "8.98*sqrt(n)",
  [("n", "n _ e", "electron density", "10¹⁸ 1/m³", 0.1, 100, 1)])
f("concept_compressor", "Shannon's entropy is the fewest bits per symbol a message can be squeezed into.",
  "the entropy H", "bits per symbol", "H", "- ( p * ln ( p ) + ( 1 - p ) * ln ( 1 - p ) ) / ln ( 2 )",
  "-(p*ln(p) + (1 - p)*ln(1 - p))/ln(2)", [("p", "p", "chance of the rarer symbol", "", 0.05, 0.5, 2)])
f("eye_of_the_horizon", "The area of an event horizon grows with the square of the mass, and never shrinks.",
  "the horizon area A", "km²", "A", "16 * π * ( G * M / c ^ 2 ) ^ 2", "16*pi*(k*M)^2",
  [("k", "G / c ^ 2", "gravity over light speed squared", "km/M☉", 1.477, 1.477, 3), ("M", "M", "mass", "M☉", 1, 100, 1)])
f("nuclide_forge", "A nucleus weighs less than its parts; the missing mass is the binding energy.",
  "the binding energy E", "MeV", "E", "Δm * c ^ 2", "md*c2",
  [("md", "Δm", "mass defect", "u", 0.01, 0.5, 3), ("c2", "c ^ 2", "light speed squared", "MeV/u", 931.5, 931.5, 1)])
f("mirror_foundry", "A magnetic mirror traps charges bouncing between strong fields; those moving too straight escape through the loss cone.",
  "the fraction lost through the loss cone", "(a fraction)", "f", "1 - sqrt ( 1 - B _ min / B _ max )", "1 - sqrt(1 - Bmin/Bmax)",
  [("Bmin", "B _ min", "field in the middle", "T", 0.5, 2, 2), ("Bmax", "B _ max", "field at the mirrors", "T", 3, 20, 1)])
f("evolution_engine", "With random mating, the share of carriers of two different versions of a gene is 2pq.",
  "the fraction of heterozygotes H", "(a fraction)", "H", "2 * p * ( 1 - p )", "2*p*(1 - p)", [("p", "p", "frequency of one allele", "", 0.05, 0.95, 2)])
f("abiogenesis_crucible", "Warming a mix speeds its reactions by the Arrhenius factor; life's first chemistry ran faster in warm pools.",
  "how many times faster the reaction runs", "×", "k _ 2 / k _ 1", "exp ( E _ a / R * ( 1 / T _ 1 - 1 / T _ 2 ) )",
  "exp(Ea/R*(1/T1 - 1/T2))",
  [("Ea", "E _ a", "activation energy", "kJ/mol", 40, 120, 0), ("R", "R", "gas constant", "kJ/(mol·K)", 0.008314, 0.008314, 6),
   ("T1", "T _ 1", "cool temperature", "K", 280, 300, 0), ("T2", "T _ 2", "warm temperature", "K", 310, 370, 0)])
f("research_nexus", "A result counts as real when it stands many standard errors away from what chance would give.",
  "the z score", "", "z", "( x - μ ) / ( σ / sqrt ( n ) )", "(x - mu)/(s/sqrt(n))",
  [("x", "x", "measured mean", "", 10.5, 12, 2), ("mu", "μ", "mean expected by chance", "", 9, 10, 2),
   ("s", "σ", "spread of single measurements", "", 1, 3, 2), ("n", "n", "measurements", "", 10, 100, 0)])
f("vacuum_harvester", "Two mirrors close together shut out vacuum fluctuations between them and are pushed together: the Casimir pressure.",
  "the Casimir pressure P", "mPa", "P", "π ^ 2 * ħ * c / ( 240 * a ^ 4 )", "K/a^4",
  [("K", "π ^ 2 * ħ * c / 240", "the constants together", "mPa·µm⁴", 1.3, 1.3, 3), ("a", "a", "gap between the plates", "µm", 0.1, 1, 2)])
f("pleroma_reconstitutor", "Endless halving and adding still makes a finite whole: the sum of a geometric series.",
  "the sum of the endless series S", "", "S", "a / ( 1 - r )", "a/(1 - r)",
  [("a", "a", "first term", "", 1, 10, 1), ("r", "r", "ratio between terms", "", 0.1, 0.9, 2)])
f("essence_distillery", "Vapour over a boiling mix is richer in the more volatile part; this is why distilling works.",
  "the volatile part's share in the vapour y", "(a fraction)", "y", "α * x / ( 1 + ( α - 1 ) * x )", "a*x/(1 + (a - 1)*x)",
  [("a", "α", "relative volatility", "", 1.5, 5, 2), ("x", "x", "its share in the liquid", "", 0.1, 0.9, 2)])
f("inflation_chamber", "Cosmic inflation stretched space by a huge factor; cosmologists count it in e foldings.",
  "the number of e foldings N", "", "N", "ln ( 10 ^ k )", "ln(10^k)", [("k", "k", "the stretch is 10 to the power of", "", 20, 30, 0)])
f("entropy_horizon", "Heat flowing from hot to cold always raises the total entropy: the second law.",
  "the entropy gained ΔS", "kJ/K", "ΔS", "Q / T _ c - Q / T _ h", "Q/Tc - Q/Th",
  [("Q", "Q", "heat that flows", "kJ", 10, 500, 0), ("Th", "T _ h", "hot side", "K", 500, 1000, 0), ("Tc", "T _ c", "cold side", "K", 250, 450, 0)])
f("anomaly_containment_ward", "An outbreak stops growing once enough are immune that each case infects fewer than one other.",
  "the herd immunity threshold", "(a fraction)", "p _ c", "1 - 1 / R _ 0", "1 - 1/R0", [("R0", "R _ 0", "basic reproduction number", "", 1.5, 18, 1)])
f("anomaly_resolution_engine", "Unchecked, a growing outbreak doubles in a fixed time, over and over.",
  "the count after time t", "", "N", "N _ 0 * 2 ^ ( t / T _ 2 )", "N0*2^(t/Td)",
  [("N0", "N _ 0", "starting count", "", 10, 100, 0), ("t", "t", "time passed", "h", 1, 48, 0), ("Td", "T _ 2", "doubling time", "h", 2, 12, 1)])
f("tectonic_press", "Rock deep down carries the weight of all the rock above it: the lithostatic pressure.",
  "the pressure P", "Pa", "P", "ρ * g * h", "rho*g*h",
  [("rho", "ρ", "rock density", "kg/m³", 2700, 3300, 0), ("g", "g", "gravity", "m/s²", 9.81, 9.81, 2), ("h", "h", "depth", "m", 1000, 100000, 0)])
f("deep_drilling_rig", "The ground warms steadily with depth: the geothermal gradient.",
  "the temperature at depth z", "°C", "T", "T _ 0 + G * z", "T0 + G*z",
  [("T0", "T _ 0", "temperature at the surface", "°C", 10, 25, 1), ("G", "G", "geothermal gradient", "°C/km", 20, 35, 1), ("z", "z", "depth", "km", 1, 12, 1)])
f("gas_centrifuge_cascade", "Spinning gas flings the heavier isotope outwards; each stage enriches it by this factor.",
  "the separation factor α", "", "α", "exp ( ( M _ 2 - M _ 1 ) * v ^ 2 / ( 2 * R * T ) )", "exp((M2 - M1)*v^2/(2*R*T))",
  [("M2", "M _ 2", "molar mass of the heavy molecule", "kg/mol", 0.352, 0.352, 3), ("M1", "M _ 1", "molar mass of the light molecule", "kg/mol", 0.349, 0.349, 3),
   ("v", "v", "rotor wall speed", "m/s", 500, 700, 0), ("R", "R", "gas constant", "J/(mol·K)", 8.314, 8.314, 3), ("T", "T", "gas temperature", "K", 300, 320, 0)])
f("molten_salt_reactor", "The four factor formula: neutrons born, lost and multiplied each generation; above 1 the chain grows.",
  "the multiplication factor k", "", "k", "η * f * p * ε", "eta*f*p*eps",
  [("eta", "η", "neutrons per absorption in fuel", "", 1.9, 2.1, 3), ("f", "f", "thermal utilisation", "", 0.7, 0.95, 3),
   ("p", "p", "resonance escape chance", "", 0.6, 0.9, 3), ("eps", "ε", "fast fission factor", "", 1.0, 1.05, 3)])
f("mhd_generator", "Hot conducting gas pushed through a magnet drives a current directly, no turbine needed.",
  "the power per cubic metre", "W/m³", "P", "σ * u ^ 2 * B ^ 2 * k * ( 1 - k )", "s*u^2*B^2*k*(1 - k)",
  [("s", "σ", "gas conductivity", "S/m", 10, 100, 0), ("u", "u", "flow speed", "m/s", 500, 1500, 0), ("B", "B", "field", "T", 2, 6, 1),
   ("k", "k", "load factor", "", 0.5, 0.9, 2)])
f("eschaton_foundry", "If dark energy grows stronger in time (w below −1), the universe ends in a Big Rip after this long.",
  "the time left until the Big Rip", "Gyr", "t _ rip", "2 / 3 * t _ H / ( abs ( 1 + w ) * sqrt ( 1 - Ω _ m ) )",
  "2/3*tH/(abs(1 + w)*sqrt(1 - Om))",
  [("tH", "t _ H", "Hubble time", "Gyr", 13, 15, 1), ("w", "w", "dark energy's equation of state", "", -1.5, -1.05, 2),
   ("Om", "Ω _ m", "matter fraction", "", 0.25, 0.35, 2)])
# ---------------------------------------------------------------- instruments and the 1.0 to 1.3 machines
f("reflecting_telescope", "Light through a round mirror blurs into rings; two stars closer than this angle merge.",
  "the smallest angle resolved θ", "nrad", "θ", "1.22 * λ / D", "1.22*lam/D",
  [("lam", "λ", "wavelength", "nm", 400, 700, 0), ("D", "D", "mirror diameter", "m", 0.1, 10, 2)])
f("solar_furnace", "Concentrated sunlight heats its target until it radiates away as fast as it receives.",
  "the highest temperature T", "K", "T", "( C * S / σ ) ^ ( 1 / 4 )", "(C*S/(sig*1e-8))^0.25",
  [("C", "C", "concentration ratio", "", 100, 10000, 0), ("S", "S", "sunlight", "W/m²", 1361, 1361, 0),
   ("sig", "σ", "Stefan Boltzmann constant", "10⁻⁸ W/(m²·K⁴)", 5.67, 5.67, 2)])
f("radio_telescope", "Hydrogen's 21 cm line arrives shifted when its cloud moves: the Doppler effect.",
  "the cloud's speed away from us v", "km/s", "v", "c * ( f _ 0 - f ) / f _ 0", "c*(f0 - f)/f0",
  [("c", "c", "light speed", "km/s", 299792, 299792, 0), ("f0", "f _ 0", "rest frequency", "MHz", 1420.406, 1420.406, 3),
   ("f", "f", "frequency received", "MHz", 1418, 1422, 3)], abs_tol=1.0)
f("x_ray_diffractometer", "X rays reflect strongly off crystal planes only at angles where the waves line up: Bragg's law.",
  "the spacing of the planes s", "nm", "s", "n * λ / ( 2 * sin ( θ ) )", "n*lam/(2*sin(th*pi/180))",
  [("n", "n", "order of the reflection", "", 1, 3, 0), ("lam", "λ", "X ray wavelength", "nm", 0.07, 0.2, 3), ("th", "θ", "angle", "degrees", 10, 80, 1)])
f("crystal_growth_furnace", "A growing crystal pushes impurities into the melt, so the last part to freeze is the dirtiest (the Scheil equation).",
  "the impurity in the solid C_s", "ppm", "C _ s", "k * C _ 0 * ( 1 - f ) ^ ( k - 1 )", "k*C0*(1 - fs)^(k - 1)",
  [("k", "k", "segregation coefficient", "", 0.1, 0.9, 2), ("C0", "C _ 0", "impurity in the melt", "ppm", 1, 10, 1),
   ("fs", "f", "fraction frozen so far", "", 0.1, 0.9, 2)])
f("optical_workshop", "A lens's power comes from its glass and how strongly its two faces curve: the lensmaker's equation.",
  "the focal length f", "cm", "f", "1 / ( ( n - 1 ) * ( 1 / R _ 1 - 1 / R _ 2 ) )", "1/((n - 1)*(1/R1 - 1/R2))",
  [("n", "n", "refractive index", "", 1.4, 1.9, 2), ("R1", "R _ 1", "curvature of the first face", "cm", 5, 50, 1),
   ("R2", "R _ 2", "curvature of the second face", "cm", -50, -5, 1)])
f("laser_interferometer", "A passing gravitational wave stretches each arm by a tiny fraction h, the strain.",
  "the change in arm length ΔL", "10⁻¹⁸ m", "ΔL", "h * L", "h*L",
  [("h", "h", "strain", "10⁻²¹", 0.5, 5, 2), ("L", "L", "arm length", "km", 3, 40, 1)])
f("pound_rebka_tower", "Light climbing out of gravity loses a little frequency: the gravitational redshift.",
  "the fractional shift Δf/f", "10⁻¹⁵", "Δf / f", "g * h / c ^ 2", "g*h/(c2*10)",
  [("g", "g", "gravity", "m/s²", 9.81, 9.81, 2), ("h", "h", "height of the tower", "m", 10, 100, 1), ("c2", "c ^ 2", "light speed squared", "10¹⁶ m²/s²", 8.988, 8.988, 3)])
f("brownian_microscope", "A speck in water jitters from molecules hitting it; Einstein linked its spread to temperature.",
  "the diffusion coefficient D", "µm²/s", "D", "k _ B * T / ( 6 * π * η * r )", "k*1e-23*T/(6*pi*eta*1e-3*r*1e-6)*1e12",
  [("k", "k _ B", "Boltzmann's constant", "10⁻²³ J/K", 1.381, 1.381, 3), ("T", "T", "temperature", "K", 280, 320, 0),
   ("eta", "η", "viscosity", "mPa·s", 0.5, 2, 2), ("r", "r", "speck radius", "µm", 0.1, 2, 2)])
f("monte_carlo_engine", "Estimating π with N random darts at a square, the error shrinks like one over √N.",
  "the standard error of the estimate σ", "", "σ", "4 * sqrt ( p * ( 1 - p ) / N )", "4*sqrt(p*(1 - p)/N)",
  [("p", "p", "chance a dart lands in the circle (π/4)", "", 0.7854, 0.7854, 4), ("N", "N", "darts thrown", "", 100, 1000000, 0)])
f("cyclotron", "A charge in a magnetic field circles at the same frequency whatever its speed: the cyclotron frequency.",
  "the cyclotron frequency f", "MHz", "f", "q * B / ( 2 * π * m )", "qm*B/(2*pi)",
  [("qm", "q / m", "charge over mass (a proton)", "10⁶ C/kg", 95.79, 95.79, 2), ("B", "B", "field", "T", 0.5, 3, 2)])
f("tesla_coil", "A coil and a capacitor pass energy back and forth at one resonant frequency.",
  "the resonant frequency f", "kHz", "f", "1 / ( 2 * π * sqrt ( L * C ) )", "1/(2*pi*sqrt(L*1e-3*C*1e-9))/1000",
  [("L", "L", "inductance", "mH", 1, 100, 1), ("C", "C", "capacitance", "nF", 0.1, 10, 2)])
f("neutron_interferometer", "A moving neutron is also a wave, with a wavelength set by its momentum (de Broglie).",
  "the neutron's wavelength λ", "nm", "λ", "h / ( m * v )", "h*1e-34/(m*1e-27*v)*1e9",
  [("h", "h", "Planck's constant", "10⁻³⁴ J·s", 6.626, 6.626, 3), ("m", "m", "neutron mass", "10⁻²⁷ kg", 1.675, 1.675, 3),
   ("v", "v", "neutron speed", "m/s", 500, 3000, 0)])
f("analog_black_hole", "Flowing fluid faster than its own sound speed traps sound like a horizon traps light.",
  "the speed of sound c", "m/s", "c", "sqrt ( γ * R * T / M )", "sqrt(g*R*T/M)",
  [("g", "γ", "heat capacity ratio", "", 1.3, 1.67, 2), ("R", "R", "gas constant", "J/(mol·K)", 8.314, 8.314, 3),
   ("T", "T", "temperature", "K", 200, 400, 0), ("M", "M", "molar mass", "kg/mol", 0.004, 0.044, 3)])
f("accretion_disk_reactor", "Matter falling into a black hole shines away a fraction η of its mass energy.",
  "the luminosity L", "10³¹ W", "L", "η * ṁ * c ^ 2", "eta*Md*c2",
  [("eta", "η", "efficiency", "", 0.06, 0.42, 2), ("Md", "ṁ", "infall rate", "10¹⁵ kg/s", 0.1, 10, 2),
   ("c2", "c ^ 2", "light speed squared", "10¹⁶ m²/s²", 8.988, 8.988, 3)])
f("tokamak", "A fusion plasma ignites when density, temperature and confinement time together pass the Lawson criterion.",
  "the triple product", "10²⁰ keV·s/m³", "n * T * τ _ E", "n * T * τ _ E", "n*T*tau",
  [("n", "n", "plasma density", "10²⁰ 1/m³", 0.5, 3, 2), ("T", "T", "temperature", "keV", 5, 30, 1), ("tau", "τ _ E", "energy confinement time", "s", 0.5, 5, 2)])
f("pulsed_magnet_lab", "A strong field pushes outwards on its own coil like a gas: the magnetic pressure.",
  "the magnetic pressure P", "MPa", "P", "B ^ 2 / ( 2 * μ _ 0 )", "B^2/(2*mu)",
  [("B", "B", "field", "T", 10, 100, 1), ("mu", "μ _ 0", "vacuum permeability", "10⁻⁶ T·m/A", 1.2566, 1.2566, 4)])
f("hypervelocity_impact_forge", "A small fast projectile carries the energy of a far bigger slow one: energy grows with speed squared.",
  "the kinetic energy", "kJ", "E", "m * v ^ 2 / 2", "m*v^2/2",
  [("m", "m", "projectile mass", "g", 1, 100, 1), ("v", "v", "impact speed", "km/s", 3, 15, 1)])
f("burst_observatory", "A gamma ray burst's energy follows from the flux we catch and how far it travelled, if it shone every way.",
  "the isotropic energy E", "10⁴⁶ J", "E", "4 * π * r ^ 2 * F", "4*pi*d^2*F",
  [("d", "r", "distance", "10²⁶ m", 0.1, 3, 2), ("F", "F", "fluence caught", "10⁻⁶ J/m²", 1, 100, 1)])
f("climate_engine", "A planet settles where the sunlight it absorbs equals the heat it radiates away.",
  "the equilibrium temperature T", "K", "T", "( S * ( 1 - A ) / ( 4 * σ ) ) ^ ( 1 / 4 )", "(S*(1 - A)/(4*sig*1e-8))^0.25",
  [("S", "S", "sunlight at the planet", "W/m²", 1000, 1500, 0), ("A", "A", "albedo", "", 0.1, 0.5, 2),
   ("sig", "σ", "Stefan Boltzmann constant", "10⁻⁸ W/(m²·K⁴)", 5.67, 5.67, 2)])
f("lensing_concentrator", "Light passing a mass bends towards it, twice as much as Newton thought (Einstein's deflection).",
  "the deflection angle α", "µrad", "α", "4 * G * M / ( c ^ 2 * b )", "4*k*M/b*1e6",
  [("k", "G / c ^ 2", "gravity over light speed squared", "km/M☉", 1.477, 1.477, 3), ("M", "M", "lens mass", "M☉", 0.5, 20, 1),
   ("b", "b", "closest approach", "km", 100000, 2000000, 0)])
f("time_dilation_chamber", "Clocks run slower deep in gravity; at the horizon they would stop.",
  "the time the deep clock shows", "s", "t _ 0", "t * sqrt ( 1 - r _ s / r )", "t*sqrt(1 - rs/r)",
  [("t", "t", "time far away", "s", 10, 1000, 0), ("rs", "r _ s", "Schwarzschild radius", "km", 3, 30, 1), ("r", "r", "clock's distance", "km", 40, 300, 0)])
f("warp_field_forge", "Seen moving at speed v, an object is shorter along its motion: length contraction.",
  "the contracted length L", "m", "L", "L _ 0 * sqrt ( 1 - β ^ 2 )", "L0*sqrt(1 - b^2)",
  [("L0", "L _ 0", "length at rest", "m", 10, 500, 0), ("b", "β", "speed as a fraction of light", "", 0.5, 0.999, 3)])
f("unruh_accelerator", "An accelerating observer feels empty space as warm: the Unruh temperature.",
  "the Unruh temperature T", "K", "T", "ħ * a / ( 2 * π * c * k _ B )", "K*a",
  [("K", "ħ / ( 2 * π * c * k _ B )", "the constants together", "K·s²/m", 4.056e-21, 4.056e-21, 0, {"sig": 4}), ("a", "a", "acceleration", "m/s²", 1e20, 5e22, 0, {"sig": 3})])
f("micro_black_hole_evaporator", "Small black holes radiate faster the smaller they are and evaporate in a time growing as M³.",
  "the evaporation time t", "s", "t", "5120 * π * G ^ 2 * M ^ 3 / ( ħ * c ^ 4 )", "k*1e-17*M^3",
  [("k", "5120 * π * G ^ 2 / ( ħ * c ^ 4 )", "the constants together", "10⁻¹⁷ s/kg³", 8.41, 8.41, 2), ("M", "M", "mass", "kg", 100000, 10000000, 0)])
f("er_epr_weaver", "Entangled pairs measured at angles θ apart agree more strongly than any hidden plan allows.",
  "the correlation E", "", "E", "- cos ( θ )", "-cos(th*pi/180)", [("th", "θ", "angle between the detectors", "degrees", 0, 180, 1)], abs_tol=0.01)
# ---------------------------------------------------------------- chemistry
f("markov_chain_refinery", "A two state process settles into fixed shares, whatever it starts from: the steady state of a Markov chain.",
  "the long run share of state 1", "(a fraction)", "π _ 1", "q / ( p + q )", "q/(p + q)",
  [("p", "p", "chance to leave state 1 each step", "", 0.05, 0.9, 2), ("q", "q", "chance to leave state 2 each step", "", 0.05, 0.9, 2)])
f("haber_bosch_reactor", "Making ammonia gives off heat, so heating the reactor shifts the balance back (van 't Hoff).",
  "ln(K₂/K₁)", "", "ln ( K _ 2 / K _ 1 )", "- ΔH / R * ( 1 / T _ 2 - 1 / T _ 1 )", "-dH/R*(1/T2 - 1/T1)",
  [("dH", "ΔH", "reaction enthalpy", "J/mol", -92400, -92400, 0), ("R", "R", "gas constant", "J/(mol·K)", 8.314, 8.314, 3),
   ("T1", "T _ 1", "first temperature", "K", 298, 298, 0), ("T2", "T _ 2", "reactor temperature", "K", 600, 800, 0)])
f("ostwald_converter", "A gas's amount follows from its pressure, volume and temperature: the ideal gas law.",
  "the amount of gas n", "mol", "n", "P * V / ( R * T )", "P*V/(R*T)",
  [("P", "P", "pressure", "Pa", 100000, 1000000, 0), ("V", "V", "volume", "m³", 1, 10, 1), ("R", "R", "gas constant", "J/(mol·K)", 8.314, 8.314, 3),
   ("T", "T", "converter temperature", "K", 1100, 1200, 0)])
f("contact_process_tower", "Reactions speed up with temperature as more molecules clear the energy barrier (Arrhenius).",
  "the rate constant k", "1/s", "k", "A * exp ( - E _ a / ( R * T ) )", "A*1e6*exp(-Ea*1000/(8.314*T))",
  [("A", "A", "pre exponential factor", "10⁶ 1/s", 1, 10, 1), ("Ea", "E _ a", "activation energy", "kJ/mol", 50, 120, 0),
   ("R", "R", "gas constant", "J/(mol·K)", 8.314, 8.314, 3), ("T", "T", "temperature", "K", 650, 750, 0)])
f("chromatography_column", "Sharp, late peaks mean a good column: the number of theoretical plates.",
  "the plate count N", "", "N", "16 * ( t _ R / w ) ^ 2", "16*(tR/w)^2",
  [("tR", "t _ R", "retention time", "min", 2, 20, 1), ("w", "w", "peak width at the base", "min", 0.1, 1, 2)])
f("cracking_tower", "Feed breaks down by a first order reaction: a fixed share cracks every second.",
  "the fraction of feed left", "(a fraction)", "C / C _ 0", "exp ( - k * t )", "exp(-k*t)",
  [("k", "k", "rate constant", "1/s", 0.01, 0.5, 2), ("t", "t", "residence time", "s", 1, 60, 0)], abs_tol=0.001)
f("nmr_spectrometer", "Nuclear spins in a field wobble at the Larmor frequency, which the spectrometer listens for.",
  "the Larmor frequency f", "MHz", "f", "γ * B / ( 2 * π )", "gam*B/(2*pi)",
  [("gam", "γ", "gyromagnetic ratio of hydrogen", "10⁶ rad/(s·T)", 267.52, 267.52, 2), ("B", "B", "field", "T", 1, 23.5, 1)])
f("wind_tunnel", "Inertia against stickiness: the Reynolds number says whether the flow stays smooth or turns turbulent.",
  "the Reynolds number R", "", "R", "ρ * v * L / μ", "rho*v*L/(mu*1e-5)",
  [("rho", "ρ", "air density", "kg/m³", 1.2, 1.2, 1), ("v", "v", "air speed", "m/s", 10, 80, 0), ("L", "L", "model length", "m", 0.1, 2, 2),
   ("mu", "μ", "air viscosity", "10⁻⁵ Pa·s", 1.8, 1.8, 1)])
f("rocket_assembly", "A rocket's change of speed depends only on exhaust speed and how much of it was fuel (Tsiolkovsky).",
  "the change of speed Δv", "m/s", "Δv", "v _ e * ln ( m _ 0 / m _ f )", "ve*ln(m0/mf)",
  [("ve", "v _ e", "exhaust speed", "m/s", 2500, 4500, 0), ("m0", "m _ 0", "mass when full", "t", 100, 1000, 0), ("mf", "m _ f", "mass when empty", "t", 10, 90, 0)])
f("bussard_ramscoop", "A ramscoop sweeps up the thin gas of space: its mass flow is density times speed times scoop area.",
  "the mass collected per second", "10⁻⁴ kg/s", "ṁ", "n * m _ p * v * A", "n*mp*v*A",
  [("n", "n", "gas density", "10⁶ 1/m³", 0.1, 10, 1), ("mp", "m _ p", "proton mass", "10⁻²⁷ kg", 1.673, 1.673, 3),
   ("v", "v", "ship speed", "10⁷ m/s", 1, 20, 1), ("A", "A", "scoop area", "10¹⁰ m²", 0.1, 10, 1)])
f("ice_core_drill", "Ice sheets thin their layers as they sink and flow outwards; the Nye model dates the ice by depth.",
  "the age of the ice at depth z", "years", "t", "H / a * ln ( H / ( H - z ) )", "H/a*ln(H/(H - z))",
  [("H", "H", "ice thickness", "m", 2000, 3500, 0), ("a", "a", "snowfall each year (as ice)", "m/yr", 0.03, 0.3, 2), ("z", "z", "depth", "m", 100, 1900, 0)])
f("storm_chamber", "A thundercloud stores energy like a huge capacitor before the lightning discharges it.",
  "the stored energy E", "MJ", "E", "C * V ^ 2 / 2", "C*V^2/2",
  [("C", "C", "capacitance", "µF", 0.1, 1, 2), ("V", "V", "voltage", "MV", 10, 100, 0)])
f("hydroponic_tower", "Light dims as it passes down through the leaves, layer by layer (Beer and Lambert).",
  "the light reaching the bottom I", "µmol/(m²·s)", "I", "I _ 0 * exp ( - k * L )", "I0*exp(-k*L)",
  [("I0", "I _ 0", "light at the top", "µmol/(m²·s)", 500, 2000, 0), ("k", "k", "extinction coefficient", "", 0.4, 0.8, 2), ("L", "L", "leaf area index", "", 1, 6, 1)])
f("connectome_array", "A network where every neuron could link to every other has this many possible links.",
  "the possible connections C", "", "C", "n * ( n - 1 ) / 2", "n*(n - 1)/2", [("n", "n", "neurons", "", 100, 10000, 0)])
f("space_elevator", "A cable hanging in gravity holds its own weight only up to its breaking length.",
  "the breaking length", "km", "L", "σ / ( ρ * g )", "sig*1e9/(rho*g)/1000",
  [("sig", "σ", "tensile strength", "GPa", 1, 100, 1), ("rho", "ρ", "cable density", "kg/m³", 1000, 2000, 0), ("g", "g", "gravity", "m/s²", 9.81, 9.81, 2)])
f("oneill_cylinder", "A spinning cylinder presses its people outwards: they feel gravity g at this many turns a minute.",
  "the spin rate N", "rpm", "N", "60 / ( 2 * π ) * sqrt ( g / r )", "60/(2*pi)*sqrt(g/r)",
  [("g", "g", "gravity wanted", "m/s²", 9.81, 9.81, 2), ("r", "r", "cylinder radius", "m", 200, 5000, 0)])
f("stellar_engine", "A mirror shading one side of a star turns part of its light into thrust (a Shkadov thruster).",
  "the thrust F", "10¹⁸ N", "F", "f * L / c", "fr*L/c",
  [("fr", "f", "share of the light reflected", "", 0.1, 0.5, 2), ("L", "L", "star's luminosity", "10²⁶ W", 1, 10, 2), ("c", "c", "light speed", "10⁸ m/s", 2.998, 2.998, 3)])
f("quantum_computer", "Grover's search finds one item among N in about √N steps, far fewer than checking them all.",
  "the number of Grover steps", "", "k", "π / 4 * sqrt ( N )", "pi/4*sqrt(N)", [("N", "N", "items to search", "", 100, 1000000, 0)])
f("ct_scanner", "A CT scan reports how much each spot dims X rays, compared with water: Hounsfield units.",
  "the CT number", "HU", "HU", "1000 * ( μ - μ _ w ) / μ _ w", "1000*(mu - muw)/muw",
  [("mu", "μ", "tissue attenuation", "1/cm", 0.15, 0.4, 3), ("muw", "μ _ w", "water attenuation", "1/cm", 0.19, 0.19, 2)], abs_tol=2)
f("bloomery_shaft", "Haematite is iron and oxygen; reducing it keeps only the iron's share of the mass.",
  "the iron recovered", "kg", "m _ Fe", "m * w * 111.7 / 159.7", "m*w*111.7/159.7",
  [("m", "m", "ore charged", "kg", 10, 500, 0), ("w", "w", "haematite fraction of the ore", "", 0.3, 0.7, 2)])
f("propulsion_test_stand", "Thrust is the exhaust's momentum plus any leftover pressure pushing on the nozzle exit.",
  "the thrust F", "kN", "F", "ṁ * v _ e + ( p _ e - p _ a ) * A _ e", "Md*ve/1000 + (pe - pa)*Ae",
  [("Md", "ṁ", "propellant flow", "kg/s", 10, 500, 0), ("ve", "v _ e", "exhaust speed", "m/s", 2000, 4500, 0),
   ("pe", "p _ e", "exit pressure", "kPa", 50, 150, 1), ("pa", "p _ a", "air pressure", "kPa", 101.3, 101.3, 1), ("Ae", "A _ e", "exit area", "m²", 0.5, 3, 2)])
f("microgravity_factory", "A drop tower gives weightlessness only while things fall: the time of a free fall.",
  "the time of free fall t", "s", "t", "sqrt ( 2 * h / g )", "sqrt(2*h/g)", [("h", "h", "drop height", "m", 10, 500, 0), ("g", "g", "gravity", "m/s²", 9.81, 9.81, 2)])
f("microwave_rectenna", "A beam spreads with distance; the Friis equation says how much power a far antenna catches.",
  "the power received", "W", "P _ r", "P _ t * G _ t * G _ r * ( λ / ( 4 * π * r ) ) ^ 2", "Pt*1000*Gt*Gr*(lam/(4*pi*r*1000))^2",
  [("Pt", "P _ t", "power sent", "kW", 1, 100, 1), ("Gt", "G _ t", "gain of the sending dish", "", 1000, 100000, 0),
   ("Gr", "G _ r", "gain of the rectenna", "", 1000, 100000, 0), ("lam", "λ", "wavelength", "m", 0.05, 0.15, 3), ("r", "r", "distance", "km", 1, 50, 1)])
f("radiation_pressure_balance", "Light carries momentum: a mirror reflecting it is pushed with twice the absorbed push.",
  "the radiation pressure P", "10⁻⁸ Pa", "P", "2 * I / c", "2*I/c",
  [("I", "I", "light intensity", "W/m²", 100, 10000, 0), ("c", "c", "light speed", "10⁸ m/s", 2.998, 2.998, 3)])
f("ice_rheometer", "Glacier ice creeps faster with the cube of the stress on it: Glen's flow law.",
  "the strain rate", "10⁻¹⁵ 1/s", "ε", "A * τ ^ 3", "A*t^3",
  [("A", "A", "rate factor", "10⁻²⁴ 1/(Pa³·s)", 1, 25, 1), ("t", "τ", "shear stress", "kPa", 50, 200, 0)])
f("syngas_reformer", "Steam reforming: each methane molecule gives three molecules of hydrogen (and one of carbon monoxide).",
  "the hydrogen made", "mol", "n _ H2", "3 * n * X", "3*n*X",
  [("n", "n", "methane fed", "mol", 10, 1000, 0), ("X", "X", "fraction converted", "", 0.5, 0.95, 2)])
f("fischer_tropsch_reactor", "Chains grow one carbon at a time; the share of each length follows the Anderson Schulz Flory law.",
  "the weight fraction of chains n carbons long", "(a fraction)", "W _ n", "n * ( 1 - α ) ^ 2 * α ^ ( n - 1 )", "n*(1 - a)^2*a^(n - 1)",
  [("a", "α", "chain growth chance", "", 0.7, 0.95, 2), ("n", "n", "carbon number", "", 5, 20, 0)], abs_tol=0.0005)
f("substituent_bench", "Groups on a benzene ring speed reactions up or slow them by a steady factor: the Hammett equation.",
  "the rate ratio k/k₀", "×", "k / k _ 0", "10 ^ ( ρ * σ )", "10^(rho*s)",
  [("rho", "ρ", "reaction constant", "", 0.5, 3, 2), ("s", "σ", "substituent constant", "", -0.3, 0.8, 2)])
f("polarimeter", "A chiral solution turns polarised light by an angle set by what it is, how strong, and how far the light goes.",
  "the observed rotation α", "degrees", "α", "α _ sp * l * c", "asp*l*c",
  [("asp", "α _ sp", "specific rotation", "degrees·mL/(g·dm)", -70, 70, 1), ("l", "l", "tube length", "dm", 1, 2, 1), ("c", "c", "concentration", "g/mL", 0.05, 0.5, 2)], abs_tol=0.01)
f("huckel_analyser", "In a ring of N carbons, the π electrons' energy levels sit on a circle (Hückel theory).",
  "the level's energy above α, in units of β", "β", "x", "2 * cos ( 2 * π * k / N )", "2*cos(2*pi*k/N)",
  [("N", "N", "carbons in the ring", "", 3, 12, 0), ("k", "k", "level", "", 0, 11, 0, {"below": "N"})], abs_tol=0.01)
f("molecular_machine_bench", "A photoswitch flips when a photon brings enough energy; shorter wavelengths carry more.",
  "the photon energy E", "eV", "E", "h * c / λ", "hc/lam",
  [("hc", "h * c", "Planck's constant times light speed", "eV·nm", 1240, 1240, 0), ("lam", "λ", "wavelength", "nm", 300, 700, 0)])
f("hydrotreater", "Sulfur is stripped by a first order reaction: a fixed share goes every hour on the catalyst.",
  "the sulfur left", "ppm", "S", "S _ 0 * exp ( - k * τ )", "S0*exp(-k*t)",
  [("S0", "S _ 0", "sulfur in the feed", "ppm", 500, 20000, 0), ("k", "k", "rate constant", "1/h", 1, 5, 2), ("t", "τ", "residence time", "h", 0.5, 2, 2)])
f("catalytic_reformer", "Blending two gasolines gives an octane number between theirs, in proportion to the mix.",
  "the blend's octane number", "RON", "R", "x * R _ 1 + ( 1 - x ) * R _ 2", "x*R1 + (1 - x)*R2",
  [("x", "x", "share of the first", "", 0.1, 0.9, 2), ("R1", "R _ 1", "octane of the first", "RON", 85, 100, 1), ("R2", "R _ 2", "octane of the second", "RON", 70, 90, 1)])
f("claus_unit", "The Claus process turns hydrogen sulfide into sulfur; the sulfur keeps its share of the mass.",
  "the sulfur recovered", "kg", "m _ S", "η * m * 32.06 / 34.08", "eta*m*32.06/34.08",
  [("eta", "η", "recovery", "", 0.9, 0.99, 3), ("m", "m", "hydrogen sulfide fed", "kg", 100, 10000, 0)])
f("delayed_coker", "Heavy residue leaves about 1.6 times its Conradson carbon as coke (the refiners' rule).",
  "the coke yield", "wt %", "Y", "1.6 * w", "1.6*CCR", [("CCR", "w", "Conradson carbon residue", "wt %", 5, 25, 1)])
f("helium_liquefier", "No fridge beats Carnot: pumping heat out of the cold costs at least this much work per joule.",
  "the least work per joule removed", "J/J", "W / Q", "( T _ h - T _ c ) / T _ c", "(Th - Tc)/Tc",
  [("Th", "T _ h", "room temperature", "K", 280, 310, 0), ("Tc", "T _ c", "cold end", "K", 2, 5, 1)])
f("bcs_cryostat", "In a superconductor, paired electrons open an energy gap set by the critical temperature (BCS theory).",
  "the energy gap Δ", "meV", "Δ", "1.764 * k _ B * T _ c", "1.764*k*Tc",
  [("k", "k _ B", "Boltzmann's constant", "meV/K", 0.08617, 0.08617, 5), ("Tc", "T _ c", "critical temperature", "K", 1, 90, 1)])
f("deep_space_transceiver", "A signal spreads out over the distance it travels: the free space path loss, in decibels.",
  "the path loss", "dB", "L", "20 * log ( 4 * π * r / λ )", "20*log10(4*pi*d*1e9/(lam*0.01))",
  [("d", "r", "distance", "10⁹ m", 0.1, 20, 2), ("lam", "λ", "wavelength", "cm", 3.6, 3.6, 1)])
f("fibre_draw_tower", "Light stays in a fibre only if it meets the cladding at a low enough angle: the numerical aperture.",
  "the numerical aperture NA", "", "NA", "sqrt ( n _ 1 ^ 2 - n _ 2 ^ 2 )", "sqrt(n1^2 - n2^2)",
  [("n1", "n _ 1", "core index", "", 1.46, 1.5, 3), ("n2", "n _ 2", "cladding index", "", 1.4, 1.45, 3)])
f("fracture_bench", "A crack of length a weakens a part: Griffith's stress at which it runs.",
  "the fracture stress σ", "MPa", "σ _ f", "K _ IC / ( Y * sqrt ( π * a ) )", "K/(Y*sqrt(pi*a*1e-3))",
  [("K", "K _ IC", "fracture toughness", "MPa·√m", 1, 50, 1), ("Y", "Y", "shape factor", "", 1.12, 1.12, 2), ("a", "a", "crack length", "mm", 0.1, 10, 2)])
f("bridgman_furnace", "A casting freezes in a time growing with the square of its volume to surface ratio (Chvorinov's rule).",
  "the solidification time t", "s", "t", "B * ( V / A ) ^ 2", "B*VA^2",
  [("B", "B", "mould constant", "s/cm²", 1, 5, 2), ("VA", "V / A", "volume over surface", "cm", 0.5, 5, 2)])
f("josephson_logic_bench", "A voltage across a Josephson junction makes its current oscillate at exactly 2eV/h.",
  "the Josephson frequency f", "GHz", "f", "2 * e * V / h", "k*V",
  [("k", "2 * e / h", "the constant", "GHz/mV", 483.6, 483.6, 1), ("V", "V", "voltage", "mV", 0.01, 2, 2)])
f("media_sputter_chamber", "Atoms fly in straight lines until they hit gas: their mean free path grows as pressure falls.",
  "the mean free path λ", "mm", "λ", "k _ B * T / ( sqrt ( 2 ) * π * δ ^ 2 * p )", "k*1e-23*T/(sqrt(2)*pi*(d*1e-10)^2*p)*1000",
  [("k", "k _ B", "Boltzmann's constant", "10⁻²³ J/K", 1.381, 1.381, 3), ("T", "T", "gas temperature", "K", 300, 300, 0),
   ("d", "δ", "argon atom diameter", "10⁻¹⁰ m", 3.7, 3.7, 1), ("p", "p", "pressure", "Pa", 0.1, 10, 2)])
f("pid_bench", "A PID controller steers by the error now, the error summed so far, and how fast the error changes.",
  "the controller output u", "", "u", "K _ P * e + K _ I * I + K _ D * D", "Kp*e + Ki*I + Kd*D",
  [("Kp", "K _ P", "proportional gain", "", 0.5, 5, 2), ("e", "e", "error now", "", 0.1, 10, 2), ("Ki", "K _ I", "integral gain", "", 0.01, 1, 2),
   ("I", "I", "summed error", "", 1, 50, 1), ("Kd", "K _ D", "derivative gain", "", 0.01, 1, 2), ("D", "D", "rate of change of the error", "", 0.1, 5, 2)])
f("reliability_ledger", "Parts that fail at random survive time t with chance e^(−t/MTBF).",
  "the chance of surviving R", "(a fraction)", "R", "exp ( - t / τ )", "exp(-t/M)",
  [("t", "t", "time in service", "h", 100, 10000, 0), ("M", "τ", "mean time between failures (MTBF)", "h", 1000, 100000, 0)], abs_tol=0.001)
f("expansion_orrery", "Galaxies recede faster the farther they are: Hubble's law.",
  "the recession speed v", "km/s", "v", "H _ 0 * r", "H0*d",
  [("H0", "H _ 0", "Hubble constant", "km/(s·Mpc)", 67, 74, 1), ("d", "r", "distance", "Mpc", 10, 1000, 0)])
f("isochron_bench", "Parent atoms decay into daughters at a fixed half life, so their ratio dates the rock.",
  "the age of the rock t", "Gyr", "t", "t _ half / ln ( 2 ) * ln ( 1 + D / P )", "th/ln(2)*ln(1 + DP)",
  [("th", "t _ half", "half life", "Gyr", 0.7, 48.8, 1), ("DP", "D / P", "daughter to parent ratio", "", 0.01, 2, 3)])
f("gene_pool_bench", "In a small population, chance alone wears away genetic variety a little each generation.",
  "the heterozygosity left H_t", "(a fraction)", "H _ t", "H _ 0 * ( 1 - 1 / ( 2 * N ) ) ^ t", "H0*(1 - 1/(2*N))^t",
  [("H0", "H _ 0", "starting heterozygosity", "", 0.3, 0.7, 2), ("N", "N", "population size", "", 10, 500, 0), ("t", "t", "generations", "", 10, 200, 0)], abs_tol=0.001)
f("oxygen_binding_bench", "Haemoglobin's four sites help each other bind oxygen: the S shaped Hill curve.",
  "the fraction of sites holding oxygen Y", "(a fraction)", "Y", "p ^ n / ( P _ 50 ^ n + p ^ n )", "p^n/(P50^n + p^n)",
  [("p", "p", "oxygen pressure", "mmHg", 10, 100, 0), ("n", "n", "Hill coefficient", "", 2.5, 3, 2), ("P50", "P _ 50", "pressure for half binding", "mmHg", 20, 30, 1)])
f("laue_goniometer", "In a cubic crystal, the planes (h k l) are spaced a over the root of h² + k² + l².",
  "the plane spacing s", "Å", "s", "a / sqrt ( h ^ 2 + k ^ 2 + l ^ 2 )", "a/sqrt(h^2 + k^2 + l^2)",
  [("a", "a", "lattice constant", "Å", 3, 6, 3), ("h", "h", "Miller index h", "", 1, 3, 0), ("k", "k", "Miller index k", "", 0, 3, 0), ("l", "l", "Miller index l", "", 0, 3, 0)])
f("langmuir_probe_station", "A plasma screens out any charge beyond the Debye length.",
  "the Debye length", "µm", "λ _ D", "74.3 * sqrt ( T _ e / n _ e )", "74.3*sqrt(Te/n)",
  [("Te", "T _ e", "electron temperature", "eV", 1, 10, 1), ("n", "n _ e", "electron density", "10¹⁶ 1/m³", 0.1, 100, 1)])
f("ion_channel_bench", "An ion stops flowing when the voltage balances its push from the concentration difference (Nernst).",
  "the equilibrium potential E", "mV", "E", "R * T / ( z * F ) * ln ( C _ o / C _ i )", "1000*R*T/(z*F)*ln(Co/Ci)",
  [("R", "R", "gas constant", "J/(mol·K)", 8.314, 8.314, 3), ("T", "T", "temperature", "K", 310, 310, 0), ("z", "z", "charge of the ion", "", 1, 2, 0),
   ("F", "F", "Faraday constant", "C/mol", 96485, 96485, 0), ("Co", "C _ o", "concentration outside", "mM", 1, 150, 1), ("Ci", "C _ i", "concentration inside", "mM", 1, 150, 1)], abs_tol=0.5)
f("reef_mesocosm", "Corals build skeletons only while seawater is oversaturated with calcium carbonate (Ω above 1).",
  "the saturation state Ω", "", "Ω", "c _ 1 * c _ 2 / K _ sp", "Ca*1e-3*CO3*1e-6/(Ksp*1e-7)",
  [("Ca", "c _ 1", "calcium", "mmol/kg", 9, 11, 2), ("CO3", "c _ 2", "carbonate", "µmol/kg", 100, 300, 0), ("Ksp", "K _ sp", "solubility product", "10⁻⁷ (mol/kg)²", 4.3, 6.6, 2)])
f("kalman_filter_bench", "A Kalman filter blends its guess and a new measurement, weighting each by how much it trusts it.",
  "the new estimate", "", "x", "x _ 0 + P / ( P + R ) * ( z - x _ 0 )", "x0 + P/(P + R)*(z - x0)",
  [("x0", "x _ 0", "the filter's guess", "", 10, 20, 2), ("P", "P", "the guess's variance", "", 0.1, 10, 2), ("R", "R", "the measurement's variance", "", 0.1, 10, 2),
   ("z", "z", "the measurement", "", 10, 20, 2)])
f("lloyd_engine", "Energy E allows at most 2E/(πħ) logical steps a second (the Margolus and Levitin bound).",
  "the most operations per second", "10³⁴ /s", "N", "2 * E / ( π * ħ )", "2*E/(pi*hb)",
  [("E", "E", "energy", "J", 1, 100, 1), ("hb", "ħ", "reduced Planck constant", "10⁻³⁴ J·s", 1.055, 1.055, 3)])
f("cmb_bolometer_array", "A body's glow peaks at a wavelength inversely proportional to its temperature (Wien's law).",
  "the peak wavelength", "mm", "λ _ max", "b / T", "b/T",
  [("b", "b", "Wien's constant", "mm·K", 2.898, 2.898, 3), ("T", "T", "temperature", "K", 2.5, 3, 3)])
# ---------------------------------------------------------------- mathematics
f("cantor_diagonalizer", "Remove the middle third of every piece, forever: the Cantor set keeps infinitely many points but no length.",
  "the length left after n steps", "", "L", "( 2 / 3 ) ^ n", "(2/3)^n", [("n", "n", "steps", "", 1, 20, 0)], abs_tol=0.0001)
f("axiom_distiller", "From Peano's axioms: adding 1 to n, one after another, sums to n(n+1)/2.",
  "the sum 1 + 2 + … + n", "", "S", "n * ( n + 1 ) / 2", "n*(n + 1)/2", [("n", "n", "last number", "", 10, 10000, 0)])
f("convergence_engine", "As n grows, (1 + 1/n)ⁿ creeps towards e, and never passes it.",
  "(1 + 1/n)ⁿ", "", "a _ n", "( 1 + 1 / n ) ^ n", "(1 + 1/n)^n", [("n", "n", "n", "", 1, 1000, 0)])
f("pleroma_confluence", "Two streams meeting settle at a temperature weighted by how much of each flows in.",
  "the mixed temperature T", "K", "T", "( m _ 1 * T _ 1 + m _ 2 * T _ 2 ) / ( m _ 1 + m _ 2 )", "(m1*T1 + m2*T2)/(m1 + m2)",
  [("m1", "m _ 1", "first flow", "kg/s", 1, 50, 1), ("T1", "T _ 1", "first temperature", "K", 270, 400, 0),
   ("m2", "m _ 2", "second flow", "kg/s", 1, 50, 1), ("T2", "T _ 2", "second temperature", "K", 270, 400, 0)])
f("photogrammetry_gantry", "Two cameras a baseline apart see a near point shift more than a far one; the shift gives the depth.",
  "the depth Z", "m", "Z", "f * B / δ", "fl*B/d",
  [("fl", "f", "focal length", "mm", 10, 50, 1), ("B", "B", "baseline", "m", 0.1, 2, 2), ("d", "δ", "disparity on the sensor", "mm", 0.1, 5, 2)])

# ---------------------------------------------------------------- plain units
# 1.4.2: no unit carries a power of ten any more ("10²⁶ W", "10⁻²⁵ kg/m³"): values are given, and the answer is asked
# for, in the plain unit, written as 3.20e26 where needed. A value so changed is drawn to "sig" significant figures.
import re as _re

_SUP = str.maketrans("⁰¹²³⁴⁵⁶⁷⁸⁹⁻", "0123456789-")


def _split_power(unit):
    m = _re.match(r"^×?10([⁻]?[⁰¹²³⁴⁵⁶⁷⁸⁹]+)\s*(.*)$", unit)
    if not m: return None, unit
    rest = m.group(2).strip()
    if rest.startswith("/"): rest = "1" + rest
    return int(m.group(1).translate(_SUP)), rest


def _plain(f):
    expr = f["expr"]
    for v in f["vars"]:
        p, rest = _split_power(v["unit"])
        if p is None: continue
        top = max(abs(v["min"]), abs(v["max"]))
        sig = max(3, v["dp"] + (int(math.floor(math.log10(top))) + 1 if top > 0 else 1))
        v["min"] = float(f"{v['min'] * 10.0 ** p:.12g}")
        v["max"] = float(f"{v['max'] * 10.0 ** p:.12g}")
        v["unit"] = rest
        v["sig"] = sig
        expr = _re.sub(r"(?<![A-Za-z0-9_])" + _re.escape(v["id"]) + r"(?![A-Za-z0-9_])", f"({v['id']}*1e{-p})", expr)
    p, rest = _split_power(f["unit"])
    if p is not None:
        expr = f"({expr})*1e{p}"
        f["unit"] = rest
        f["abs"] = f["abs"] * 10.0 ** p
    f["expr"] = expr


import math
for _f in F: _plain(_f)

# ---------------------------------------------------------------- other units
# 1.4.2: a value can be shown in another unit than the formula takes, so the player has to convert it first. Only SI
# units, their usual prefixes and widely used units. Each entry: formula unit -> (shown unit, factor, offset), with
# value in the formula's unit = shown value * factor + offset. An alternative is offered only where the shown numbers
# stay readable (between 0.01 and 100,000).
ALT = {
    "K": [("°C", 1, 273.15)],
    "°C": [("K", 1, -273.15)],
    "m": [("cm", 0.01, 0), ("mm", 0.001, 0), ("km", 1000, 0), ("µm", 1e-6, 0)],
    "km": [("m", 0.001, 0)],
    "cm": [("mm", 0.1, 0), ("m", 100, 0)],
    "mm": [("µm", 0.001, 0), ("cm", 10, 0), ("m", 1000, 0)],
    "dm": [("cm", 0.1, 0), ("mm", 0.01, 0), ("m", 10, 0)],
    "µm": [("nm", 0.001, 0), ("mm", 1000, 0)],
    "nm": [("µm", 1000, 0), ("Å", 0.1, 0), ("pm", 0.001, 0)],
    "Å": [("nm", 10, 0), ("pm", 0.01, 0)],
    "m²": [("cm²", 1e-4, 0), ("mm²", 1e-6, 0)],
    "m³": [("L", 0.001, 0), ("cm³", 1e-6, 0)],
    "m/s": [("km/h", 1 / 3.6, 0), ("km/s", 1000, 0), ("cm/s", 0.01, 0)],
    "km/s": [("m/s", 0.001, 0)],
    "m/yr": [("cm/yr", 0.01, 0), ("mm/yr", 0.001, 0)],
    "kg": [("g", 0.001, 0), ("t", 1000, 0)],
    "g": [("kg", 1000, 0), ("mg", 0.001, 0)],
    "t": [("kg", 0.001, 0)],
    "kg/s": [("g/s", 0.001, 0), ("t/h", 1 / 3.6, 0), ("kg/min", 1 / 60, 0)],
    "kg/m³": [("g/cm³", 1000, 0), ("g/L", 1, 0)],
    "g/mL": [("kg/m³", 0.001, 0), ("g/L", 0.001, 0)],
    "kg/mol": [("g/mol", 0.001, 0)],
    "s": [("ms", 0.001, 0), ("min", 60, 0)],
    "min": [("s", 1 / 60, 0), ("h", 60, 0)],
    "h": [("min", 1 / 60, 0), ("s", 1 / 3600, 0)],
    "Gyr": [("Myr", 0.001, 0)],
    "1/s": [("1/min", 1 / 60, 0), ("1/h", 1 / 3600, 0)],
    "1/h": [("1/min", 60, 0), ("1/s", 3600, 0)],
    "1/cm": [("1/m", 0.01, 0), ("1/mm", 10, 0)],
    "MHz": [("kHz", 0.001, 0), ("GHz", 1000, 0)],
    "Pa": [("kPa", 1000, 0), ("mmHg", 133.322, 0), ("bar", 1e5, 0), ("atm", 101325, 0)],
    "kPa": [("Pa", 0.001, 0), ("mmHg", 0.133322, 0), ("bar", 100, 0), ("atm", 101.325, 0), ("psi", 6.89476, 0)],
    "mmHg": [("kPa", 1 / 0.133322, 0), ("Pa", 1 / 133.322, 0), ("atm", 760, 0)],
    "GPa": [("MPa", 0.001, 0)],
    "mPa·s": [("Pa·s", 1000, 0)],
    "J": [("kJ", 1000, 0), ("mJ", 0.001, 0)],
    "kJ": [("J", 0.001, 0), ("MJ", 1000, 0), ("kcal", 4.184, 0)],
    "kJ/mol": [("J/mol", 0.001, 0), ("kcal/mol", 4.184, 0)],
    "kW": [("W", 0.001, 0), ("MW", 1000, 0)],
    "W/m²": [("kW/m²", 1000, 0), ("mW/cm²", 10, 0)],
    "eV": [("keV", 1000, 0), ("meV", 0.001, 0)],
    "keV": [("eV", 0.001, 0), ("MeV", 1000, 0)],
    "GeV": [("TeV", 1000, 0), ("MeV", 0.001, 0)],
    "T": [("mT", 0.001, 0), ("G", 1e-4, 0)],
    "MV": [("kV", 0.001, 0)],
    "mV": [("V", 1000, 0), ("µV", 0.001, 0)],
    "mH": [("H", 1000, 0), ("µH", 0.001, 0)],
    "nF": [("pF", 0.001, 0), ("µF", 1000, 0)],
    "µF": [("nF", 0.001, 0), ("mF", 1000, 0)],
    "S/m": [("mS/cm", 0.1, 0)],
    "mol": [("mmol", 0.001, 0)],
    "mM": [("µM", 0.001, 0), ("mol/L", 1000, 0)],
    "mmol/kg": [("µmol/kg", 0.001, 0), ("mol/kg", 1000, 0)],
    "µmol/kg": [("mmol/kg", 1000, 0)],
    "kpc": [("pc", 0.001, 0), ("Mpc", 1000, 0)],
    "Mpc": [("kpc", 0.001, 0)],
    "degrees": [("rad", 180 / 3.141592653589793, 0)],
    "ppm": [("%", 1e4, 0), ("ppb", 0.001, 0)],
}

import math


def alts(v):
    out = []
    if v.get("sig"): return out      # a value written as a power of ten keeps its unit
    for unit, fac, off in ALT.get(v["unit"], []):
        lo, hi = (v["min"] - off) / fac, (v["max"] - off) / fac
        if off == 0:
            if max(abs(lo), abs(hi)) > 1e5 or min(abs(lo), abs(hi)) < 1e-2: continue
        dp = max(0, min(6, v["dp"] + math.ceil(math.log10(fac) - 1e-9))) if fac != 1 else v["dp"]
        # keep at least three significant figures of the smallest value
        small = min(abs(lo), abs(hi)) if off == 0 else 0
        if small > 0: dp = max(dp, min(6, 2 - math.floor(math.log10(small))))
        out.append({"unit": unit, "f": fac, "o": off, "dp": dp})
    return out


for _f in F:
    for _v in _f["vars"]:
        a = alts(_v)
        if a: _v["alts"] = a

if __name__ == "__main__":
    out = "src/main/resources/data/theoreticalsciences/ts_meltdown/formulas.json"
    os.makedirs(os.path.dirname(out), exist_ok=True)
    with open(out, "w", encoding="utf-8") as fh:
        json.dump(F, fh, indent=1, ensure_ascii=False)
        fh.write("\n")
    print(len(F), "formulas")
