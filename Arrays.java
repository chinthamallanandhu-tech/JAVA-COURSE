
public class Arrays {
    public static void main(String[]args) {
             //arrays
             //--->always begins with 0 index,and ends with n-1.
             /* 1.create an array
        
                 int a[]={1,2,3,4,5};
                     System.out.println(a[]);*/
        
        
             /*2.access a variable :using the index we can access avariable  
                //single dimensional array
        
                int a[]={22,23,24,29,25};//array declaration
                System.out.println(a[4]);//accessing an element
                output:25  */
        
             // 3.change of an array.
               /*int a[]={22,23,24,25,26};
               System.out.println("before:"+a[0]);//a[0]=22
                a[0]=12234;
              System.out.println("after:"+a[0]);//a[0]=12234    */
        
              // 4.array length
              /* --> we can get the length of the array using the lenth poperty.
                getting the length of the array.
                
                int a[]={2,3,4,5,6,7,8,9};
                int  length=a.length;
                System.out.println("length:"+length)//output:=length:7   */
        
        
             /*types of arrays:
             1.1-D array:linear order
                syntax:
                         int[]array;

                    2. 2-D array:more than one dimension
                       syntax:
                          int[][]array={{1,2,3},{3,4,5},{5,6,7}};
             
                        3.multi dimension:
                        syntax: 
                         int[][][]int array=new int[10],[20],[30].......[]           */
                
                         //declaring a array 
                         /*int arr[];
                         //accessing a array
                         arr =new int[5];
                         arr[0]=1;
                        arr[1]=1;
                       
                       arr[2]=1;
                       
                       arr[3]=1;
                       
                       arr[4]=1;
                       for(int i=0;i<arr.length;i++)
                        System.out.println("elements in an array:" + i +":" +arr[i]);*/

                       
                  // two dimensional array
                     int [][]arr=new int[3][3];
                     System.out.println("rows:"+arr.length);
                       System.out.println("col:"+arr[0].length);
                       int arr[][]={{1,2,3},{2,3,4},{4,5,6}};
                       //printing 2D array
                       for(int i=0;i<3;i++){
                        for(int j=0;j<3;j++){
                            System.out.println(arr[i][j]+"");
                        }
                        System.out.println();
                       }
        
                     
                       
                        








    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
    
    }
    

