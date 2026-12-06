// this file is @generated
package cloud.hyperfluid.api;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code deleteAll}, immutable: build them with {@link #builder()}. */
public final class LogInvestigationsDeleteAllOptions {
    private final String ownerId;
    private final OffsetDateTime before;

    private LogInvestigationsDeleteAllOptions(Builder builder) {
        this.ownerId = builder.ownerId;
        this.before = builder.before;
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
    public static LogInvestigationsDeleteAllOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.ownerId = ownerId;
        builder.before = before;
        return builder;
    }

    /**
     * Only the runs of this member (their OIDC subject).
     *
     * @return the value, empty when unset
     */
    public Optional<String> ownerId() {
        return Optional.ofNullable(ownerId);
    }

    /**
     * Only the runs created before this instant.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> before() {
        return Optional.ofNullable(before);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LogInvestigationsDeleteAllOptions that = (LogInvestigationsDeleteAllOptions) o;
        return Objects.equals(ownerId, that.ownerId) && Objects.equals(before, that.before);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ownerId, before);
    }

    @Override
    public String toString() {
        return "LogInvestigationsDeleteAllOptions{"
                + "ownerId="
                + ownerId
                + ", before="
                + before
                + "}";
    }

    /** Builds {@link LogInvestigationsDeleteAllOptions}. */
    public static final class Builder {
        private String ownerId;
        private OffsetDateTime before;

        private Builder() {}

        /**
         * Only the runs of this member (their OIDC subject).
         *
         * @param ownerId the value, null to leave it out
         * @return this builder
         */
        public Builder ownerId(String ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        /**
         * Only the runs created before this instant.
         *
         * @param before the value, null to leave it out
         * @return this builder
         */
        public Builder before(OffsetDateTime before) {
            this.before = before;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public LogInvestigationsDeleteAllOptions build() {
            return new LogInvestigationsDeleteAllOptions(this);
        }
    }
}
