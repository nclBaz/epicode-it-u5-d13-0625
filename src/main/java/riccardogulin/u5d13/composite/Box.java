package riccardogulin.u5d13.composite;

import java.util.ArrayList;
import java.util.List;

public class Box implements Component {
	private List<Component> children = new ArrayList<>();

	public void add(Component child) {
		this.children.add(child);
	}

	@Override
	public double getPrice() {
		return children.stream().mapToDouble(Component::getPrice).sum();
	}
}
