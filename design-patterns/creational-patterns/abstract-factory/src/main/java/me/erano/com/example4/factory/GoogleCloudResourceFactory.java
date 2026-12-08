package me.erano.com.example4.factory;

import me.erano.com.example4.product.GoogleCloudStorage;
import me.erano.com.example4.product.GoogleComputeEngineInstance;
import me.erano.com.example4.product.Instance;
import me.erano.com.example4.product.Instance.Capacity;
import me.erano.com.example4.product.Storage;

public class GoogleCloudResourceFactory extends ResourceFactory{

	@Override
	public Instance createInstance(Capacity capacity) {
		return new GoogleComputeEngineInstance(capacity);
	}

	@Override
	public Storage createStorage(int capacityMib) {
		return new GoogleCloudStorage(capacityMib);
	}

	
}
