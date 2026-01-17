
public class PatternProgram {
	public static void main(String[] args) {
		
		/*for(int i=0;i<5;i++){
			System.out.print("*");
		} 
		*/ 
		// output *****
		
		
		
		/*int n=14;
		for(int i=0;i<5;i++){
			for(int j=0;j<n;j++) {
				System.out.print("*");
				} 
			
			System.out.println();
		}
		*/
		//output- **************
		//        **************
		//        **************
		//        **************
		//        **************
		
		
		
		/*int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(i + " " + j);
			}
			System.out.println();
		}
		*/
		// output=0 00 10 20 30 4
		//        1 01 11 21 31 4
		//        2 02 12 22 32 4
		//        3 03 13 23 33 4
		//        4 04 14 24 34 4
		
		
		/*int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==0 || j==0 || i==n-1 || j==n-1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			      System.out.println();
		}
		*/
		//output-*****
		//       *   *
		//       *   *
		//       *   *
		//       *****
		
		
		
		
		/*int n=11;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				//if(j==0 || j==0 || i==n-1 || j==n-1) {
				if(i==0 || j==(n-1)/2){
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			      System.out.println();
		}
		*/
		
		// output - ***********
	    //               *     
	    //               *     
	    //               *     
	    //               *     
	    //               *     
	    //               *     
	    //               *     
	    //               *     
	    //               *     
	    //               *  
		
		
		/*int n=11;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				//if(j==0 || j==0 || i==n-1 || j==n-1) {
				//if(i==0 || j==(n-1)/2){
				if(i==0 || j==0 || i==(n-1)/2 || i==n-1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			      System.out.println();
		}
		*/
		// output - ***********
		//          *          
		//          *          
		//          *          
		//          *          
		//          ***********
		//          *          
		//          *          
		//          *          
		//          *          
		//          ***********
		
		
		/*int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				//if(j==0 || j==0 || i==n-1 || j==n-1) {
				//if(i==0 || j==(n-1)/2){
				//if(i==0 || j==0 || i==(n-1)/2 || i==n-1) {
				if(i==0 || j==0 || i==n-1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			      System.out.println();
		}
		*/
		
		// output - *****
		//          *    
		//          *    
		//          *    
		//          *****
		
		
		/*int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==0 && j>0 || i==n-1 && j>0 || j==0 && i>0 && i<n-1){				
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			      System.out.println();
		}
		*/
		// output- ****
		//        *    
		//        *    
		//        *    
		 //        ****
		
		/*int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==(n-1)/2 || j==0 && i>0 || j==n-1 && i>0 || i==0 && j>0 && j<n-1){				
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			      System.out.println();
		}
		*/
		
		 //output-    *** 
		 //          *   *
		 //          *****
		 //          *   *
		 //          *   *
		
		
		
		
		/*int n=10;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(j==0 || i==0 && j<n-1 || i==(n-1)/2 && j<n-1 || i==n-1 && j<n-1 || j==n-1 && i>0 && i<n-1 && i!=(n-1)/2){				
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			      System.out.println();
		}
		*/
		
		// output-********* 
		//        *        *
		//        *        *
		//        *        *
		//        ********* 
		//        *        *
		//        *        *
		//        *        *
		//        *        *
		//        ********* 
		
		/*int n=11;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(j==0 || i==0 && j<n-1 || i==(n-1)/2 && j<n-1 || i==n-1 && j<n-1 || j==n-1 && i>0 && i<n-1 && i!=(n-1)/2){				
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			System.out.print("  ");
			
			for(int j=0;j<n;j++) {
				if(i==(n-1)/2 || j==0 && i>0 || j==n-1 && i>0 || i==0 && j>0 && j<n-1){				
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
				
			   System.out.println();
		}
	}
	*/
	
	//output-**********    ********* 
	//       *         *  *         *
	//       *         *  *         *
	//       *         *  *         *
	//       *         *  *         *
	//       **********   ***********
	//       *         *  *         *
	//       *         *  *         *
	//       *         *  *         *
	//       *         *  *         *
	//       **********   *         *

		
		
		int n=11;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(i==j || i+j==n-1  ){				
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			System.out.print("  " );
			      
			      for(int j=0;j<n;j++) {
						if(i==j || i+j==n-1 || i==0 || j==0 || i==n-1 || j==n-1 ){				
						System.out.print("*");
						}
						else {
							System.out.print(" ");
						}
						}
					System.out.print("  " );
					
					
			for(int j=0;j<n;j++) {
					if(i+j==(n-1)/2 || j-i==(n-1)/2 || i==(n-1)/2) {			
				System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				}
			System.out.print("  " );
			
			for(int j=0;j<n;j++) {
				if(i+j==(n-1)/2 || j-i==(n-1)/2 || i-j==(n-1)/2 || i+j==(n-1)+(n-1)/2) {			
			System.out.print("*");
			}
			else {
				System.out.print(" ");
			}
			}
		System.out.print("  " );
		
		for(int j=0;j<n;j++) {
			if( i+j==n-1 || i==j && i<=(n-1)/2 ){				
			System.out.print("*");
			}
			else {
				System.out.print(" ");
			}
			}
		System.out.print("  " );
		
		for(int j=0;j<n;j++) {
			if(j==0 || i+j==(n-1)/2 || i-j==(n-1)/2){				
			System.out.print("*");
			}
			else {
				System.out.print(" ");
			}
			}
		System.out.print("  " );
		
		for(int j=0;j<n;j++) {
			if(j==0 || j==n-1 || i==j){				
			System.out.print("*");
			}
			else {
				System.out.print(" ");
			}
			}
		System.out.print("  " );
		
		for(int j=0;j<n;j++) {
			if(i==0 || i==n-1 || i+j==(n-1)){				
			System.out.print("*");
			}
			else {
				System.out.print(" ");
			}
			}
		System.out.print("  " );
			      System.out.println();
		}

					
					
					    
				
				
		
		
		// output- *         ***********       *            *       *         *  *    *       *         *  ***********  
		 //         *        *  **       **      * *          * *       *       *   *   *        **        *           *   
		 //          *     *    * *     * *     *   *        *   *       *     *    *  *         * *       *          *    
		  //          *   *     *  *   *  *    *     *      *     *       *   *     * *          *  *      *         *     
		  //           * *      *   * *   *   *       *    *       *       * *      **           *   *     *        *      
		   //           *       *    *    *  ***********  *         *       *       *            *    *    *       *       
		  //           * *      *   * *   *                *       *       *        **           *     *   *      *        
		   //         *   *     *  *   *  *                 *     *       *         * *          *      *  *     *         
		  //         *     *    * *     * *                  *   *       *          *  *         *       * *    *          
		 //         *       *   **       **                   * *       *           *   *        *        **   *           
		//         *         *  ***********                    *       *            *    *       *         *  ***********  

		        
		
		
		}


		

			}

		
	



