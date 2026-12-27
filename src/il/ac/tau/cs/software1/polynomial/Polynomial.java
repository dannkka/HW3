package il.ac.tau.cs.software1.polynomial;

public class Polynomial {

    private double[] coefficients;

    /*
     * Question 1: Creates the zero polynomial p(x) = 0
     */
    public Polynomial() {
        this.coefficients = new double[] { 0.0 };
    }

    /*
     * Question 1: Creates a polynomial with the given coefficients.
     * Copies the input array so external changes do not affect this polynomial.
     */
    public Polynomial(double[] coefficients) {
        this.coefficients = new double[coefficients.length];
        for (int i = 0; i < coefficients.length; i++) {
            this.coefficients[i] = coefficients[i];
        }
    }

    /*
     * Question 1: Returns the largest exponent with a non-zero coefficient,
     * or 0 for the zero polynomial / any constant polynomial.
     */
    public int getDegree() {
        for (int i = this.coefficients.length - 1; i >= 0; i--) {
            if (this.coefficients[i] != 0.0) {
                return i;
            }
        }
        return 0;
    }

    /*
     * Question 1: Returns the coefficient of x^n for n >= 0.
     * Returns 0.0 if n is larger than the degree.
     */
    public double getCoefficient(int n) {
        if (n < 0 || n >= this.coefficients.length) {
            return 0.0;
        }
        return this.coefficients[n];
    }

    /*
     * Question 2: Sets the coefficient of x^n to c.
     * Expands the internal array if n is beyond the current array length.
     */
    public void setCoefficient(int n, double c) {
        if (n >= this.coefficients.length) {
            double[] newCoefficients = new double[n + 1];
            for (int i = 0; i < this.coefficients.length; i++) {
                newCoefficients[i] = this.coefficients[i];
            }
            this.coefficients = newCoefficients;
        }
        this.coefficients[n] = c;
    }

    /*
     * Question 3: Returns a new polynomial representing this + polynomial.
     * Does not modify this or the argument.
     */
    public Polynomial adds(Polynomial polynomial) {
        int maxDegree = Math.max(this.getDegree(), polynomial.getDegree());
        double[] resultCoeffs = new double[maxDegree + 1];

        for (int i = 0; i <= maxDegree; i++) {
            resultCoeffs[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
        }

        return new Polynomial(resultCoeffs);
    }

    /*
     * Question 3: Returns a new polynomial representing this * a.
     * Does not modify this.
     */
    public Polynomial multiply(double a) {
        int deg = this.getDegree();
        double[] resultCoeffs = new double[deg + 1];

        for (int i = 0; i <= deg; i++) {
            resultCoeffs[i] = this.coefficients[i] * a;
        }

        return new Polynomial(resultCoeffs);
    }

    /*
     * Question 4: Evaluates the polynomial at x using Horner's method.
     */
    public double computePolynomial(double x) {
        double result = 0.0;
        for (int i = this.getDegree(); i >= 0; i--) {
            result = result * x + this.coefficients[i];
        }
        return result;
    }

    /*
     * Question 5: Returns the first derivative as a new polynomial.
     * The derivative of a constant (or zero polynomial) is the zero polynomial.
     */
    public Polynomial getFirstDerivation() {
        int deg = this.getDegree();
        if (deg == 0) {
            return new Polynomial();
        }

        double[] derivCoeffs = new double[deg];
        for (int i = 1; i <= deg; i++) {
            derivCoeffs[i - 1] = i * this.coefficients[i];
        }

        return new Polynomial(derivCoeffs);
    }

    /*
     * Question 6: Returns true iff f'(x) == 0 and f''(x) != 0 (exact comparison).
     */
    public boolean isExtrema(double x) {
        Polynomial firstDeriv = this.getFirstDerivation();
        Polynomial secondDeriv = firstDeriv.getFirstDerivation();

        return firstDeriv.computePolynomial(x) == 0.0 && secondDeriv.computePolynomial(x) != 0.0;
    }
}