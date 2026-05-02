package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.Delivery;

public interface DeliveryService 
{
	public String addDelivery(Delivery supplier);
    public String deleteDelivery(int did);
}
