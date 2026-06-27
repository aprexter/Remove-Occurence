package RemoveOccurence;

public class RemOcc {
    public static void main(String[] args) {

        String sb="pqrpqrxpprqpqrypqrqp";
        String part="pqr";
        StringBuffer sbuff=new StringBuffer();
        int index=0;
        int temp=0;
        //Ist way
        while((index=sb.indexOf(part,temp))!=-1  ){

            for( int i=temp;i<index;i++){
                sbuff.append(sb.charAt(i));
            }

            temp=index+part.length();
        }
        for( int i=temp;i<sb.length();i++){
            sbuff.append(sb.charAt(i));
        }



        //IInd way
        while(sb.contains(part)){
            index= sb.indexOf(part);
            sb=sb.substring(0,index) + sb.substring(index+ part.length());
        }
        System.out.println(sbuff);
        System.out.println(sb);
    }
}
