// this file is @generated
package cloud.hyperfluid.api;

import java.util.Objects;
import java.util.Optional;

/** Optional parameters of {@code list}, immutable: build them with {@link #builder()}. */
public final class LogInvestigationsListOptions {
    private final String subjectKind;
    private final String subjectId;
    private final Long limit;

    private LogInvestigationsListOptions(Builder builder) {
        this.subjectKind = builder.subjectKind;
        this.subjectId = builder.subjectId;
        this.limit = builder.limit;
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
    public static LogInvestigationsListOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.subjectKind = subjectKind;
        builder.subjectId = subjectId;
        builder.limit = limit;
        return builder;
    }

    /**
     * <code>container_app</code>, <code>managed_postgresql</code> or <code>organization</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> subjectKind() {
        return Optional.ofNullable(subjectKind);
    }

    /**
     * The {@code subject_id} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> subjectId() {
        return Optional.ofNullable(subjectId);
    }

    /**
     * At most 20 (the default).
     *
     * @return the value, empty when unset
     */
    public Optional<Long> limit() {
        return Optional.ofNullable(limit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LogInvestigationsListOptions that = (LogInvestigationsListOptions) o;
        return Objects.equals(subjectKind, that.subjectKind)
                && Objects.equals(subjectId, that.subjectId)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subjectKind, subjectId, limit);
    }

    @Override
    public String toString() {
        return "LogInvestigationsListOptions{"
                + "subjectKind="
                + subjectKind
                + ", subjectId="
                + subjectId
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link LogInvestigationsListOptions}. */
    public static final class Builder {
        private String subjectKind;
        private String subjectId;
        private Long limit;

        private Builder() {}

        /**
         * <code>container_app</code>, <code>managed_postgresql</code> or <code>organization</code>.
         *
         * @param subjectKind the value, null to leave it out
         * @return this builder
         */
        public Builder subjectKind(String subjectKind) {
            this.subjectKind = subjectKind;
            return this;
        }

        /**
         * The {@code subject_id} parameter.
         *
         * @param subjectId the value, null to leave it out
         * @return this builder
         */
        public Builder subjectId(String subjectId) {
            this.subjectId = subjectId;
            return this;
        }

        /**
         * At most 20 (the default).
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public LogInvestigationsListOptions build() {
            return new LogInvestigationsListOptions(this);
        }
    }
}
