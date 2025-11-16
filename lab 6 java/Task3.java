import java.util.Scanner;
	public class Task3{
	public static void main (String[]args){
	Scanner sc=new Scanner(System.in);
	int prev;
	int current;
	int count=0;
	System.out.println("enter the no of integers ending with 0");
	 prev=sc.nextInt();
	
	while(true){
current=sc.nextInt();
	if (current==0){
		break;}
	if(current>prev){
		count++;
	prev=current;}}
	
	System.out.println("the elements greater than their neighbours are:"+count);}}