package riccardogulin.u5d13.chain;

public class AuthenticationHandler extends BaseHandler {
	@Override
	public void doFilter(User user) {
		System.out.println("SONO L'AUTHENTICATION HANDLER");
		if (user.getEmail().equals("admin@gmail.com") && user.getPassword().equals("1234")) {
			System.out.println("Credenziali OK!");
			this.next(user);
		} else System.out.println("Credenziali errate!");
	}
}
