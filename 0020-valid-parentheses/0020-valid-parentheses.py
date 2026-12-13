class Solution:
    def isValid(self, str: str) -> bool:
        st=[]
        for i in range(len(str)):
            ch=str[i]
            if ch=='(' or ch=='[' or ch=='{':
                st.append(ch)
            else:
                if not st:
                    return False
                if ch==')' and st[-1]=='(':
                    st.pop()
                elif ch==']' and st[-1]=='[':
                    st.pop()
                elif ch=='}' and st[-1]=='{':
                    st.pop()
                else:
                    return False
        return not st