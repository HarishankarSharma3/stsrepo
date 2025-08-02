package max.thread;

public class ThreadDemo {
public static void main(String[] args) {
	//frist thread
	
	Runnable thread1=()->{
		for(int i=1;i<=10;i++)
		{
			System.out.println("values of i is-"+i);
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	};
	    Thread t = new Thread (thread1);
	    t.setName("Harry");
	    t.start();
	    
	    
	    
	    Runnable t2=()->{
	    	for(int i=1;i<=10;i++)
	    	{
	    		System.out.println(i*2);
	    	}
	    	try {
				Thread.sleep(2000);
				t.start();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    	
	    	
	    };
	    Thread tr=new Thread(t2);
	    tr.start();
}
}
