class TimeMap {
     class pair{
        int timestamp;
        String value;

        pair(int timestamp, String value){
            this.timestamp=timestamp;
            this.value=value;
        }

     }
     HashMap<String,List<pair>> map;
        

    public TimeMap() {
         map=new HashMap<>();
    
       
        
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            map.put(key, new ArrayList<>());
        }
        map.get(key).add(new pair(timestamp,value));
        
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }
        List<pair> res=map.get(key);
        int left=0;
        int right=res.size()-1;
        String r= new String();
        while(left<=right){
            int mid=left+(right-left)/2;
            if(res.get(mid).timestamp<=timestamp){
                r=res.get(mid).value;
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
   
    
        return r;
    }
}
