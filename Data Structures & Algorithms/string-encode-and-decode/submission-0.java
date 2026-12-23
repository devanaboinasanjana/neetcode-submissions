class Solution {

    public String encode(List<String> strs) {
        String result="";
        for(String s: strs) {
            String temp = s.length() + "#" + s;
            result += temp;
        }

        return result;
    }

    public List<String> decode(String str) {
        int i=0;
        /*
        5#Hello5#World
        */
        List<String> result = new ArrayList<>();

        while (i < str.length()) {
            int hashIndex = Integer.parseInt(str.indexOf("#", i)+"");

            int len = Integer.parseInt(str.substring(i, hashIndex)+"");

            String temp = str.substring(hashIndex+1, hashIndex + len + 1);

            i = hashIndex + len + 1;

            result.add(temp);
        }

        return result;
    }
}
