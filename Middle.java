class Node {
  int data;
  
  Node next;

  Node(int data) {
      this.data = data;
      this.next = null;
  }
}
class solution{
  public static void main(String[] args) {
    
    
int length=0;
Node temp = head ;
while (temp!=null)

{
  length++;
  temp=temp.next;
}
int p=(lentht/2)+1;
temp=head;  
for(int i=1;i<p;i++)
{
  temp=temp.next;
}
System.out.println(temp.data);