package main;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class Throws {
	
	{
	public static void main(String[] args) throws IOException
	{
	String str;
	System.out.println("Enter a string");
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	str=br.readLine();
	System.out.println("String is " +str);
	}
	}


}
