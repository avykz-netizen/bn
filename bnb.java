import java.io.*;
import java.util.*;
public class bnb {
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
       BufferedReader r = new BufferedReader(new FileReader("f1.in"));
      
       double[][] data = new double[768][9];
      
       for(int k=0; k<768;k++) {
       	StringTokenizer st=new StringTokenizer(r.readLine());
       	String s = st.nextToken();
       	String[] d =  s.split(",");
       	data[k] = Arrays.stream(d)
                   .mapToDouble(Double::parseDouble)
                   .toArray();
       }
     
      /* for(int k=0; k<768;k++) {
       	System.out.println(Arrays.toString(data[k]));
      }   */
      
       double max = 0;
       double min = Double.MAX_VALUE;
       double[] preg = new double[768];
  //threshold of 5    
      
      
       for(int k=0; k<=17;k++) {
       	int cnt = 0;
       	for(int j=0; j<768;j++) {
//        		System.out.println(data[j][0]);
       		if(data[j][0]>k && data[j][8]==1) {
       			cnt++;
       		}
       		}
       }
   	
       for(int k=0; k<768;k++) {
       	if(data[k][0]>5) {
       		preg[k]=1;
       	}
       }
      
          
   //    System.out.println(Arrays.toString(preg));
      
      
       double[] glucose = new double[768];
       for(int k=0; k<768;k++) {
       	if(max<data[k][1]) {
       		max = data[k][1];
       	}
       	if(min>data[k][1]) {
       		min = data[k][1];
       	}
       }
      // System.out.println(max + " "+min);
      
       for(int k=44; k<=199;k++) {
       	int cnt = 0;
       	for(int j=0; j<768;j++) {
       		if(data[j][1]>k && data[j][8]==1) {
       			cnt++;
       		}
       	}
   	//	System.out.println(k +" "+cnt);
   		
   		
}
       for(int k=0; k<768;k++) {
       	if(data[k][1]>170) {
       		glucose[k]=1;
       	}
       }
      
    //   System.out.println(Arrays.toString(glucose));
      
      
      
       double[] bp = new double[768];
       max = 0;
        min = Double.MAX_VALUE;
      
      
       for(int k=0; k<768;k++) {
       	if(max<data[k][2]) {
       		max = data[k][2];
       	}
       	if(min>data[k][2]) {
       		min = data[k][2];
       	}
       }
       //System.out.println(max + " "+min);
      
       for(double k=min; k<=max;k++) {
       	int cnt = 0;
       	for(int j=0; j<768;j++) {
       		if(data[j][2]>k && data[j][8]==1) {
       			cnt++;
       		}
       	}
   		//System.out.println(k +" "+cnt);
   		
   		
}
       for(int k=0; k<768;k++) {
       	if(data[k][2]>77) {
       		bp[k]=1;
       	}
       }
      
  //     System.out.println(Arrays.toString(bp));
      
      
      
      
       double[] st = new double[768];
       max = 0;
        min = Double.MAX_VALUE;
      
      
       for(int k=0; k<768;k++) {
       	if(max<data[k][3]) {
       		max = data[k][3];
       	}
       	if(min>data[k][3]) {
       		min = data[k][3];
       	}
       }
       //System.out.println(max + " "+min);
      
       for(double k=min; k<=max;k++) {
       	int cnt = 0;
       	for(int j=0; j<768;j++) {
       		if(data[j][3]>k && data[j][8]==1) {
       			cnt++;
       		}
       	}
   		//System.out.println(k +" "+cnt);
   		
   		
}
       for(int k=0; k<768;k++) {
       	if(data[k][3]>32) {
       		st[k]=1;
       	}
       }
      
 //      System.out.println(Arrays.toString(st));
      
      
      
