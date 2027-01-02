package StreamApi_Practice;

import java.util.List;

public class filterandlistwithcustom {
	
		public static void main(String[] args)
		{
			List<Novel> list = List.of(new Novel("The Guid",345.4,200),
					new Novel("Godan",233.33,400),
					new Novel("The white tiger",500.5,600),
					new Novel("North",500,300));
			
			System.out.println(list);
			
			list.stream()
			    .filter((i)->{return i.pages>300;})
			    .forEach((i)->{System.out.println(i);});
		}

}

class Novel
{
	double price;
	String name;
	int pages;
	
	public Novel(String name,double price,int pages)
	{
		this.price = price;
		this.name = name;
		this.pages = pages;
	}
	
	public String toString()
	{
		return "Name:"+name+ ", Price:"+price+ ",Pages:"+pages;
	}
}
