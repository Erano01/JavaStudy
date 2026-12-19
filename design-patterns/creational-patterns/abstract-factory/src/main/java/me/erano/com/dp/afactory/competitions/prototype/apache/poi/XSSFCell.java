package me.erano.com.dp.afactory.competitions.prototype.apache.poi;

// org.apache.poi.xssf.usermodel.XSSFCell
public class XSSFCell {

    private double value;
    private final CellStyle style;

    public XSSFCell(double value, CellStyle style) {
        this.value = value;
        this.style = style;
    }

    // Değer ayrılır, stil bilerek ortak kalır.
    XSSFCell copy() {
        return new XSSFCell(value, style);
    }

    public void setCellValue(double value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return style.format(value);
    }
}
