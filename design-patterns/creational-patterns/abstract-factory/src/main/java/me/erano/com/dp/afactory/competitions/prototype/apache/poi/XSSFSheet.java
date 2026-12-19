package me.erano.com.dp.afactory.competitions.prototype.apache.poi;

import java.util.LinkedHashMap;
import java.util.Map;

// Prototype -> org.apache.poi.xssf.usermodel.XSSFSheet
public class XSSFSheet {

    private final String name;
    private final Map<String, XSSFCell> cells = new LinkedHashMap<>();

    XSSFSheet(String name) {
        this.name = name;
    }

    // Hücreler tek tek kopyalanır (deep copy). Sadece Map kopyalansaydı iki sayfa aynı hücreleri
    // paylaşır, birinde yapılan değişiklik diğerinde de görünürdü.
    XSSFSheet copy(String newName) {
        XSSFSheet copy = new XSSFSheet(newName);
        cells.forEach((address, cell) -> copy.cells.put(address, cell.copy()));
        return copy;
    }

    public void createCell(String address, double value, CellStyle style) {
        cells.put(address, new XSSFCell(value, style));
    }

    public XSSFCell getCell(String address) {
        return cells.get(address);
    }

    @Override
    public String toString() {
        return name + " " + cells;
    }
}
