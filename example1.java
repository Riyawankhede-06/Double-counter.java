/* AO  FM      JJ      MF      OA
       BN      GK      KG      NB
               CL      HH      LC
                       DI      ID
                               EE 
*/

class example1 {
public static void main (String[] args){

int count1=1;
int count2=15;
for(int i=1;i<=5; i++){

for(int spc=1;spc<i;spc++){
System.out.print("\t");
}
int C1= count1;
int C2=count2;

for (int j1=5,j2=i;j1>=i; j1--, j2++){


System.out.print((char)( C1+64));
System.out.print((char)( C2+64)+"\t");
C1= C1+j1;
C2= C2-j2-1;
}
System.out.println();
count1 ++;
count2=count2-i;
}
}
}

      