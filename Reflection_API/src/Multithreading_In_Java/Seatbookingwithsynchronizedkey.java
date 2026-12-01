package Multithreading_In_Java;

public class Seatbookingwithsynchronizedkey {
	
	public static void main(String[] args)
	{
		Theators tht = new Theators();
		
		Thread t = new Thread(()->{
			System.out.println("booking_1");
			tht.bookseat("alisha", 20);
			
		});
		
		Thread t1 = new Thread(()->{
			System.out.println("booking_2");
			tht.bookseat("nitesh", 4);
		});
		
		Thread t2 = new Thread(()->{
			System.out.println("booking_3");
			tht.bookseat("porus", 6);
		});
		
		t.start();
		t1.start();
		t2.start();
	}

}

class Theators
{
	int seats = 10;
	
	public synchronized void bookseat(String str , int num)
	{
		System.out.println("user arrived:"+str+" wants to book:"+num);
		
		if(seats>num)
		{
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("seats available for booking seats:");
			
			this.seats = this.seats-num;
			
			System.out.println("user:"+str+"booked seats:"+num);
		     
			System.out.println("reaming seats:"+this.seats);
		}
		
		else
		{
			System.out.println("no enough seats are avalable:");
		}
	}
}

