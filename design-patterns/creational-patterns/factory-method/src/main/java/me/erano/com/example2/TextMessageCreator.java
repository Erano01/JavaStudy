package me.erano.com.example2;

import me.erano.com.example2.product.Message;
import me.erano.com.example2.product.TextMessage;

//Concrete Creator
public class TextMessageCreator extends MessageCreator{

	@Override
	protected Message createMessage() {
		return new TextMessage();
	}

	
}
