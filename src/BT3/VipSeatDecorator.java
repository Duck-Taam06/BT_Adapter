package BT3;

public class VipSeatDecorator extends TicketDecoration{

	public VipSeatDecorator(Ticket ticket) {
		super(ticket);
	}
	
	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		return ticket.getPrice()+30000;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return ticket.getDescription() + "+ Ghe Vip";
	}


}
