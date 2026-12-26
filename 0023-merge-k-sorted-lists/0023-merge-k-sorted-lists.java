
class Solution {

public ListNode mergeTwoList(ListNode l1,ListNode l2){
    ListNode head=new ListNode(-1);
    ListNode curr=head;

    while(l1!=null && l2!=null){
        if(l1.val<=l2.val){
            curr.next=l1;
            l1=l1.next;
        }
        else{
            curr.next=l2;
            l2=l2.next;
        }
        curr=curr.next;
    }
    if(l1!=null){
        curr.next=l1;
    } 
    if(l2!=null){
        curr.next=l2;
    }
    return head.next;
}
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0){
            return null;
        }
        ListNode res=lists[0];
        for(int i=1;i<lists.length;i++){
            res=mergeTwoList(res,lists[i]);
        }
        return res;
    }
}