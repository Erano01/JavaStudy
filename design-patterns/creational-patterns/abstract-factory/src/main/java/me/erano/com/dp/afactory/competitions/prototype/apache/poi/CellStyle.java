package me.erano.com.dp.afactory.competitions.prototype.apache.poi;

// org.apache.poi.ss.usermodel.CellStyle
// Çalışma kitabına aittir, hücreler ve kopyaları aynı stili paylaşır.
public final class CellStyle {

    private final String dataFormat;

    public CellStyle(String dataFormat) {
        this.dataFormat = dataFormat;
    }

    public String format(double value) {
        return String.format(dataFormat, value);
    }
}
