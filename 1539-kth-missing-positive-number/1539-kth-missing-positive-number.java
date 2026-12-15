class Solution {
    public int findKthPositive(int[] arr, int k) {
    
        int count = 1;
int j = 0;
int[] a = new int[k];

for(int i = 0; i < arr.length && j < k; ) {
    if(arr[i] == count) {
        i++;
    }
    else {
        a[j] = count;
        j++;
    }
    count++;
}

while(j < k) {
    a[j] = count;
    j++;
    count++;
}

return a[k-1];
    }
}