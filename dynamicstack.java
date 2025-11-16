public class dynamicstack extends stacksandqueue{
    public dynamicstack(){
        super();
    }
    public dynamicstack(int size){
        super(size);
    }
    @Override
    public boolean push(int item){
        if(this.isfull()){  /* if full then , copy array into new of twice the size */
            int[] temp=new int[data.length*2];

            for(int i=0;i<temp.length;i++){
                temp[i]=data[i];
            }
            data=temp;
        }
        return super.push(item);
    }
    public static void main(String[] args) {
       
    }
}
