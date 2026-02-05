PreparedStatement ps = con.prepareStatement(
    "INSERT INTO students VALUES (?, ?, ?)"
);

ps.setInt(1, 2);
ps.setString(2, "Amit");
ps.setString(3, "amit@gmail.com");
ps.addBatch();

ps.setInt(1, 3);
ps.setString(2, "Neha");
ps.setString(3, "neha@gmail.com");
ps.addBatch();

ps.executeBatch();