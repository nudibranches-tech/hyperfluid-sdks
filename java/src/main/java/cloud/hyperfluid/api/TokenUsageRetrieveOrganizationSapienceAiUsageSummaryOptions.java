// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.AiUsagePrincipalType;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code retrieveOrganizationSapienceAiUsageSummary}, immutable: build them
 * with {@link #builder()}.
 */
public final class TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions {
    private final String models;
    private final AiUsagePrincipalType principalType;
    private final String principalId;
    private final Boolean compare;

    private TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions(Builder builder) {
        this.models = builder.models;
        this.principalType = builder.principalType;
        this.principalId = builder.principalId;
        this.compare = builder.compare;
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
    public static TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions none() {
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
        builder.compare = compare;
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

    /**
     * Also answer for the window of the same length ending at <code>from</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> compare() {
        return Optional.ofNullable(compare);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions that =
                (TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions) o;
        return Objects.equals(models, that.models)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(compare, that.compare);
    }

    @Override
    public int hashCode() {
        return Objects.hash(models, principalType, principalId, compare);
    }

    @Override
    public String toString() {
        return "TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions{"
                + "models="
                + models
                + ", principalType="
                + principalType
                + ", principalId="
                + principalId
                + ", compare="
                + compare
                + "}";
    }

    /** Builds {@link TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions}. */
    public static final class Builder {
        private String models;
        private AiUsagePrincipalType principalType;
        private String principalId;
        private Boolean compare;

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
         * Also answer for the window of the same length ending at <code>from</code>.
         *
         * @param compare the value, null to leave it out
         * @return this builder
         */
        public Builder compare(Boolean compare) {
            this.compare = compare;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions build() {
            return new TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions(this);
        }
    }
}
