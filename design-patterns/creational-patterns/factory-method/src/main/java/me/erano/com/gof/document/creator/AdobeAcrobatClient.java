package me.erano.com.gof.document.creator;

import me.erano.com.gof.document.product.Document;
import me.erano.com.gof.document.product.PDFDocument;

public class AdobeAcrobatClient extends Client{

	//Overriding factory method
	@Override
	public Document createDocument() {
		return new PDFDocument();
	}
	
}
