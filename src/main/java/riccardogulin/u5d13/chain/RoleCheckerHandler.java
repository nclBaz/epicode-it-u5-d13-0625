package riccardogulin.u5d13.chain;

public class RoleCheckerHandler extends BaseHandler {
	@Override
	public void doFilter(User user) {
		System.out.println("SONO IL ROLE CHECKER");

		if (user.getRole().equals("ADMIN")) {
			System.out.println("Welcome Admin");
			this.next(user);
		} else {
			System.out.println("Solo gli admin possono passare!");
		}
	}
}
