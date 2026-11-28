public class ContactValidator {
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@")
                && email.indexOf('@') > 0
                && email.lastIndexOf('.') > email.indexOf('@') + 1
                && email.lastIndexOf('.') < email.length() - 1;
    }

    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        String digits = phone.replaceAll("[^0-9]", "");
        return digits.length() >= 10 && digits.length() <= 13;
    }
}
