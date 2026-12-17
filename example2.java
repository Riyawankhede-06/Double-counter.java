/*Ea      Db      Cd      Bg      Ak
  Ic      He      Gh      Fl
  Lf      Ki      Jm
  Nj      Mn
  Oo
*/
class example2 {
public static void main (String[] args){

int count1=5;
int count2=1;
for(int i1=5,i2=1;i1>=1 && i2<=5;i1--,i2++){
int c1=count1;
int c2=count2;

for(int j1=1,j2=i2;j1<=i1 && j2<=5;j1++,j2++){
System.out.print((char)(c1+64));
System.out.print((char)(c2+96)+"\t");
c1--;
c2= c2+j2;
}

System.out.println();
count1=count1 + i1-1;
count2=count2+i2+1;
   }
  }
 }