       double[] insulin = new double[768];
       max = 0;
        min = Double.MAX_VALUE;
      
      
       for(int k=0; k<768;k++) {
       	if(max<data[k][4]) {
       		max = data[k][4];
       	}
       	if(min>data[k][4]) {
       		min = data[k][4];
       	}
       }
       //System.out.println(max + " "+min);
      
       for(double k=min; k<=max;k++) {
       	int cnt = 0;
       	for(int j=0; j<768;j++) {
       		if(data[j][4]>k && data[j][8]==1) {
       			cnt++;
       		}
       	}
   		//System.out.println(k +" "+cnt);
   		
   		
}
       for(int k=0; k<768;k++) {
       	if(data[k][4]>169) {
       		insulin[k]=1;
       	}
       }
      
  //    System.out.println(Arrays.toString(insulin));
      
      
      
      
      
       double[] bmi = new double[768];
       max = 0;
        min = Double.MAX_VALUE;
      
      
       for(int k=0; k<768;k++) {
       	if(max<data[k][5]) {
       		max = data[k][5];
       	}
       	if(min>data[k][5]) {
       		min = data[k][5];
       	}
       }
       //System.out.println(max + " "+min);
      
       for(double k=min; k<=max;k++) {
       	int cnt = 0;
       	for(int j=0; j<768;j++) {
       		if(data[j][5]>k && data[j][8]==1) {
       			cnt++;
       		}
       	}
   	//	System.out.println(k +" "+cnt);
   		
   		
}
       for(int k=0; k<768;k++) {
       	if(data[k][5]>36) {
       		bmi[k]=1;
       	}
       }
      
   //    System.out.println(Arrays.toString(bmi));
      
      
		
      
       double[] dpf = new double[768];
       max = 0;
        min = Double.MAX_VALUE;
      
      
       for(int k=0; k<768;k++) {
       	if(max<data[k][6]) {
       		max = data[k][6];
       	}
       	if(min>data[k][6]) {
       		min = data[k][6];
       	}
       }
       //System.out.println(max + " "+min);
      
       for(double k=min; k<=max;k+=0.01) {
       	int cnt = 0;
       	for(int j=0; j<768;j++) {
       		if(data[j][6]>k && data[j][8]==1) {
       			cnt++;
       		}
       	}
   	//	System.out.println(k +" "+cnt);
   		
   		
}
       for(int k=0; k<768;k++) {
       	if(data[k][6]>.528) {
       		dpf[k]=1;
       	}
       }
      
   //    System.out.println(Arrays.toString(dpf));
      
      
      
      
      
       double[] age = new double[768];
       max = 0;
        min = Double.MAX_VALUE;
      
      
       for(int k=0; k<768;k++) {
       	if(max<data[k][7]) {
       		max = data[k][7];
       	}
       	if(min>data[k][7]) {
       		min = data[k][7];
       	}
       }
       //System.out.println(max + " "+min);
      
       for(double k=min; k<=max;k+=1) {
       	int cnt = 0;
       	for(int j=0; j<768;j++) {
       		if(data[j][7]>k && data[j][8]==1) {
       			cnt++;
       		}
       	}
   		//System.out.println(k +" "+cnt);
   		
   		
}
       for(int k=0; k<768;k++) {
       	if(data[k][7]>40) {
       		age[k]=1;
       	}
       }
      
   //    System.out.println(Arrays.toString(age));
      
