package pu.fmi.webprogramming.service;

import org.springframework.stereotype.Component;

import pu.fmi.webprogramming.model.Courier;
import pu.fmi.webprogramming.model.Customer;
import pu.fmi.webprogramming.model.Delivery;
import pu.fmi.webprogramming.model.Warehouse;

import java.time.LocalDateTime;
import java.util.Objects;

@Component
public class DeliveryEstimator {

  public LocalDateTime estimateArrivalTime(Delivery delivery) {
	  int days = 0;

	  LocalDateTime deliveryTime = delivery.getCreatedAt();
	  String custCity = delivery.getCustomer().getCity();
	  String wareCity = delivery.getWarehouse().getCity();
	  Courier courier = delivery.getCourier();


	  if(Objects.equals(wareCity, custCity) ) { days = 1;}
	  else { days = 3;}

	  if(courier == null) { days+=2;}
	  
	  return deliveryTime.plusDays(days);

  }
}
