package me.erano.com;

import me.erano.com.gof.drawing.TextShapeClassAdapter;
import me.erano.com.example1.BusinessCardDesigner;
import me.erano.com.example1.Employee;
import me.erano.com.example1.EmployeeClassAdapter;
import me.erano.com.example2.EmployeeObjectAdapter;
import me.erano.com.gof.drawing.DrawingEditor;
import me.erano.com.gof.drawing.Line;
import me.erano.com.gof.drawing.Shape;
import me.erano.com.gof.drawing.TextShape;
import me.erano.com.gof.drawing.TextView;

public class Application {

	public static void main(String[] args) {
		gofClassAdapter();

//		ex1
		EmployeeClassAdapter classAdapter = new EmployeeClassAdapter();
		Employee employee = populateEmployeeData(classAdapter); //this is util method, this is optional
		BusinessCardDesigner designer = new BusinessCardDesigner();
		String card1  = designer.designCardCustomer(classAdapter);
		System.out.println(card1);
		
		System.out.println("--------------------------");
		
//		ex2
		EmployeeObjectAdapter objectAdapter = new EmployeeObjectAdapter(employee);
		String card2 = designer.designCardCustomer(objectAdapter);
		System.out.println(card2);
		
		System.out.println("--------------------------");
//		gof.drawing -> GoF Motivation (object adapter)
		DrawingEditor editor = new DrawingEditor();
		String editorOperations = "";
		
		Shape line = new Line();
		editorOperations += editor.draw(line);
		
		TextView adaptee = new TextView();
		Shape adapter = new TextShape(adaptee);
		editorOperations += "\n" + editor.draw(adapter);
		System.out.println(editorOperations);
		
//		ex3
		//java.io.InputStreamReader and java.io.OutputStreamWriter classes are examples of object adapters.
		//These classes adapt existing InputStream/OutputStream object to a Reader/Writer interface.
	}
	
	private static Employee populateEmployeeData(Employee employee) {
		employee.setFullName("Ali");
		employee.setJobTitle("Android Game Developer");
		employee.setOfficeLocation("Microsoft, LA");
		return employee;
	}

	// gof.drawing -> GoF Sample Code'daki class adapter (s. 146-147), object adapter main içinde
	private static void gofClassAdapter() {
		System.out.println(new DrawingEditor().draw(new TextShapeClassAdapter()));
	}
}
