package com.io.desafio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.io.desafio.model.Order;
import com.io.desafio.service.OrderService;

@SpringBootApplication
public class DesafioDependencyInjectionApplication implements CommandLineRunner{
	
	private OrderService orderService;
	
	public DesafioDependencyInjectionApplication(OrderService orderService) {
		this.orderService = orderService;
	}

	public static void main(String[] args) {
		SpringApplication.run(DesafioDependencyInjectionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		Order order = new Order();
		order.setCode(1034L);
		order.setBasic(150.00);
		order.setDiscount(20.0);
		
		Order order2 = new Order();
		order2.setCode(2282L);
		order2.setBasic(800.00);
		order2.setDiscount(10.0);
		
		Order order3 = new Order();
		order3.setCode(1309L);
		order3.setBasic(95.90);
		order3.setDiscount(0.0);
		
		showOrder(order);
		showOrder(order2);
		showOrder(order3);
	}
	
	private void showOrder(Order order) {
		System.out.println("Pedido código : " + order.getCode());
		System.out.println(String.format("Valor total: R$ %.2f\n", orderService.total(order)));
	}
}
