package ex3_2;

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
            
            if (sb.length() > 0 && coeffs[i] > 0) sb.append(" + ");
            else if (coeffs[i] < 0) sb.append(" - ");

            double absCoeff = Math.abs(coeffs[i]);
            if (absCoeff != 1 || i == 0) sb.append(absCoeff);
            
            if (i > 0) {
                sb.append("x");
                if (i > 1) sb.append("^").append(i);
            }
        }
        return sb.toString(); 
    }

        public double evaluate(double x) {
        double result = 0.0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            result = coeffs[i] + (x * result);
        }
        return result; 
    }

    
    public MyPolynomial add(MyPolynomial right) {
        int maxDegree = Math.max(this.getDegree(), right.getDegree());
        double[] newCoeffs = new double[maxDegree + 1];

        for (int i = 0; i < newCoeffs.length; i++) {
            double c1 = (i <= this.getDegree()) ? this.coeffs[i] : 0;
            double c2 = (i <= right.getDegree()) ? right.coeffs[i] : 0;
            newCoeffs[i] = c1 + c2;
        }
        this.coeffs = newCoeffs;
        return this; 
    }

    
    public MyPolynomial multiply(MyPolynomial right) {
        int newDegree = this.getDegree() + right.getDegree();
        double[] newCoeffs = new double[newDegree + 1];
        for (int i = 0; i <= this.getDegree(); i++) {
            for (int j = 0; j <= right.getDegree(); j++) {
                newCoeffs[i + j] += this.coeffs[i] * right.coeffs[j];
            }
        }
        this.coeffs = newCoeffs;
        return this; 
    }
}