package practice24.task1;

public class Complex {
    private final int real;
    private final int image;

    public Complex() { this(0, 0); }
    public Complex(int real, int image) { this.real = real; this.image = image; }
    public int getReal() { return real; }
    public int getImage() { return image; }

    @Override public String toString() {
        return real + (image < 0 ? " - " + -(long) image : " + " + image) + "i";
    }
}

