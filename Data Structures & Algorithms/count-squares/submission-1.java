class CountSquares {

    HashMap<String, Integer> map;

    public CountSquares() {
        map = new HashMap<>();
    }
    
    public void add(int[] point) {
        String x = Integer.toString(point[0]);
        String y = Integer.toString(point[1]);
        String key = x + "," + y;
        if(map.containsKey(key)){
            map.put(key, map.get(key) + 1);
            return;
        }
        map.put(key, 1);
    }
    
    public int count(int[] point) {
        String x = Integer.toString(point[0]);
        String y = Integer.toString(point[1]);
        String p = x + "," + y;
        int count = 0;
        Set<String> keys = map.keySet();
        for(String key : keys){
            String[] value = key.split(",");
            int value0 = Integer.parseInt(value[0]);
            int value1 = Integer.parseInt(value[1]);
            if(value1 == point[1]){
                int distance = Math.abs(value0 - point[0]);
                if(distance == 0){
                    continue;
                }
                int temp1[] = {value0, value1 + distance};
                String x1 = Integer.toString(temp1[0]);
                String y1 = Integer.toString(temp1[1]);
                String s1 = x1 + "," + y1;
                int temp2[] = {point[0], point[1] + distance};
                String x2 = Integer.toString(temp2[0]);
                String y2 = Integer.toString(temp2[1]);
                String s2 = x2 + "," + y2;
                if(map.containsKey(s1)){
                    if(map.containsKey(s2)){
                        int num1 = map.get(key);
                        int num2 = map.get(s1);
                        int num3 = map.get(s2);
                        count = count + (num1 * num2 * num3);
                    }
                }
                int temp3[] = {value0, value1 - distance};
                String x3 = Integer.toString(temp3[0]);
                String y3 = Integer.toString(temp3[1]);
                String s3 = x3 + "," + y3;
                int temp4[] = {point[0], point[1] - distance};
                String x4 = Integer.toString(temp4[0]);
                String y4 = Integer.toString(temp4[1]);
                String s4 = x4 + "," + y4;
                if(map.containsKey(s3)){
                    if(map.containsKey(s4)){
                        int num1 = map.get(key);
                        int num2 = map.get(s3);
                        int num3 = map.get(s4);
                        count = count + (num1 * num2 * num3);
                    }
                }
            }
        }
        return count;
    }
}