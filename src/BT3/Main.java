package BT3;

public class Main {

	public static void main(String[] args) {
		Ticket ticket = new BaseTicket();
		ticket = new VipSeatDecorator(ticket);
		ticket = new PopcornDecorator(ticket);
		ticket = new DrinkDecorator(ticket);

		System.out.println(ticket.getDescription());
		System.out.println(ticket.getPrice());

 
	}

}
