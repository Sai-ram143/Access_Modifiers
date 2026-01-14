package p3;

import java.util.concurrent.locks.Lock;

public class MainClass 
{

	public static void main(String[] args) 
	
	{
		
		class3 ob =new class3();   
		ob.m1();
		
		Iclass ob1 = new Iclass();
		ob1.m1();
		ob1.m2();
		ob1.m3();
		
		 /*In class --- Multiple inheritance is not possible because 
		  of constructor dead lock. The extension class -> class3 will internally
		  call the parent or super() class. If two super()'s or two parents 
		  are there means it will confuse.. */
		 
		
			}

}
