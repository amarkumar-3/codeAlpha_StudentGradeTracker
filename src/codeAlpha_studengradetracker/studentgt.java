package codeAlpha_studengradetracker;
import java.util.Scanner;
public class studentgt {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter number of students");
		int a=s.nextInt();
		s.nextLine();//clear buffer
		String b[]=new String[a];
		System.out.println("Enter name of students");
		for(int i=0;i<a;i++)
		{
			b[i]=s.nextLine();
		
		}
		System.out.println("Enter number of subjects");
		int c=s.nextInt();
		s.nextLine();
		String d[]=new String[c];
		System.out.println("Enter name of subject");
		for(int j=0;j<c;j++)
		{
			d[j]=s.nextLine();
		
		}
		double f[][]=new double[a][c];
		
		for(int i=0;i<a;i++)
		{
			System.out.println("\nStudents: "+b[i].toUpperCase());
		
		    for(int j=0;j<c;j++)
		    {
              System.out.println("Enter marks for "+d[j].toUpperCase()+":");
              f[i][j]=s.nextDouble();
		    }
		}
		 System.out.println("=====STUDENT REPORT=====");
		double total[]=new double[c];
        for(int i=0;i<a;i++)
		{
			System.out.println("\nStudent: "+b[i].toUpperCase());
			double sum=0;
		    for(int j=0;j<c;j++)
		    {
              System.out.println(d[j].toUpperCase()+":"+f[i][j]);
              sum=sum+f[i][j];
		    }
		    total[i]=sum;
		    double avg=sum/c;
	       
	        
	        System.out.println("Percentage: "+avg+"%");
	        if(avg>=90)
	        {
	        	System.out.println("Grade: A+");
	        }
	        else if(avg>=80)
	        {
	        	System.out.println("Grade: A");
	        }
	        else if(avg>=70)
	        {
	        	System.out.println("Grade: B");
	        }
	        else if(avg>=60)
	        {
	        	System.out.println("Grade: C");
	        }
	        else if(avg>=50)
	        {
	        	System.out.println("Grade: D");
	        }
	        else
	        {
	        	System.out.println("Grade: Fail");
	        }
	    }
        
       
        
        

        double maxavg=total[0]/c;
        double minavg=total[0]/c;
        int highestIndex=0;
        int lowestIndex=0;
        
        for(int j=0;j<a;j++)
        {
        	double avg=total[j]/c;
        	if(avg>maxavg)
        	{
        		maxavg=avg;
        		highestIndex=j;
        	}
        	if(avg<minavg)
        	{
        		minavg=avg;
        		lowestIndex=j;
        	}
        	
        }
        System.out.printf("Topper: %-10s | Percentage: %.2f%%\n",b[highestIndex].toUpperCase(),maxavg);
        System.out.printf("Lower: %-10s  | Percentage: %.2f%%\n",b[lowestIndex].toUpperCase(),minavg);
        
        
        s.close();
     }

}


