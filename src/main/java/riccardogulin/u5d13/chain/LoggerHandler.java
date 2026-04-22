package riccardogulin.u5d13.chain;

public class LoggerHandler extends BaseHandler {
	@Override
	public void doFilter(User user) {
		System.out.println("Sono il Logger");
		System.out.println("Ho ricevuto il seguente utente: " + user);
		this.next(user);
	}
}
