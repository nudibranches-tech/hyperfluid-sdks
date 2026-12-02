// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionDeliveryResponse {
    @JsonProperty("base_sha")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> baseSha = JsonField.missing();

    @JsonProperty("branch")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> branch = JsonField.missing();

    @JsonProperty("commit_sha")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitSha = JsonField.missing();

    @JsonProperty("outcome")
    private HelmConversionDeliveryOutcome outcome;

    @JsonProperty("pull_request_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pullRequestUrl = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionDeliveryResponse() {}

    private HelmConversionDeliveryResponse(Builder builder) {
        this.baseSha = builder.baseSha;
        this.branch = builder.branch;
        this.commitSha = builder.commitSha;
        this.outcome = builder.outcome;
        this.pullRequestUrl = builder.pullRequestUrl;
        this.reason = builder.reason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionDeliveryResponse}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.baseSha = baseSha;
        builder.branch = branch;
        builder.commitSha = commitSha;
        builder.outcome = outcome;
        builder.pullRequestUrl = pullRequestUrl;
        builder.reason = reason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code base_sha} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> baseSha() {
        return baseSha.asOptional();
    }

    /**
     * The {@code branch} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> branch() {
        return branch.asOptional();
    }

    /**
     * The {@code commit_sha} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> commitSha() {
        return commitSha.asOptional();
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public HelmConversionDeliveryOutcome outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The {@code pull_request_url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pullRequestUrl() {
        return pullRequestUrl.asOptional();
    }

    /**
     * The closed delivery error code, or the gate's reason for a skip.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        HelmConversionDeliveryResponse that = (HelmConversionDeliveryResponse) o;
        return Objects.equals(baseSha, that.baseSha)
                && Objects.equals(branch, that.branch)
                && Objects.equals(commitSha, that.commitSha)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(pullRequestUrl, that.pullRequestUrl)
                && Objects.equals(reason, that.reason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                baseSha, branch, commitSha, outcome, pullRequestUrl, reason, additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionDeliveryResponse{"
                + "baseSha="
                + baseSha
                + ", branch="
                + branch
                + ", commitSha="
                + commitSha
                + ", outcome="
                + outcome
                + ", pullRequestUrl="
                + pullRequestUrl
                + ", reason="
                + reason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionDeliveryResponse}. */
    public static final class Builder {
        private JsonField<String> baseSha = JsonField.missing();
        private JsonField<String> branch = JsonField.missing();
        private JsonField<String> commitSha = JsonField.missing();
        private HelmConversionDeliveryOutcome outcome;
        private JsonField<String> pullRequestUrl = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code base_sha} property.
         *
         * @param baseSha the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder baseSha(String baseSha) {
            this.baseSha = JsonField.ofNullable(baseSha);
            return this;
        }

        /**
         * The {@code branch} property.
         *
         * @param branch the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = JsonField.ofNullable(branch);
            return this;
        }

        /**
         * The {@code commit_sha} property.
         *
         * @param commitSha the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = JsonField.ofNullable(commitSha);
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(HelmConversionDeliveryOutcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The {@code pull_request_url} property.
         *
         * @param pullRequestUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pullRequestUrl(String pullRequestUrl) {
            this.pullRequestUrl = JsonField.ofNullable(pullRequestUrl);
            return this;
        }

        /**
         * The closed delivery error code, or the gate's reason for a skip.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code HelmConversionDeliveryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionDeliveryResponse build() {
            Utils.checkRequired(outcome, "outcome");
            return new HelmConversionDeliveryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionDeliveryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionDeliveryResponse fromJson(String json) {
        return Utils.parse(json, HelmConversionDeliveryResponse.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
