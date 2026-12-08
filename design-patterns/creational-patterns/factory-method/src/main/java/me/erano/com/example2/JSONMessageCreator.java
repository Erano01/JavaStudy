package me.erano.com.example2;

import me.erano.com.example2.product.JSONMessage;
import me.erano.com.example2.product.Message;

//Concrete Creator
public class JSONMessageCreator extends MessageCreator{

	@Override
	protected Message createMessage() {
		return new JSONMessage();
	}

	
}
