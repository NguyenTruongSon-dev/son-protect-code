class Point2D
{
    private float x;
    private float y;

    public Point2D()
    {
        this.x = 0;
        this.y = 0;
    }

    public Point2D(float x, float y)
    {
        this.x = x;
        this.y = y;
    }

    public float getX()
    {
        return x;
    }

    public float getY()
    {
        return y;
    }
}

class Triangle
{
    private float width = 0.0f;
    private float height = 0.0f;

    public Triangle()
    {
        this.width = 0.0f;
        this.height = 0.0f;
    }

    public Triangle(float width, float height)
    {
        this.width = width;
        this.height = height;
    }

    public float getWidth()
    {
        return width;
    }

    public float getHeight()
    {
        return height;
    }

    public void setWidth(float width)
    {
        this.width = width;
    }

    public void setHeight(float height)
    {
        this.height = height;
    }

    public String toString()
    {
        return "Triangle{" +
                "width=" + width +
                ", height=" + height +
                '}';
    }

}

class Fraction
{
    private int numerator;
    private int denominator;

    public Fraction()
    {
        this.numerator = 0;
        this.denominator = 1;
    }

    public Fraction(int numerator, int denominator)
    {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public Fraction(Fraction other)
    {
        this.numerator = other.numerator;
        this.denominator = other.denominator;
    }

    public Fraction add(Fraction other)
    {
        int newNumerator = this.numerator * other.denominator + other.numerator * this.denominator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }

    public Fraction subtract(Fraction other)
    {
        int newNumerator = this.numerator * other.denominator - other.numerator * this.denominator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }

    public Fraction multiply(Fraction other)
    {
        int newNumerator = this.numerator * other.numerator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }

    public Fraction divide(Fraction other)
    {
        int newNumerator = this.numerator * other.denominator;
        int newDenominator = this.denominator * other.numerator;
        return new Fraction(newNumerator, newDenominator);
    }

    public String toString()
    {
        return numerator + "/" + denominator;
    }
}