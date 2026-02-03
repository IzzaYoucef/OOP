package image;

import image.color.GrayColor;

public class Image implements ImageInterface {

    private int width;     // nombre de colonnes
    private int height;    // nombre de lignes
    private Pixel[][] arrayOfPixels;

    
    public Image(int width, int height) {
        this.width = width;
        this.height = height;
        this.arrayOfPixels = new Pixel[height][width]; // [ligne][colonne]

        // Initialisation en blanc
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                this.arrayOfPixels[y][x] = new Pixel(GrayColor.WHITE);
            }
        }
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }
    
    public Pixel[][] getArrayOfPixcPixels() {
          return this.arrayOfPixels ; 
    }
    public Pixel getPixel(int x, int y) throws UnknownPixelException {
        if (x < 0 || y < 0 || x >= this.width || y >= this.height) {
            throw new UnknownPixelException();
        }
        return this.arrayOfPixels[y][x]; // ligne = y, colonne = x
    } 

    public void setPixel(int y  , int x , Pixel pixel) {
          this.arrayOfPixels[y][x] = pixel ; 
    }

    public void changeColorPixel(int x, int y, GrayColor color) throws UnknownPixelException {
        if (x < 0 || y < 0 || x >= this.width || y >= this.height) {
            throw new UnknownPixelException();
        }
        this.arrayOfPixels[y][x].setColor(color);
    }

    public void fillRectangle(int x, int y, int width, int height, GrayColor color) {
        for (int i = y; i < y + height && i < this.height; i++) {
            for (int j = x; j < x + width && j < this.width; j++) {
                try {
                    this.changeColorPixel(j, i, color);
                } catch (UnknownPixelException e) {
                    // on ignore
                }
            }
        }
    } 

    public Image negative() {
          for(int y = 0 ; y < this.height ; y++) {
               for(int x = 0 ; x < this.width ; x++) {
                   this.arrayOfPixels[y][x].setColor(new GrayColor(255 - this.arrayOfPixels[y][x].getColor().getGrayLevel()));
               }
          } 
          return this ; 
    }


   /**
 * Réalise une extraction de contours (« edge detection ») à partir de l’image courante.
 *
 * <p>L’algorithme utilise une variation simple du gradient :
 * un pixel est considéré comme appartenant à un contour si la différence entre
 * son niveau de gris et celui du pixel situé à sa droite ou en dessous est
 * supérieure au seuil donné.</p>
 *
 * <p>Les étapes de l’algorithme sont :</p>
 * <ol>
 *   <li>Créer une nouvelle image blanche de même taille que l’image originale.</li>
 *   <li>Pour chaque pixel (sauf dernière ligne et dernière colonne),
 *       comparer son niveau de gris avec celui du pixel à droite
 *       et celui du pixel en dessous.</li>
 *   <li>Si l’une des différences dépasse le seuil, le pixel correspondant
 *       dans l’image résultat est mis en noir (niveau 0).</li>
 *   <li>Sinon, il reste blanc (niveau 255).</li>
 * </ol>
 *
 * @param threshold seuil de détection : deux pixels sont « très différents »
 *                  si la différence absolue de leurs niveaux de gris est > threshold.
 * @return une nouvelle image contenant uniquement les contours.
 */


    public Image edgeExtraction(int threshold) {

    int width = this.getWidth();
    int height = this.getHeight();

    // 1. création d'une image blanche
    Image result = new Image(width, height);

    // 2. détection de contours
    for (int y = 0; y < height - 1; y++) {
        for (int x = 0; x < width - 1; x++) {

            int p  = getPixel(y, x).getColor().getGrayLevel();
            int pr = getPixel(y + 1, x).getColor().getGrayLevel();
            int pb = getPixel(y, x + 1).getColor().getGrayLevel();

            boolean contour =
                Math.abs(p - pr) > threshold ||
                Math.abs(p - pb) > threshold;

            if (contour) {
                result.setPixel(y, x, new Pixel(GrayColor.BLACK)); // noir
            }
        }
    }

    return result;
}

}
