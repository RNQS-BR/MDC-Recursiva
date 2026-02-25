
package controller;
public class Metodos {
    public Metodos(){
        super();
    }
public int MDC(int x, int y){
    if(y == 0){
        return x;
    }
     return MDC(y, x % y);
    }
   }
  

  