       double[][] prob = new double[8][2];
      
     
       	//yes first
       	double cnt1 = 0;
       	double cnt2 = 0;
       	double cnt3=0;
       	double cnt4=0;
       	for(int j=0; j<768;j++) {
       		if(preg[j]==1) {
       			cnt1++;
       			
       		}
       		if(preg[j]==1 && data[j][8]==1) {
       			cnt2++;
       		}
       		
       		if(preg[j]==0) {
       			cnt3++;
       			
       		}
       		if(preg[j]==0 && data[j][8]==1) {
       			cnt4++;
       		}
       	}
       	prob[0][0]=cnt2/cnt1;
       	prob[0][1]=cnt4/cnt3;
       	
       	
       	
       	
       	
       	
       	
       	
       	
       	
       	
       	
       	//yes first
       	double cnt11 = 0;
       	double cnt21 = 0;
       	double cnt31=0;
       	double cnt41=0;
       	for(int j=0; j<768;j++) {
       		if(glucose[j]==1) {
       			cnt11++;
       			
       		}
       		if(glucose[j]==1 && data[j][8]==1) {
       			cnt21++;
       		}
       		
       		if(glucose[j]==0) {
       			cnt31++;
       			
       		}
       		if(glucose[j]==0 && data[j][8]==1) {
       			cnt41++;
       		}
       	}
       	prob[1][0]=cnt21/cnt11;
       	prob[1][1]=cnt41/cnt31;
       	
       	
       	
       	
       	
       	
       	//yes first
       	double cnt111 = 0;
       	double cnt211 = 0;
       	double cnt311=0;
       	double cnt411=0;
       	for(int j=0; j<768;j++) {
       		if(bp[j]==1) {
       			cnt111++;
       			
       		}
       		if(bp[j]==1 && data[j][8]==1) {
       			cnt211++;
       		}
       		
       		if(bp[j]==0) {
       			cnt311++;
       			
       		}
       		if(bp[j]==0 && data[j][8]==1) {
       			cnt411++;
       		}
       	}
       	prob[2][0]=cnt211/cnt111;
       	prob[2][1]=cnt411/cnt311;
       	
       	
       	
       	
       	
       	
       	//yes first
       	double cnt1111 = 0;
       	double cnt2111 = 0;
       	double cnt3111=0;
       	double cnt4111=0;
       	for(int j=0; j<768;j++) {
       		if(st[j]==1) {
       			cnt1111++;
       			
       		}
       		if(st[j]==1 && data[j][8]==1) {
       			cnt2111++;
       		}
       		
       		if(st[j]==0) {
       			cnt3111++;
       			
       		}
       		if(st[j]==0 && data[j][8]==1) {
       			cnt4111++;
       		}
       	}
       	prob[3][0]=cnt2111/cnt1111;
       	prob[3][1]=cnt4111/cnt3111;
       	
       	//yes first
       	double cnt11111 = 0;
       	double cnt21111 = 0;
       	double cnt31111=0;
       	double cnt41111=0;
       	for(int j=0; j<768;j++) {
       		if(insulin[j]==1) {
       			cnt11111++;
       			
       		}
       		if(insulin[j]==1 && data[j][8]==1) {
       			cnt21111++;
       		}
       		
       		if(insulin[j]==0) {
       			cnt31111++;
       			
       		}
       		if(insulin[j]==0 && data[j][8]==1) {
       			cnt41111++;
       		}
       	}
       	prob[4][0]=cnt21111/cnt11111;
       	prob[4][1]=cnt41111/cnt31111;
       	
       	
       	double cnt111111 = 0;
       	double cnt211111 = 0;
       	double cnt311111=0;
       	double cnt411111=0;
       	for(int j=0; j<768;j++) {
       		if(bmi[j]==1) {
       			cnt111111++;
       			
       		}
       		if(bmi[j]==1 && data[j][8]==1) {
       			cnt211111++;
       		}
       		
       		if(bmi[j]==0) {
       			cnt311111++;
       			
       		}
       		if(bmi[j]==0 && data[j][8]==1) {
       			cnt411111++;
       		}
       	}
       	prob[5][0]=cnt211111/cnt111111;
       	prob[5][1]=cnt411111/cnt311111;
       	
        	
       	double cnt1111111 = 0;
       	double cnt2111111 = 0;
       	double cnt3111111=0;
       	double cnt4111111=0;
       	for(int j=0; j<768;j++) {
       		if(dpf[j]==1) {
       			cnt1111111++;
       			
       		}
       		if(dpf[j]==1 && data[j][8]==1) {
       			cnt2111111++;
       		}
       		
       		if(dpf[j]==0) {
       			cnt3111111++;
       			
       		}
       		if(dpf[j]==0 && data[j][8]==1) {
       			cnt4111111++;
       		}
       	}
       	prob[6][0]=cnt2111111/cnt1111111;
       	prob[6][1]=cnt4111111/cnt3111111;
       	
       	
       	
