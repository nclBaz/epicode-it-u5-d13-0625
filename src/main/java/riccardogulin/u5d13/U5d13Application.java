package riccardogulin.u5d13;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import riccardogulin.u5d13.composite.Box;
import riccardogulin.u5d13.composite.Product;

@SpringBootApplication
public class U5d13Application {

	public static void main(String[] args) {

		SpringApplication.run(U5d13Application.class, args);

		// ************************** CHAIN **************************
//		User admin = new User("admin@gmail.com", "1234", "USER");
//
//		LoggerHandler loggerHandler = new LoggerHandler();
//		AuthenticationHandler authenticationHandler = new AuthenticationHandler();
//		RoleCheckerHandler roleCheckerHandler = new RoleCheckerHandler();
//
//		// IMPOSTO L'ORDINE DELLA CATENA
//
////		loggerHandler.setNext(authenticationHandler);
////		authenticationHandler.setNext(roleCheckerHandler);
//		// Logger -> Authentication -> RoleChecker
//		// FACCIAMO PARTIRE LA CATENA
//		// loggerHandler.doFilter(admin);
//
//		roleCheckerHandler.setNext(authenticationHandler);
//		authenticationHandler.setNext(loggerHandler);
//		// RoleChecker -> Authentication -> Logger
//
//		roleCheckerHandler.doFilter(admin);

		// ************************** COMPOSITE **************************

		Box fedex = new Box();
		Box box1 = new Box();
		Box box2 = new Box();
		Product receipt = new Product("Receipt", 0);

		fedex.add(box1);
		fedex.add(box2);
		fedex.add(receipt);

		Product hammer = new Product("Hammer", 5);
		box1.add(hammer);

		Box box21 = new Box();
		Product iPhone = new Product("iPhone", 1000);
		Product headphones = new Product("Headphones", 50);
		box21.add(iPhone);
		box21.add(headphones);

		Box box22 = new Box();
		Product charger = new Product("Charger", 10);
		box22.add(charger);

		box2.add(box21);
		box2.add(box22);

		System.out.println("TOTALE");
		System.out.println(fedex.getPrice());

	}

}
