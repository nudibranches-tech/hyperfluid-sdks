// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Optional parameters of {@code revokeManagedPostgresqlTemporaryPassword}, immutable: build them
 * with {@link #builder()}.
 */
public final class ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions {
    private final UUID passwordId;

    private ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions(
            Builder builder) {
        this.passwordId = builder.passwordId;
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
    public static ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
            none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.passwordId = passwordId;
        return builder;
    }

    /**
     * Only the one asked for with this <code>password_id</code>. Whichever there is when absent.
     *
     * @return the value, empty when unset
     */
    public Optional<UUID> passwordId() {
        return Optional.ofNullable(passwordId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions that =
                (ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions) o;
        return Objects.equals(passwordId, that.passwordId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(passwordId);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions{"
                + "passwordId="
                + passwordId
                + "}";
    }

    /**
     * Builds {@link ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions}.
     */
    public static final class Builder {
        private UUID passwordId;

        private Builder() {}

        /**
         * Only the one asked for with this <code>password_id</code>. Whichever there is when
         * absent.
         *
         * @param passwordId the value, null to leave it out
         * @return this builder
         */
        public Builder passwordId(UUID passwordId) {
            this.passwordId = passwordId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
                build() {
            return new ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions(
                    this);
        }
    }
}
