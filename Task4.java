public List<ReportEntry> fetchMonthlyReport(String accountId,
                                            int month, int year)
        throws SQLException {

    List<ReportEntry> entries = new ArrayList<>();

    // FIX: use try-with-resources to auto-close in correct order
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(
                 "SELECT * FROM report_entries " +
                         "WHERE account_id = ? AND MONTH(entry_date) = ? " +
                         "AND YEAR(entry_date) = ?")) {

        ps.setString(1, accountId);
        ps.setInt(2, month);
        ps.setInt(3, year);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                entries.add(mapRow(rs));
            }
        }
    }

    return entries;
}