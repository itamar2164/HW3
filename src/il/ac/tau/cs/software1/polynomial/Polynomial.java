package il.ac.tau.cs.software1.polynomial;


/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficientArr;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficientArr=new double[1];
		this.coefficientArr[0]=0.0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficientArr=new double[coefficients.length];
		for (int i=0; i<coefficients.length; i++)
			this.coefficientArr[i]=coefficients[i];
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i=this.coefficientArr.length-1;i>=0;i--){
			if (coefficientArr[i]!=0.0)
				return i;
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n<coefficientArr.length)
			return coefficientArr[n];
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n<coefficientArr.length)
			coefficientArr[n]=c;
		else{
			double[] a=new double[n+1];
			for (int i=0; i<n;i++){
				if (i<coefficientArr.length)
					a[i]=coefficientArr[i];
				else
					a[i]=0.0;
			}
			a[n]=c;
			this.coefficientArr=a;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		double[] returner=new double[Math.max(this.getDegree(),polynomial.getDegree())+1];
		for (int i=0;i<=this.getDegree();i++)
			returner[i]+=this.coefficientArr[i];
		for(int i=0;i<=polynomial.getDegree();i++)
			returner[i]+=polynomial.getCoefficient(i);
		return new Polynomial(returner);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] returner = new double[this.getDegree()+1];
		for (int i=0;i<=this.getDegree();i++)
			returner[i]=(this.coefficientArr[i] * a);
		return new Polynomial(returner);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double res=0;
		for (int i=0;i<=this.getDegree();i++)
			res+=(Math.pow(x,i))*this.coefficientArr[i];
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		double[] returner=this.coefficientArr.clone();
		for (int i=1;i<=this.getDegree();i++)
			returner[i]*=i;
		for (int i=0;i<this.getDegree();i++){
			returner[i]=returner[i+1];
		}
		returner[returner.length-1]=0.0;
		
		return new Polynomial(returner);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		return ((this.getFirstDerivation().computePolynomial(x))==0.0)&&((this.getFirstDerivation().getFirstDerivation().computePolynomial(x)!=0.0));
	}
}
