// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.models.AiUsagePrincipalType;

import java.util.Objects;
import java.util.Optional;

/**
 * Optional parameters of {@code listOrganizationSapienceAiUsageTimeseries}, immutable: build them
 * with {@link #builder()}.
 */
public final class TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions {
    private final String models;
    private final AiUsagePrincipalType principalType;
    private final String principalId;
    private final Integer limit;

    private TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions(Builder builder) {
        this.models = builder.models;
        this.principalType = builder.principalType;
        this.principalId = builder.principalId;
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
    public static TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions none() {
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
        builder.limit = limit;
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
     * Series kept before the rest is summed into <code>__other__</code>: 1 to 20, default 8.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> limit() {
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
        TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions that =
                (TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions) o;
        return Objects.equals(models, that.models)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(limit, that.limit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(models, principalType, principalId, limit);
    }

    @Override
    public String toString() {
        return "TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions{"
                + "models="
                + models
                + ", principalType="
                + principalType
                + ", principalId="
                + principalId
                + ", limit="
                + limit
                + "}";
    }

    /** Builds {@link TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions}. */
    public static final class Builder {
        private String models;
        private AiUsagePrincipalType principalType;
        private String principalId;
        private Integer limit;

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
         * Series kept before the rest is summed into <code>__other__</code>: 1 to 20, default 8.
         *
         * @param limit the value, null to leave it out
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * The parameters.
         *
         * @return immutable parameters
         */
        public TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions build() {
            return new TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions(this);
        }
    }
}
