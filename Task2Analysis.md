1.Cause
Happens when a collection is modified while iterating using iterator.

2.Problem
for (Transaction t: list) {
    list.remove(t); 
}

3. Fix
Use Iterator to safely remove elements:

Iterator<Transaction> it = list.iterator();
while (it.hasNext()) {
Transaction t = it.next();
if (condition) {
it.remove();
}
}