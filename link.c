#include<stdio.h>
#include<stdlib.h>
#include<string.h>
typedef struct Account{
    char accNo[11];
    char holderName[51];
    char type[10];
    float balance;
    int lastTransactionYear;
    struct Account *link;
}Account;

Account *head=NULL;
Account *tail=NULL;
void addAccount(){
    Account *newNode=malloc(sizeof(Account));
    if(newNode==NULL){
        printf("Failed to create \n");
        return ;
    }
    printf("enter accont number\n");
    scanf("%10s",newNode->accNo );
    printf("enter holder name\n");
    scanf("%50s", newNode->holderName);
    printf("enter type \n");
    scanf("%9s", newNode->type);
    printf("ebnter balance\n");
    scanf("%f", &newNode->balance);
    printf("enter last transaction year\n");
    scanf("%d", &newNode->lastTransactionYear);
    newNode->link=NULL;
    if(head==NULL){
        head=newNode;
    }
    else tail->link=newNode;
    tail=newNode;
    printf("account added\n");

}
void displayAccount(){
    Account *temp=head;
    if(head==NULL){
    printf("no account available\n");
    return ;
    }
    while(temp!=NULL){
        // if(strcmp(temp->accNo,))
        printf("\nAccount: %s\n", temp->accNo);
        printf("Holder: %s\n", temp->holderName);
        printf("Type: %s\n", temp->type);
        printf("Balance: %.2f\n", temp->balance);
        printf("Last year: %d\n", temp->lastTransactionYear);

        temp = temp->link;
    }
}
void addAccountInPosition(){
    int pos;
    printf("enter psoition\n");
    scanf("%d", &pos);
    Account *current=head;
    int currentPosition=1;
    while(current!=NULL && currentPosition<pos){
        current=current->link;
        currentPosition++;
    }
    if(current==NULL){
        printf("position no found\n");
        return;
    }
    Account *newNode=malloc(sizeof(Account));
    if(newNode==NULL){
        printf("Failed to create \n");
        return ;
    }
    printf("enter accont number\n");
    scanf("%10s",newNode->accNo );
    printf("enter holder name\n");
    scanf("%50s", newNode->holderName);
    printf("enter type \n");
    scanf("%9s", newNode->type);
    printf("ebnter balance\n");
    scanf("%f", &newNode->balance);
    printf("enter last transaction year\n");
    scanf("%d", &newNode->lastTransactionYear);
    newNode->link=current->link;
    current->link=newNode;
    if(current==tail){
        tail=newNode;
    }
    printf("account added successfully after %d postion\n", pos);
}
void deleteAccount()
{
    char accNo[11];
    Account *current=head;
    Account *previous=NULL;
    printf("enter account number to delete\n");
    scanf("%10s", accNo);
        while(current!=NULL && strcmp(current->accNo,accNo)!=0){
        previous=current;
        current=current->link;}

        if(current==NULL){
            printf("account not found\n");
            return ;
        }
        if(previous==NULL){
            head=current->link;
        }
        else {
            previous->link=current->link;
        }
        if(tail==current){
            tail=previous;
        }
        free(current);
        printf("account delted successfully\n");
    
}
void searchAccount(){
    char accNo[11];
    Account *current=head;
    printf("enter account number to search\n");
    scanf("%10s", accNo);
    while(current!=NULL && strcmp(current->accNo,accNo)!=0){
        current=current->link;
    }
    if(current==NULL){
        printf("account not found\n");
        return ;
    }
    printf("\nAccount: %s\n", current->accNo);
    printf("Holder: %s\n", current->holderName);
    printf("Type: %s\n", current->type);
    printf("Balance: %.2f\n", current->balance);
    printf("Last year: %d\n", current->lastTransactionYear);
}

void printAccount(Account *node){
    printf("\nAccount: %s\n", node->accNo);
    printf("Holder: %s\n", node->holderName);
    printf("Type: %s\n", node->type);
    printf("Balance: %.2f\n", node->balance);
    printf("Last year: %d\n", node->lastTransactionYear);
}

