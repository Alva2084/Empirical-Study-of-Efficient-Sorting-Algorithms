//Adolfo Alvarez Jr

package DataGenerator;

public final class DatasetNaming {

    /**
     * Builds a standard file name.
     */
    public static String buildFileName(String sizeCategory, String orderCategory, int fileNumber) {
        return String.format("%s_%s_%02d.txt", sizeCategory, orderCategory, fileNumber);
    }
}