         	double cnt11111111 = 0;
       	double cnt21111111 = 0;
       	double cnt31111111=0;
       	double cnt41111111=0;
       	for(int j=0; j<768;j++) {
       		if(age[j]==1) {
       			cnt11111111++;
       			
       		}
       		if(age[j]==1 && data[j][8]==1) {
       			cnt21111111++;
       		}
       		
       		if(age[j]==0) {
       			cnt31111111++;
       			
       		}
       		if(age[j]==0 && data[j][8]==1) {
       			cnt41111111++;
       		}
       	}
       	prob[7][0]=cnt21111111/cnt11111111;
       	prob[7][1]=cnt41111111/cnt31111111;



       	double[][] feats = {preg, glucose, bp, st, insulin, bmi, dpf, age};
       	double[] classCount = new double[2];   // [0] = no diabetes, [1] = diabetes
       	for(int j=0; j<768;j++) {
       		classCount[(int)data[j][8]]++;
       	}
       	double[] prior = {classCount[0]/768, classCount[1]/768};
       	double[][] like = new double[8][2];    // like[f][c] = P(feature f = 1 | class c)
       	for(int f=0; f<8;f++) {
       		double[] ones = new double[2];     // rows in each class where feature f is 1
       		for(int j=0; j<768;j++) {
       			if(feats[f][j]==1) {
       				ones[(int)data[j][8]]++;
       			}
       		}
       		for(int c=0; c<2;c++) {
       			like[f][c] = (ones[c]+1)/(classCount[c]+2);   // +1 and +2 = Laplace smoothing
       		}
       	}
       	
     
     
       	
       	
       	
       	
       	for(int k=0; k<8;k++) {
       		//stem.out.println(Arrays.toString(prob[k]));
       	}
       	//System.out.println();
       	double[] n = conv(1.0,85.0,66.0,29.0,102.5,26.6,0.351,31.0);
       	
       //	System.out.println(Arrays.toString(n));
       	
       	//System.out.println(Arrays.toString(proba(n,prob)));
       	
       //	System.out.println(test(proba(n,prob)));
       //	System.out.println("probability of person with these states having diabetes: 1.0,89.0,66.0,23.0,94.0,28.1,0.167,21.0 is "
       	//		+ test(proba(n,prob)));
       	double[] probOutcomes = new double[768];
       	double av = 0;
           BufferedReader rr = new BufferedReader(new FileReader("f2.in"));
           double ac = 0;
           for(int k=0; k<768;k++) {
           	StringTokenizer stt=new StringTokenizer(rr.readLine());
           	String ss = stt.nextToken();
           	String[] d =  ss.split(",");
           	double[] ds = Arrays.stream(d)
                       .mapToDouble(Double::parseDouble)
                       .toArray();
           	//System.out.println();
           //	System.out.println(k);
          // 	System.out.println(test(proba(conv(ds[0],ds[1],ds[2],ds[3],ds[4],ds[5],ds[6],ds[7]),prob)));
           	av+=(test(proba(conv(ds[0],ds[1],ds[2],ds[3],ds[4],ds[5],ds[6],ds[7]),prob)));
           	probOutcomes[k]=nbProb(conv(ds[0],ds[1],ds[2],ds[3],ds[4],ds[5],ds[6],ds[7]),prior,like);   // CHANGED: naive Bayes instead of the average
           	
           }
        //   System.out.println();
           double tres = 0.5;   
           int[] outcome = new int[768];
          
