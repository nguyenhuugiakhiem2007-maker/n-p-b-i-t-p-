package ex3_3;

public class MyPolynomial {
    private double[] coeffs;

    public MyPolynomial(double... coeffs) {
        this.coeffs = coeffs;
    }

    public int getDegree() {
        return coeffs.length - 1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = coeffs.length - 1; i >= 0; i--) {
            if (coeffs[i] == 0) continue;
            if (sb.length() > 0 && coeffs[i] > 0) sb.append("+");
            sb.append(coeffs[i]);
            if (i > 0) sb.append("x^").append(i);
        }
        return sb.toString();
    }

    public double evaluate(double x) {
        double res = 0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            res = coeffs[i] + (x * res);
        }
        return res;
    }

    public MyPolynomial add(MyPolynomial right) {
        int maxLen = Math.max(this.coeffs.length, right.coeffs.length);
        double[] newCoeffs = new double[maxLen];
        for (int i = 0; i < maxLen; i++) {
            double c1 = (i < this.coeffs.length) ? this.coeffs[i] : 0;
            double c2 = (i < right.coeffs.length) ? right.coeffs[i] : 0;
            newCoeffs[i] = c1 + c2;
        }
        this.coeffs = newCoeffs;
        return this;
    }

    public MyPolynomial multiply(MyPolynomial right) {
        double[] newCoeffs = new double[this.getDegree() + right.getDegree() + 1];
        for (int i = 0; i < this.coeffs.length; i++) {
            for (int j = 0; j < right.coeffs.length; j++) {
                newCoeffs[i + j] += this.coeffs[i] * right.coeffs[j];
            }
        }
        this.coeffs = newCoeffs;
        return this;
    }
}