package riccardogulin.u5d13.composite;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Product implements Component {
	private String name;
	private double price;

	@Override
	public double getPrice() {
		return this.price;
	}
}
