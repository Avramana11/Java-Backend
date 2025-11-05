package org.gfg;

import java.util.Comparator;

public class Keyword implements Comparable<Keyword>{
    private String key;
    private int count;

    public Keyword(String keyword, int count) {
        this.key = keyword;
        this.count = count;
    }

    public String getKeyword() {
        return key;
    }

    public void setKeyword(String keyword) {
        this.key = keyword;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public int compareTo(Keyword k) {
        if(this.getCount() > k.getCount()){
            return 1;
        }else{
            return -1;
        }
    }
}
