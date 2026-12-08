package me.erano.com.example4.factory;

import me.erano.com.example4.product.Instance;
import me.erano.com.example4.product.Instance.Capacity;
import me.erano.com.example4.product.Storage;

public abstract class ResourceFactory {

	public abstract Instance createInstance(Capacity capacity);
	public abstract Storage createStorage(int capacityMib);
}
