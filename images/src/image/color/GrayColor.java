package image.color;

public class GrayColor {
    private static final int MAX_VALUE = 256 ; 
    private static final int MIN_VALUE = 0  ;  
    private int grayLevel ; 

    public GrayColor(int grayLevel ) { 

        if (grayLevel < MIN_VALUE && grayLevel > MAX_VALUE ) { 
            throw new IllegalArgumentException("Value Must Be Between " + MIN_VALUE + "AND" + MAX_VALUE ) ; 
        }else {
              this.grayLevel = grayLevel ; 
        }
    }

    public int getGrayLevel() {
         return this.grayLevel ; 
    }

    public boolean equals(Object o) {
        if (!(o instanceof GrayColor)) {
             return false ; 
        }
        GrayColor other = (GrayColor) o ;  
        return this.grayLevel == other.grayLevel ; 
    }

    public static GrayColor WHITE = new  GrayColor(MAX_VALUE) ; 
    public static GrayColor BLACK = new GrayColor(MIN_VALUE) ; 
}
