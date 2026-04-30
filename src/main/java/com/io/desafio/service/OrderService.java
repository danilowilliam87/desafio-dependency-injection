package com.io.desafio.service;

import org.springframework.stereotype.Service;

import com.io.desafio.model.Order;

@Service
public class OrderService {
	
	private ShippingService service;

    public OrderService(ShippingService service) {
		super();
		this.service = service;
	}

	public Double total(Order order){
		return calculateDiscount(order) + this.service.shippment(order);
    }
	
	private Double calculateDiscount(Order order) {
		
		if(order.getDiscount().equals(0.0)) {
			return order.getBasic();
		}
		
		return order.getBasic() - (order.getBasic() * (order.getDiscount() / 100.0));
	}

}
