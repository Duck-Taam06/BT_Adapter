package BT3;

public class DrinkDecorator extends TicketDecoration{

	public DrinkDecorator(Ticket ticket) {
		super(ticket);
	}
	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		return ticket.getPrice() + 15000;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return ticket.getDescription() + "+ Nuoc ngot";
	}

}
