package com;

import java.util.HashSet;

public class Substream {
	
	public static void main(String[] args) {
		
		String s = "ababbabc";
		
		HashSet<Character> set = new HashSet<>();

	    int left = 0;
	    int maxLength = 0;

	    for (int right = 0; right < s.length(); right++) {

	    	set.add(s.charAt(right));
	    	
	        while (set.contains(s.charAt(right))) {

	            set.remove(s.charAt(left));
	            left++;
	        }

	        
             // window length
	        maxLength = Math.max(maxLength, right - left + 1);
	        
	        
	        
	    }
		
	    System.out.println("Max length of longest substring : "+maxLength);
	    
}
			
			
			
		
		
	}


