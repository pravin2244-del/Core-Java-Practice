package Multithreading_In_Java;

public class blocksyncronization {
	public static void main(String[] args) throws InterruptedException
	{
		RailwayTicket tht = new RailwayTicket();
		
		Thread t = new Thread(()->{
			tht.bookseat("Amar", 20);
			
		});
		
		Thread t1 = new Thread(()->{
			tht.bookseat("nitesh", 40);
		});
		
		Thread t2 = new Thread(()->{
			tht.bookseat("pravin", 60);
		});
		
		t.start();
		t1.start();
		t2.start();
		
		
	}


}

class RailwayTicket
{
	int seats = 100;
	
	
	public void bookseat(String user , int num) 
	{
		
		System.out.println("welcome to Indian railaways:"+user);
		
		System.out.println("user arrived:"+user+" wants to book:"+num);
		
		synchronized(this)
		{
			
		if(seats>num)
		{
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("seats available for booking seats:");
			
			System.out.println(this.seats = this.seats-num);
			
			System.out.println("user:"+user+"booked seats:"+num);
		     
			System.out.println("reaming seats:"+this.seats);
		}
		
		else
		{
			System.out.println("no enough seats are avalable:");
		}
		
		}
	}
}

