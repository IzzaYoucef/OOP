package image;

import image.color.GrayColor;

public class Pixel {
    private GrayColor color;

    public Pixel(GrayColor color) {
        this.color = color;
    }

    public void setColor(GrayColor newColor) {
        this.color = newColor;
    }

    public GrayColor getColor() {
        return this.color;
    } 
    
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Pixel)) return false;
        Pixel other = (Pixel) o;
        return this.color.equals(other.color);
    }

    public int colorLevelDifference(Pixel other) {
        return Math.abs(this.color.getGrayLevel() - other.color.getGrayLevel());
    }
}