void reverseList(){
    Account *previous=NULL;
    Account *current=head;
    Account *next=NULL;
    if(head==NULL){
        printf("no account available\n");
        return ;
    }
    tail=head;                  // old head becomes the new tail
    while(current!=NULL){
        next=current->link;     // save the next node
        current->link=previous; // flip the pointer
        previous=current;       // move previous forward
        current=next;           // move current forward
    }
    head=previous;              // previous is the last node we visited = new head
    printf("list reversed\n");
}

void findMiddle(){
    Account *slow=head;
    Account *fast=head;
    if(head==NULL){
        printf("no account available\n");
        return ;
    }
    while(fast!=NULL && fast->link!=NULL){
        slow=slow->link;            // moves 1 step
        fast=fast->link->link;      // moves 2 steps
    }
    printf("middle account:");
    printAccount(slow);
}

void nthFromEnd(){
    int n;
    int i;
    Account *first=head;
    Account *second=head;
    printf("enter n\n");
    scanf("%d", &n);
    if(n<=0){
        printf("invalid n\n");
        return ;
    }
    for(i=0;i<n;i++){
        if(first==NULL){
            printf("list has less than %d accounts\n", n);
            return ;
        }
        first=first->link;          // move first n steps ahead
    }
    while(first!=NULL){             // move both until first falls off the end
        first=first->link;
        second=second->link;
    }
    printf("%d th account from end:", n);
    printAccount(second);
}

void removeDuplicates(){
    Account *current=head;
    Account *runner;
    Account *duplicate;
    if(head==NULL){
        printf("no account available\n");
        return ;
    }
    while(current!=NULL){
        runner=current;
        while(runner->link!=NULL){
            if(strcmp(runner->link->accNo,current->accNo)==0){
                duplicate=runner->link;
                runner->link=duplicate->link;
                if(tail==duplicate){
                    tail=runner;        // deleted the last node, so move tail back
                }
                free(duplicate);
            }
            else runner=runner->link;
        }
        current=current->link;
    }
    printf("duplicates removed\n");
}

void sortList(){
    Account *i;
    Account *j;
    Account *temp;
    Account swap;
    if(head==NULL){
        printf("no account available\n");
        return ;
    }
    for(i=head;i->link!=NULL;i=i->link){
        for(j=head;j->link!=NULL;j=j->link){
            if(j->balance > j->link->balance){
                temp=j->link;           // remember the next node first
                swap=*j;                // swap whole nodes' data...
                *j=*temp;
                *temp=swap;
                temp->link=j->link;     // ...then put the links back in order
                j->link=temp;           //    j -> temp -> (rest of list)
            }
        }
    }
    printf("list sorted by balance\n");
}

Account *createAccount(){
    Account *newNode=malloc(sizeof(Account));
    if(newNode==NULL){
        printf("Failed to create \n");
        return NULL;
    }
    printf("enter accont number\n");
    scanf("%10s",newNode->accNo );
    printf("enter holder name\n");
    scanf("%50s", newNode->holderName);
    printf("enter type \n");
    scanf("%9s", newNode->type);
    printf("ebnter balance\n");
    scanf("%f", &newNode->balance);
    printf("enter last transaction year\n");
    scanf("%d", &newNode->lastTransactionYear);
    newNode->link=NULL;
    return newNode;
}

void addAtBeginning(){
    Account *newNode=createAccount();
    if(newNode==NULL){
        return ;
    }
    newNode->link=head;         // new node points to the old head
    head=newNode;               // new node becomes the head
    if(tail==NULL){             // list was empty, so it is also the tail
        tail=newNode;
    }
    printf("account added at beginning\n");
}

void addBeforePosition(){
    int pos;
    int currentPosition=1;
    Account *current=head;
    Account *previous=NULL;
    Account *newNode;
    printf("enter position to insert before\n");
    scanf("%d", &pos);
    if(pos<=0){
        printf("invalid position\n");
        return ;
    }
    while(current!=NULL && currentPosition<pos){
        previous=current;       // keep the node just before current
        current=current->link;
        currentPosition++;
    }
    if(current==NULL){
        printf("position not found\n");
        return ;
    }
    newNode=createAccount();
    if(newNode==NULL){
        return ;
    }
    newNode->link=current;      // new node points to the node at pos
    if(previous==NULL){
        head=newNode;           // inserting before the first node
    }
    else {
        previous->link=newNode;
    }
    printf("account added before position %d\n", pos);
}

