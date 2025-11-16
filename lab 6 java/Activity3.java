public class Activity3{
	public static void main (String[]args){
	int sum=0;
	int number=0;
	while(number<20){
		number++;
		sum=sum+number;
		if(sum >=100)
		break;
	}
	System.out.println("the number is"+ number);
	System.out.println("the sum is"+ sum);
}
}
	