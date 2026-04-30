package com.io.desafio.service;

import org.springframework.stereotype.Service;

import com.io.desafio.model.Order;

@Service
public class ShippingService {

    public Double shippment(Order order){
        
    	if(order.getBasic() < 100.00) {
    		return 20.00;
    	}
    	
    	if(order.getBasic() >= 100.00 && order.getBasic() < 200.00) {
    		return 12.00;
    	}
    	
        return 0.0;
    }
}
