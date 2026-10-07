// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code retrieveToken}, immutable: build them with {@link #builder()}. */
public final class RegistryRetrieveTokenOptions {
    private final String service;
    private final String scope;
    private final Boolean offlineToken;

    private RegistryRetrieveTokenOptions(Builder builder) {
        this.service = builder.service;
        this.scope = builder.scope;
        this.offlineToken = builder.offlineToken;
    }

    /**
     * A builder of parameters.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * No parameters.
     *
     * @return empty parameters
     */
    public static RegistryRetrieveTokenOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.service = service;
        builder.scope = scope;
        builder.offlineToken = offlineToken;
        return builder;
    }

    /**
     * The registry's advertised service name (echoed into the JWT <code>aud</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> service() {
        return Optional.ofNullable(service);
    }

    /**
     * Requested scope. Docker repeats <code>scope</code> once per requested repository; the handler
     * collects **all** occurrences (this doc shows one).
     *
     * @return the value, empty when unset
     */
    public Optional<String> scope() {
        return Optional.ofNullable(scope);
    }

    /**
     * Docker requests a refreshable token. v1 mints short-lived tokens only.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> offlineToken() {
        return Optional.ofNullable(offlineToken);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RegistryRetrieveTokenOptions that = (RegistryRetrieveTokenOptions) o;
        return Objects.equals(service, that.service)
                && Objects.equals(scope, that.scope)
                && Objects.equals(offlineToken, that.offlineToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(service, scope, offlineToken);
    }

    @Override
    public String toString() {
        return "RegistryRetrieveTokenOptions{"
                + "service="
                + service
                + ", scope="
                + scope
                + ", offlineToken="
                + offlineToken
                + "}";
    }

    /** Builds {@link RegistryRetrieveTokenOptions}. */
    public static final class Builder {
        private String service;
        private String scope;
        private Boolean offlineToken;

        private Builder() {}

        /**
         * The registry's advertised service name (echoed into the JWT <code>aud</code>).
         *
         * @param service the value, null to leave it out
         * @return this builder
         */
        public Builder service(String service) {
            this.service = service;
            return this;
        }

        /**
         * Requested scope. Docker repeats <code>scope</code> once per requested repository; the
         * handler collects **all** occurrences (this doc shows one).
         *
         * @param scope the value, null to leave it out
         * @return this builder
         */
        public Builder scope(String scope) {
            this.scope = scope;
            return this;
        }

        /**
         * Docker requests a refreshable token. v1 mints short-lived tokens only.
         *
         * @param offlineToken the value, null to leave it out
         * @return this builder
         */
        public Builder offlineToken(Boolean offlineToken) {
            this.offlineToken = offlineToken;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public RegistryRetrieveTokenOptions build() {
            return new RegistryRetrieveTokenOptions(this);
        }
    }
}