           double truePositive=0;
           double falsePositive=0;
           double trueNegative=0;
           double falseNegative=0;
           double accuracy=0;
          
           for(int k=0; k<768;k++) {
           	if(probOutcomes[k]>tres) {
           		outcome[k] = 1;
           	}
           	else {
           		outcome[k] = 0;
           	}
           	if(outcome[k]==0 && data[k][8]==0) {
           		accuracy++;
           		trueNegative++;
           	}
           	else if (outcome[k] == 0 && data[k][8]==1) {
           		falseNegative++;
           	}
           	else if (outcome[k]==1 && data[k][8]==1) {
           		accuracy++;
           		truePositive++;
           	}
           	else {
           		falsePositive++;
           	}
           	
           }
          
           truePositive/=768;
           falsePositive/=768;
           trueNegative/=768;
           falseNegative/=768;
           accuracy/=768;
          
        /*   System.out.println(truePositive);
           System.out.println(falsePositive);
           System.out.println(trueNegative);
           System.out.println(falseNegative);
          
           System.out.println();
           System.out.println(accuracy);
          // System.out.println(Arrays.toString(probOutcomes));
          
           */
          
          
          
          
          
          
          
          
           System.out.println("Bernoulli naive Bayes accuracy: " + accuracy);
           System.out.println("TP " + truePositive + "  FP " + falsePositive + "  TN " + trueNegative + "  FN " + falseNegative);

           //NEW SECTION
           //HOORAY HOORAY
           //YAYAYAYYAYYYYY
           //OMGGGGMGMGMGGGGGGGGG
           // HAHAHAHHHAHHAHHAHAHAH AYYAYAYAYYYYYYY
          
          
          
           //FINALLY
          
           Random random = new Random();
          
           for(int k=0; k<100;k++) {
           	//System.out.println(random.nextGaussian());
           }
          
          
          
           double[] mean = new double[9];
           double[] sd = new double[9];
          
           for(int k=0; k<768;k++) {
           	for(int j=0; j<9;j++) {
           		mean[j] += data[k][j]/768;
           	}
           }
         //  System.out.println(Arrays.toString(mean));
          
          
          
           for(int k=0; k<9;k++) {
           	double s =0;
           	for(int j=0; j<768;j++) {
           		s+=(mean[k]-data[j][k])*(mean[k]-data[j][k]);
           	}
           	sd[k] = Math.sqrt(s/768);
           }
        //  System.out.println(Arrays.toString(sd));
         
         
         
          double[][] newData = new double[5000][9];
          for(int k=0; k<5000;k++) {
       	   for(int j=0; j<9;j++) {
       		   double tem = random.nextGaussian(mean[j], sd[j]);
       		   newData[k][j]=tem;
       		   if(j==8) {
       			   if(newData[k][j]>0.5) {
       				   newData[k][j]=1;
       			   }
       			   else {
       				   newData[k][j]=0;
       			   }
       		   }
       	   }
          }
          
          for(int k=0; k<5000;k++) {
       	  // System.out.println(Arrays.toString(newData[k]));
          }
         
         
         
 
         
         
           max = 0;
           min = Double.MAX_VALUE;
          double[] preg1 = new double[5000];
     //threshold of 5    
         
          for(int k=0; k<5000;k++) {
          	if(newData[k][0]>5) {
          		preg1[k]=1;
          	}
          }
         
         
         
         
         
         
         
          double[] glucose1 = new double[5000];
         
 
          for(int k=0; k<5000;k++) {
          	if(newData[k][1]>170) {
          		glucose1[k]=1;
          	}
          }
         
         
         
         
          double[] bp1 = new double[5000];
 
          for(int k=0; k<5000;k++) {
          	if(newData[k][2]>77) {
          		bp1[k]=1;
          	}
          }
         
         
         
