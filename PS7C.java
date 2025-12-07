import java.util.ArrayList;

public class PS7C
{
  public static void main (String [] args) {
      //printSieve(sieveE(100));
      //goldBach(10);
      ArrayList<Integer> first = new ArrayList();
      first.add(9);
      first.add(9);
      first.add(9);
      
      ArrayList<Integer> second = new ArrayList();
      second.add(1);
      
      
      System.out.println(add(first, second));
  }
    
  public static void printSieve (ArrayList<Integer> nums) {
      for(int i = 0; i < nums.size(); i ++) {
          System.out.print( nums.get(i) + " ");
      }
  }
  
  public static void goldBach (int n) {
      ArrayList <Integer> gold = sieveE(n);
      int p = 0;
      while( p < gold.size()) {
          int o = gold.get(p);
      for(int i = 0; i < gold.size(); i ++) {
          int j = gold.get(i);
          if(j + o == n) {
              System.out.println(j + ", " + o);
              return;
          }
          
      }
      p ++;
    }
  }
  
  
  public static ArrayList <Integer> add (ArrayList<Integer>a , ArrayList<Integer> b) {
       ArrayList <Integer> reversebigInts = new ArrayList();
      ArrayList <Integer> bigInts = new ArrayList();
    
    int lastA = a.size()-1;
    int lastB = b.size()-1;
      int extra = 0;
      
      while(lastA >= 0 || lastB >= 0 || extra > 0) {
          int c = 0;
          int d = 0;
          
          if(lastA >= 0) {
              c = a.get(lastA);
          }
          
          if(lastB >= 0) {
              d = b.get(lastB);
          }
          
          int s = c + d + extra;
          reversebigInts.add(s%10);
          extra = s/10;

          lastA --;
          lastB--;
      }
          
      int k = reversebigInts.size()-1;
      for(int i = 0; i < reversebigInts.size(); i++) {
          bigInts.add(i, reversebigInts.get(k));
          k--;
      }
      return bigInts;
  }
    
    public static ArrayList<Integer> sieveE (int n) {
        
        ArrayList<Integer>nums = new ArrayList();
        
        for(int i = 0; i <= n; i ++) {
            nums.add(i);
        }
        
        int p = 2;
        while( p <= n) {
        for(int i = nums.size()-1; i > p; i--) {
            if(nums.get(i)%p == 0) {
            nums.remove(i);
        }
        }
        //n = 10
        
        p++;
    }
        nums.remove(1);
        nums.remove(0);
        //starting from 2 wouldnt work cause the index would be 4
        //when p is 2;
        //starting from 0 matches indices to values
        
        
        return nums;
    }
    
    
    
}