// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.AiUsagePrincipalType;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveOrganizationSapienceAiUsageBreakdown}, immutable: build
 * them with {@link #builder()}.
 */
public final class TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions {
    private final String models;
    private final AiUsagePrincipalType principalType;
    private final String principalId;

    private TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions(Builder builder) {
        this.models = builder.models;
        this.principalType = builder.principalType;
        this.principalId = builder.principalId;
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
    public static TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions none() {
        return builder().build();
    }

    /**
     * A builder starting from these parameters.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.models = models;
        builder.principalType = principalType;
        builder.principalId = principalId;
        return builder;
    }

    /**
     * Comma-separated model names, matched exactly.
     *
     * @return the value, empty when unset
     */
    public Optional<String> models() {
        return Optional.ofNullable(models);
    }

    /**
     * With <code>principal_id</code>: restrict to one principal.
     *
     * @return the value, empty when unset
     */
    public Optional<AiUsagePrincipalType> principalType() {
        return Optional.ofNullable(principalType);
    }

    /**
     * The {@code principal_id} parameter.
     *
     * @return the value, empty when unset
     */
    public Optional<String> principalId() {
        return Optional.ofNullable(principalId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions that =
                (TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions) o;
        return Objects.equals(models, that.models)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(principalId, that.principalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(models, principalType, principalId);
    }

    @Override
    public String toString() {
        return "TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions{"
                + "models="
                + models
                + ", principalType="
                + principalType
                + ", principalId="
                + principalId
                + "}";
    }

    /** Builds {@link TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions}. */
    public static final class Builder {
        private String models;
        private AiUsagePrincipalType principalType;
        private String principalId;

        private Builder() {}

        /**
         * Comma-separated model names, matched exactly.
         *
         * @param models the value, null to leave it out
         * @return this builder
         */
        public Builder models(String models) {
            this.models = models;
            return this;
        }

        /**
         * With <code>principal_id</code>: restrict to one principal.
         *
         * @param principalType the value, null to leave it out
         * @return this builder
         */
        public Builder principalType(AiUsagePrincipalType principalType) {
            this.principalType = principalType;
            return this;
        }

        /**
         * The {@code principal_id} parameter.
         *
         * @param principalId the value, null to leave it out
         * @return this builder
         */
        public Builder principalId(String principalId) {
            this.principalId = principalId;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions build() {
            return new TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions(this);
        }
    }
}
