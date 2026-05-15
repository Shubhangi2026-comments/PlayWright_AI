package javaPrograms;

public class StringProgram {

	public static void main(String[] args) {
		
		String original = "repoo";
		String reverse = " ";
		
		for(int i =0; i< original.length() ;i++)
	
		{
			
			reverse = original.charAt(i)+reverse;
			
		}
		
		System.out.println(reverse);
		// TODO Auto-generated method stub
		
		String name = "file";
		String name2 = name.concat("seema");
		System.out.println(name);
		

	}

}
