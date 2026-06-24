package com;

public class ReverseString {
	
	// Question : reverse words in a string.
	
	
	
	 public String reverseWords(String s) {
		   
		   StringBuilder st = new StringBuilder();
		   
	        String[] str = s.trim().split("//s+");
			
			for (int i = str.length-1; i >= 0 ; i--) {
				
	            st.append(str[i]) ;
	            
	            if (i > 0) {
	                
	            	st.append(" ");
	            }
	            
			}

			 System.out.print(st);  
	        return st.toString() ;
	    }
	
	
	public static void main(String[] args) {
       
		
		ReverseString rev = new ReverseString();
		
		rev.reverseWords("  hello world  ");
		
		
		
	}

}
