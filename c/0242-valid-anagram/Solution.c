bool isAnagram(char* s, char* t) {
    int slen=strlen(s);
    int tlen=strlen(t);
    if(slen!=tlen){
        return false;
    }
    int freq[256]={0};
    for(int i=0;i<slen;i++){
        freq[s[i]]++;
    }
      for(int j=0;j<tlen;j++){
        freq[t[j]]--;
    }
    for(int k=0;k<256;k++){
        if(freq[k]!=0){
            return false;
        }
    }
    return true;
}