package operators;

public class OperatorBitwise {

	public static void main(String[] args) {
		
		int a=4;
		
		a++;
		a+=3;
		--a;
		System.out.println(a++);
		a%=2;
		System.out.println(a>>3);
		System.out.println(a+3);
		a++;
		System.out.println(a);
		
		int b=9;
		
		b++;
		b+=3;
		--b;
		System.out.println(++b);
		b%=2;
		System.out.println(b>>2);
		System.out.println(b+9);
		b++;
		System.out.println(b);
		
		int c=7;
		
		c++;
		c+=3;
		--c;
		c++;
		System.out.println(c++);
		c%=3;
		System.out.println(c>>1);
		System.out.println(c+6);
		c++;
		System.out.println(c);
		
		int d=8;
		
		d++;
		d+=3;
		--d;
		d++;
		System.out.println(++d);
		d%=2;
		System.out.println(d>>2);
		System.out.println(d+7);
		d++;
		System.out.println(d);
	}
}


        
