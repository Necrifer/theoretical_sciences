// 1.4.3: recovered from the released 1.4.3 jar, because the source of the artwork pass (V2 to V37) was lost.
// It was turned back into Java by a decompiler, so its comments are gone and local names are placeholders (var1, var2...).
package com.theoreticalsciences.client.render.effects;

final class Flow {
    final int family;
    final double p;
    final double t;
    final double fill;
    final double load;
    final double release;
    final double reset;

    Flow(int var1, double var2, double var4) {
        this.family = var1;
        this.p = var2;
        this.t = var4;
        this.fill = WorkCycle.ramp(var2, 0.0, 0.21) * (1.0 - WorkCycle.ramp(var2, 0.47, 0.8));
        this.load = WorkCycle.ramp(var2, 0.1, 0.38) * (1.0 - WorkCycle.ramp(var2, 0.72, 0.95));
        this.release = WorkCycle.ramp(var2, 0.6, 0.84) * (1.0 - WorkCycle.ramp(var2, 0.94, 1.0));
        this.reset = WorkCycle.ramp(var2, 0.03, 0.12) * (1.0 - WorkCycle.ramp(var2, 0.94, 1.0));
    }

    double scan(int var1) {
        double var2 = (double)(var1 % 4) * 0.024;
        double var4 = Math.max(0.0, Math.min(1.0, (this.p - 0.025 - var2) / 0.875));
        return 0.5 - 0.5 * Math.cos((Math.PI * 2) * var4);
    }

    double stroke(int var1, double var2) {
        double var4 = Math.max(0.0, Math.min(1.0, var2));

        double var6 = switch (var1) {
            case 0 -> WorkCycle.ramp(this.p, 0.015 + 0.14 * var4, 0.18 + 0.15 * var4) * (1.0 - WorkCycle.ramp(this.p, 0.53 + 0.13 * var4, 0.84 + 0.1 * var4));
            case 1 -> WorkCycle.ramp(this.p, 0.12 + 0.19 * var4, 0.33 + 0.18 * var4) * (1.0 - WorkCycle.ramp(this.p, 0.71 + 0.09 * var4, 0.91 + 0.08 * var4));
            case 2 -> WorkCycle.ramp(this.p, 0.18 + 0.26 * var4, 0.37 + 0.26 * var4) * (1.0 - WorkCycle.ramp(this.p, 0.77 + 0.07 * var4, 0.96 + 0.035 * var4));
            default -> WorkCycle.ramp(this.p, 0.47 + 0.23 * var4, 0.72 + 0.15 * var4) * (1.0 - WorkCycle.ramp(this.p, 0.88 + 0.05 * var4, 1.0));
        };

        return var6 * switch (this.family) {
            case 0 -> 0.88 + 0.12 * Math.cos(this.t * 3.0 - var4 * 3.0);
            case 1, 9 -> 0.8 + 0.2 * Math.sin(this.t * 2.0 - var4 * (Math.PI * 2));
            case 2 -> 1.0;
            case 3, 8 -> 0.8 + 0.2 * Math.cos(2.0 * this.t + var4 * Math.PI);
            case 4 -> 0.66 + 0.34 * this.load;
            case 5 -> 0.74 + 0.26 * Math.sin(this.t * 0.88 - var4 * 4.0);
            case 6 -> 0.8 + 0.2 * Math.cos(this.t * 5.0 - (Math.PI * 2) * var4);
            case 7 -> 0.5 + 0.5 * this.load;
            default -> 0.85 + 0.15 * Math.cos(this.t * 2.0 + var4 * Math.PI);
        };
    }
}