          double[] st1 = new double[5000];
          for(int k=0; k<5000;k++) {
          	if(newData[k][3]>32) {
          		st1[k]=1;
          	}
          }
         
         
         
         
          double[] insulin1 = new double[5000];
          for(int k=0; k<5000;k++) {
          	if(newData[k][4]>169) {
          		insulin1[k]=1;
          	}
          }
         
         
         
         
          double[] bmi1 = new double[5000];
         
          for(int k=0; k<5000;k++) {
          	if(newData[k][5]>36) {
          		bmi1[k]=1;
          	}
          }
         
         
          double[] dpf1 = new double[5000];
          for(int k=0; k<5000;k++) {
          	if(newData[k][6]>.528) {
          		dpf1[k]=1;
          	}
          }
         
         
         
          double[] age1 = new double[5000];
          for(int k=0; k<5000;k++) {
          	if(newData[k][7]>40) {
          		age1[k]=1;
          	}
          }
         
         
         
          double[][] prob1 = new double[8][2];
         	double cnt1a = 0;
       	double cnt2a = 0;
       	double cnt3a=0;
       	double cnt4a=0;
       	for(int j=0; j<5000;j++) {
       		if(preg1[j]==1) {
       			cnt1a++;
       			
       		}
       		if(preg1[j]==1 && newData[j][8]==1) {
       			cnt2a++;
       		}
       		
       		if(preg1[j]==0) {
       			cnt3a++;
       			
       		}
       		if(preg1[j]==0 && newData[j][8]==1) {
       			cnt4a++;
       		}
       	}
       	prob1[0][0]=cnt2a/cnt1a;
       	prob1[0][1]=cnt4a/cnt3a;
       	
       	
       	
       	double cnt11a = 0;
       	double cnt21a = 0;
       	double cnt31a=0;
       	double cnt41a=0;
       	for(int j=0; j<5000;j++) {
       		if(glucose1[j]==1) {
       			cnt11a++;
       			
       		}
       		if(glucose1[j]==1 && newData[j][8]==1) {
       			cnt21a++;
       		}
       		
       		if(glucose1[j]==0) {
       			cnt31a++;
       			
       		}
       		if(glucose1[j]==0 && newData[j][8]==1) {
       			cnt41a++;
       		}
       	}
       	prob1[1][0]=cnt21a/cnt11a;
       	prob1[1][1]=cnt41a/cnt31a;
       	
       	
       	
       	
       	
         	double cnt111a = 0;
       	double cnt211a = 0;
       	double cnt311a=0;
       	double cnt411a=0;
       	for(int j=0; j<5000;j++) {
       		if(bp1[j]==1) {
       			cnt111a++;
       			
       		}
       		if(bp1[j]==1 && newData[j][8]==1) {
       			cnt211a++;
       		}
       		
       		if(bp1[j]==0) {
       			cnt311a++;
       			
       		}
       		if(bp1[j]==0 && newData[j][8]==1) {
       			cnt411a++;
       		}
       	}
       	prob1[2][0]=cnt211a/cnt111a;
       	prob1[2][1]=cnt411a/cnt311a;
       	
       	
       	
         
         
       	double cnt1111a = 0;
       	double cnt2111a = 0;
       	double cnt3111a=0;
       	double cnt4111a=0;
       	for(int j=0; j<5000;j++) {
       		if(st1[j]==1) {
       			cnt1111a++;
       			
       		}
       		if(st1[j]==1 && newData[j][8]==1) {
       			cnt2111a++;
       		}
       		
       		if(st1[j]==0) {
       			cnt3111a++;
       			
       		}
       		if(st1[j]==0 && newData[j][8]==1) {
       			cnt4111a++;
       		}
       	}
       	prob1[3][0]=cnt2111a/cnt1111a;
       	prob1[3][1]=cnt4111a/cnt3111a;
         
         
         
         
         
