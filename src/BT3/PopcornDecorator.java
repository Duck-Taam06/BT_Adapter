package BT3;

public class PopcornDecorator extends TicketDecoration {

	public PopcornDecorator(Ticket ticket) {
		super(ticket);
	}

	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		return ticket.getPrice() + 20000;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return ticket.getDescription() + "+ Bong Ngo";
	}
}
