class Solution {
    public int romanToInt(String s) {
        int n = s.length();
        int i = n-1;
        int ret = 0;
        while(i >= 0){
            if(i >= 0 && s.charAt(i) == 'I'){
                if(i - 1 >= 0 && s.charAt(i - 1) == 'I'){
                    if(i - 2 >= 0 && s.charAt(i - 2) == 'I'){
                        ret = ret + 3;
                        i = i - 3;
                        continue;
                    }
                    ret = ret + 2;
                    i = i - 2;
                    continue;
                }
                ret = ret + 1;
                i--;
            }
            else if(i >= 0 && s.charAt(i) == 'V'){
                if(i - 1 >= 0 && s.charAt(i - 1) == 'I'){
                    ret = ret + 4;
                    i = i - 2;
                    continue;
                }
                ret = ret + 5;
                i--;
            }
            else if(i >= 0 && s.charAt(i) == 'X'){
                if(i - 1 >= 0 && s.charAt(i - 1) == 'I'){
                    ret = ret + 9;
                    i = i - 2;
                    continue;
                }
                ret = ret + 10;
                i--;
            }
            else if(i >= 0 && s.charAt(i) == 'L'){
                if(i - 1 >= 0 && s.charAt(i - 1) == 'X'){
                    ret = ret + 40;
                    i = i - 2;
                    continue;
                }
                ret = ret + 50;
                i--;
            }
            else if(i >= 0 && s.charAt(i) == 'C'){
                if(i - 1 >= 0 && s.charAt(i - 1) == 'X'){
                    ret = ret + 90;
                    i = i - 2;
                    continue;
                }
                ret = ret + 100;
                i--;
            }
            else if(i >= 0 && s.charAt(i) == 'D'){
                if(i - 1 >= 0 && s.charAt(i - 1) == 'C'){
                    ret = ret + 400;
                    i = i - 2;
                    continue;
                }
                ret = ret + 500;
                i--;
            }
            else if(i >= 0 && s.charAt(i) == 'M'){
                if(i - 1 >= 0 && s.charAt(i - 1) == 'C'){
                    ret = ret + 900;
                    i = i - 2;
                    continue;
                }
                ret = ret + 1000;
                i--;
            }
        }
        return ret;
    }
}