        	double cnt11111a = 0;
       	double cnt21111a = 0;
       	double cnt31111a=0;
       	double cnt41111a=0;
       	for(int j=0; j<5000;j++) {
       		if(insulin1[j]==1) {
       			cnt11111a++;
       			
       		}
       		if(insulin1[j]==1 && newData[j][8]==1) {
       			cnt21111a++;
       		}
       		
       		if(insulin1[j]==0) {
       			cnt31111a++;
       			
       		}
       		if(insulin1[j]==0 && newData[j][8]==1) {
       			cnt41111a++;
       		}
       	}
       	prob1[4][0]=cnt21111a/cnt11111a;
       	prob1[4][1]=cnt41111a/cnt31111a;
         
         
         
         	double cnt111111a = 0;
       	double cnt211111a = 0;
       	double cnt311111a=0;
       	double cnt411111a=0;
       	for(int j=0; j<5000;j++) {
       		if(bmi1[j]==1) {
       			cnt111111a++;
       			
       		}
       		if(bmi1[j]==1 && newData[j][8]==1) {
       			cnt211111a++;
       		}
       		
       		if(bmi1[j]==0) {
       			cnt311111a++;
       			
       		}
       		if(bmi1[j]==0 && newData[j][8]==1) {
       			cnt411111a++;
       		}
       	}
       	prob1[5][0]=cnt211111a/cnt111111a;
       	prob1[5][1]=cnt411111a/cnt311111a;
       	
         
         
         
         
         
          
       	
        	
       	double cnt1111111a = 0;
       	double cnt2111111a = 0;
       	double cnt3111111a=0;
       	double cnt4111111a=0;
       	for(int j=0; j<5000;j++) {
       		if(dpf1[j]==1) {
       			cnt1111111a++;
       			
       		}
       		if(dpf1[j]==1 && newData[j][8]==1) {
       			cnt2111111a++;
       		}
       		
       		if(dpf1[j]==0) {
       			cnt3111111a++;
       			
       		}
       		if(dpf1[j]==0 && newData[j][8]==1) {
       			cnt4111111a++;
       		}
       	}
       	prob1[6][0]=cnt2111111a/cnt1111111a;
       	prob1[6][1]=cnt4111111a/cnt3111111a;
       	
       	
       	
         	double cnt11111111a = 0;
       	double cnt21111111a = 0;
       	double cnt31111111a=0;
       	double cnt41111111a=0;
       	for(int j=0; j<5000;j++) {
       		if(age1[j]==1) {
       			cnt11111111a++;
       			
       		}
       		if(age1[j]==1 && newData[j][8]==1) {
       			cnt21111111a++;
       		}
       		
       		if(age1[j]==0) {
       			cnt31111111a++;
       			
       		}
       		if(age1[j]==0 && newData[j][8]==1) {
       			cnt41111111a++;
       		}
       	}
       	prob1[7][0]=cnt21111111a/cnt11111111a;
       	prob1[7][1]=cnt41111111a/cnt31111111a;
       	
     
     
     
       	PrintWriter pw = new PrintWriter("f3.in");
       	
       	
       	
          	for(int k=0; k<5000;k++) {
          		System.out.println(k);
       		for(int j=0; j<9;j++) {
       			pw.print(newData[k][j]);
       			if(j!=8) {
       				pw.print(", ");
       			}
       		}
       		pw.println();
       	}
       	
       	
       	
       	double[] probOutcomes1 = new double[4000];
       	double av1 = 0;
           BufferedReader rr1 = new BufferedReader(new FileReader("f3.in"));
           double ac1 = 0;
       	
          
           for(int k=0; k<4000;k++) {
           	StringTokenizer stt=new StringTokenizer(rr1.readLine());
           	String ss = stt.nextToken();
           	String[] d =  ss.split(",");
           	double[] ds = Arrays.stream(d)
                       .mapToDouble(Double::parseDouble)
                       .toArray();
           	//System.out.println();
           //	System.out.println(k);
          // 	System.out.println(test(proba(conv(ds[0],ds[1],ds[2],ds[3],ds[4],ds[5],ds[6],ds[7]),prob)));
           	//av1+=(test(proba(conv(ds[0],ds[1],ds[2],ds[3],ds[4],ds[5],ds[6],ds[7]),prob1)));
           	//probOutcomes1[k]=(test(proba(conv(ds[0],ds[1],ds[2],ds[3],ds[4],ds[5],ds[6],ds[7]),prob1)));
           	
           }
          
          
          
