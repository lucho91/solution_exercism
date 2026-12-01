class Badge {
    public String print(Integer id, String name, String department) {
        String result = name;

        if (id != null) {
            result = "[" + id + "] - " + result;
        }

        if (department != null) {
            result += " - " + department.toUpperCase();
        } else {
            result += " - OWNER";
        }

        return result;
    }
}
