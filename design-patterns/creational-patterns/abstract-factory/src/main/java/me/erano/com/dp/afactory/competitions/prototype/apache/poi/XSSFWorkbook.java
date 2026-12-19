package me.erano.com.dp.afactory.competitions.prototype.apache.poi;

import java.util.ArrayList;
import java.util.List;

// org.apache.poi.xssf.usermodel.XSSFWorkbook -> Excel dosyası
//
// Neden Abstract Factory değil: kopyalanan sayfanın içeriğini kullanıcı çalışma zamanında doldurdu.
// Factory bir nesneyi baştan yaratır, kullanıcının o ana kadar ne yazdığını bilemez.
// collaborations.prototype'tan farkı: orada prototype'ı factory saklar, burada zaten client'ın elindedir.
public class XSSFWorkbook {

    private final List<XSSFSheet> sheets = new ArrayList<>();

    public XSSFSheet createSheet(String name) {
        return add(new XSSFSheet(name));
    }

    // Excel'deki "sayfayı kopyala".
    public XSSFSheet cloneSheet(int sheetNum, String newName) {
        return add(sheets.get(sheetNum).copy(newName));
    }

    private XSSFSheet add(XSSFSheet sheet) {
        sheets.add(sheet);
        return sheet;
    }
}
