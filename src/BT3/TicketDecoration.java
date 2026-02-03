package BT3;

public class TicketDecoration implements Ticket {
	protected Ticket ticket;
	public TicketDecoration(Ticket ticket) {
		this.ticket=ticket;
	}
	
	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		return ticket.getPrice();
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return ticket.getDescription();
	}

}