           double tres1 = 0.34895833333333304;
           int[] outcome1 = new int[4000];
          
           double truePositive1=0;
           double falsePositive1=0;
           double trueNegative1=0;
           double falseNegative1=0;
           double accuracy1=0;
          
           for(int k=0; k<4000;k++) {
           	if(probOutcomes1[k]>tres1) {
           		outcome1[k] = 1;
           	}
           	else {
           		outcome1[k] = 0;
           	}
           	if(outcome1[k]==0 && newData[k][8]==0) {
           		accuracy1++;
           		trueNegative1++;
           	}
           	else if (outcome1[k] == 0 && newData[k][8]==1) {
           		falseNegative1++;
           	}
           	else if (outcome1[k]==1 && newData[k][8]==1) {
           		accuracy1++;
           		truePositive1++;
           	}
           	else {
           		falsePositive1++;
           	}
           	
           }
          
          
          
       	System.out.println(truePositive1);
          
           System.out.println();
           truePositive1/=4000;
           falsePositive1/=4000;
           trueNegative1/=4000;
           falseNegative1/=4000;
           accuracy1/=4000;
          
           System.out.println(truePositive1);
           System.out.println(falsePositive1);
          
           System.out.println(trueNegative1);
           System.out.println(falseNegative1);
          
           System.out.println();
           System.out.println(accuracy1);
          
          
          
          
          
          
          
          
          
      
      
	}

	public static double nbProb(double[] x, double[] prior, double[][] like) {
		double[] logScore = new double[2];
		for(int c=0; c<2;c++) {
			logScore[c] = Math.log(prior[c]);
			for(int f=0; f<8;f++) {
				if(x[f]==1) {
					logScore[c] += Math.log(like[f][c]);
				}
				else {
					logScore[c] += Math.log(1-like[f][c]);
				}
			}
		}
		double top = Math.max(logScore[0], logScore[1]);
		double e0 = Math.exp(logScore[0]-top);
		double e1 = Math.exp(logScore[1]-top);
		return e1/(e0+e1);
	}

	public static double[] proba(double[] in, double[][] ref) {
		double[] ret = new double[8];
		for(int k=0; k<8;k++) {
			if(in[k]==1) {
				ret[k]=ref[k][0];
			}
			else {
				ret[k]=ref[k][1];
			}
		}
		return ret;
	}
	
	
	
	
	public static double[] conv(double a, double b, double c, double d, double e, double f, double g,double h) {
		double[] bern = new double[8];
		if(a>5) {
			bern[0]=1;
		}
		else {
			bern[0]=0;
		}
		if(b>170) {
			bern[1]=1;
		}
		else {
			bern[1]=0;
		}
		if(c>77) {
			bern[2]=1;
		}
		else {
			bern[2]=0;
		}
		
		if(d>32) {
			bern[3]=1;
		}
		else {
			bern[3]=0;
		}
		
		if(e>169) {
			bern[4]=1;
		}
		else {
			bern[4]=0;
		}
		
		if(f>36) {
			bern[5]=1;
		}
		else {
			bern[5]=0;
		}
		
		
		if(g>0.528) {
			bern[6]=1;
		}
		else {
			bern[6]=0;
		}
		
		
		if(h>40) {
			bern[7]=1;
		}
		else {
			bern[7]=0;
		}
		
		return bern;
	}
	
	
	public static double test(double[] num) {
		double ret = 0;
		for(int k=0; k<8;k++) {
			ret+=num[k];
		}
		return (ret)/8;
	}
}
