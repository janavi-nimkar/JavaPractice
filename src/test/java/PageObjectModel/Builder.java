package PageObjectModel;

/*The Builder pattern is a creational pattern used to construct complex objects
step by step. It helps in creating immutable objects.*/

public class Builder {
    private final String username;
    private final String password;

    private Builder(UserBuilder builder) {
        this.username = builder.username;
        this.password = builder.password;
    }

    public static class UserBuilder {
        private String username;
        private String password;

        public UserBuilder setUsername(String username) {
            this.username = username;
            return this;
        }

        public UserBuilder setPassword(String password) {
            this.password = password;
            return this;
        }

        public Builder build() {
            return new Builder(this);
        }
    }
}


