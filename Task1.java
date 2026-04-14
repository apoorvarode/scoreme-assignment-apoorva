public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
    // FIX: initialize result list to avoid NullPointerException
    List<LoanAccount> result = new ArrayList<>();

    // FIX: handle null input list
    if (accounts == null) {
        return result;
    }

    for (LoanAccount account : accounts) {
        // FIX: check dueDate is not null before calling before()
        if (account.getDueDate() != null &&
                account.getDueDate().before(new Date())) {

            if (account.getOutstandingBalance() > 0) {
                result.add(account);
            }
        }
    }
    return result;
}