package Constants;

public enum EndPoint {
    STORE("/store"),
    ACCOUNT("/account");
    private String url;
    EndPoint(String url)
    {
        this.url = url;
    }
}
