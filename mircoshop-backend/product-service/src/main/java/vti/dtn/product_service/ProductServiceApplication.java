package vti.dtn.product_service;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProductServiceApplication {

	public static void main(String[] args) {
		// Windows bao timezone "Asia/Saigon" (ten cu). Driver PostgreSQL gui ten nay khi ket noi,
		// nhung postgres:18 (Debian trixie) khong con alias cu -> loi "invalid value for parameter TimeZone".
		// Doi sang ten chuan IANA (cung mui gio UTC+7).
		if ("Asia/Saigon".equals(TimeZone.getDefault().getID())) {
			TimeZone.setDefault(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
		}
		SpringApplication.run(ProductServiceApplication.class, args);
	}

}
