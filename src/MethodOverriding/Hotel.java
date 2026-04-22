package MethodOverriding;

public class Hotel {
	void diningDinner(int item, String seatsbooked) {
		System.out.println(item+""+seatsbooked);
	}
	void diningDinner(String seatsbooked, int item) {
		System.out.println(seatsbooked+""+item);
		}
	void diningDinner(int item) {
		System.out.println(item);

	}
	
	public static void main(String[] args) {
		Hotel h = new Hotel();
		h.diningDinner(4, "10,booked");
		
	}
}

