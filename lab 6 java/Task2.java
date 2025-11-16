import java.util.Scanner;
	public class Task2{
	public static void main (String[]args){
	Scanner sc=new Scanner(System.in);
	int count=0;
	int num;
	System.out.println("enter N no of  integers ending with zero");
	num=sc.nextInt();
	while(num!=0){
	if(num%2==0){
	count++;}
	num=sc.nextInt();}
	System.out.println("the number of even integers"+ count);
	}}
	