void deleteAll(){
    Account *current=head;
    Account *next;
    if(head==NULL){
        printf("no account available\n");
        return ;
    }
    while(current!=NULL){
        next=current->link;     // save next before freeing
        free(current);
        current=next;
    }
    head=NULL;                  // reset both, or they point to freed memory
    tail=NULL;
    printf("all accounts deleted\n");
}

void maxBalance(){
    Account *current=head;
    Account *max=head;
    if(head==NULL){
        printf("no account available\n");
        return ;
    }
    while(current!=NULL){
        if(current->balance > max->balance){
            max=current;
        }
        current=current->link;
    }
    printf("highest balance account:");
    printAccount(max);
}

// NEW: helper that finds an account by number, returns NULL if not found
Account *findAccount(char accNo[]){
    Account *current=head;
    while(current!=NULL && strcmp(current->accNo,accNo)!=0){
        current=current->link;
    }
    return current;
}

// NEW: deposit money into an account
void deposit(){
    char accNo[11];
    float amount;
    int year;
    Account *current;
    printf("enter account number\n");
    scanf("%10s", accNo);
    current=findAccount(accNo);
    if(current==NULL){
        printf("account not found\n");
        return ;
    }
    printf("enter deposit amount\n");
    scanf("%f", &amount);
    if(amount<=0){
        printf("invalid amount\n");
        return ;
    }
    printf("enter transaction year\n");
    scanf("%d", &year);
    current->balance=current->balance+amount;
    current->lastTransactionYear=year;      // a transaction happened, so update the year
    printf("deposit successful, new balance: %.2f\n", current->balance);
}

// NEW: withdraw money from an account (cannot go below zero)
void withdraw(){
    char accNo[11];
    float amount;
    int year;
    Account *current;
    printf("enter account number\n");
    scanf("%10s", accNo);
    current=findAccount(accNo);
    if(current==NULL){
        printf("account not found\n");
        return ;
    }
    printf("enter withdraw amount\n");
    scanf("%f", &amount);
    if(amount<=0){
        printf("invalid amount\n");
        return ;
    }
    if(amount>current->balance){            // insufficient balance check
        printf("insufficient balance, current balance: %.2f\n", current->balance);
        return ;
    }
    printf("enter transaction year\n");
    scanf("%d", &year);
    current->balance=current->balance-amount;
    current->lastTransactionYear=year;
    printf("withdraw successful, new balance: %.2f\n", current->balance);
}
int main(){
    int choice;
    do{
        // printf()
        printf("\n1. Add account\n");
        printf("2. Display accounts\n");
  //      printf("3. Search account\n");
//        printf("4. Deposit\n");
        printf("3.link next account\n");
        printf("4.delete account by account number\n");
        printf("5.search account\n");
        printf("6.reverse list\n");
        printf("7.find middle account\n");
        printf("8.nth account from end\n");
        printf("9.remove duplicates\n");
        printf("10.sort by balance\n");
        printf("11.add at beginning\n");
        printf("12.add before position\n");
        printf("13.delete all accounts\n");
        printf("14.highest balance account\n");
        printf("15.deposit\n");                    // NEW
        printf("16.withdraw\n");                   // NEW
        printf("0. Exit\n");

        printf("Enter choice: ");
        scanf("%d", &choice);

        switch (choice){
            case 1:{
                addAccount();
                break;
            }
            case 2:{
                displayAccount();
                break;
            }
            case 3:{
                addAccountInPosition();break;
            }
            case 4:{
                deleteAccount();
                break;
            }
            case 5:{
                searchAccount();
                break;
            }
            case 6:{
                reverseList();
                break;
            }
            case 7:{
                findMiddle();
                break;
            }
            case 8:{
                nthFromEnd();
                break;
            }
            case 9:{
                removeDuplicates();
                break;
            }
            case 10:{
                sortList();
                break;
            }
            case 11:{
                addAtBeginning();
                break;
            }
            case 12:{
                addBeforePosition();
                break;
            }
            case 13:{
                deleteAll();
                break;
            }
            case 14:{
                maxBalance();
                break;
            }
            case 15:{                // NEW
                deposit();
                break;
            }
            case 16:{                // NEW
                withdraw();
                break;
            }
        }
    }while(choice!=0);
    return 0;
}
