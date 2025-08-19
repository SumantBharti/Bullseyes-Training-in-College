int p=3;
Node temp=head;
for(int  i=1; i<p-1; i++)
{
    temp=temp.next;
}
Node newNode = new Node(data);
newNode.next=temp.next;
temp.next=newNode;
 
temp=head;
while(temp!=null)
{
    System.out.print(temp.data+"->");
    temp=temp.next;
}
