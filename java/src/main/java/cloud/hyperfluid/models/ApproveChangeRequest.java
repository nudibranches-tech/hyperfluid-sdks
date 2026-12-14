// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ApproveChangeRequest {
    @JsonProperty("rule_id")
    private UUID ruleId;

    @JsonProperty("rule_version")
    private Integer ruleVersion;

    @JsonProperty("subject_hash")
    private String subjectHash;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApproveChangeRequest() {}

    private ApproveChangeRequest(Builder builder) {
        this.ruleId = builder.ruleId;
        this.ruleVersion = builder.ruleVersion;
        this.subjectHash = builder.subjectHash;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApproveChangeRequest}.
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
        builder.ruleId = ruleId;
        builder.ruleVersion = ruleVersion;
        builder.subjectHash = subjectHash;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The rule whose approval is given, at the version <code>can_approve</code> gives.
     *
     * @return the value, never null
     */
    public UUID ruleId() {
        return Utils.required(ruleId, "rule_id");
    }

    /**
     * The {@code rule_version} property.
     *
     * @return the value, never null
     */
    public Integer ruleVersion() {
        return Utils.required(ruleVersion, "rule_version");
    }

    /**
     * The subject the caller saw: an approval of anything else is 409 <code>approval_not_current
     * </code>.
     *
     * @return the value, never null
     */
    public String subjectHash() {
        return Utils.required(subjectHash, "subject_hash");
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
        ApproveChangeRequest that = (ApproveChangeRequest) o;
        return Objects.equals(ruleId, that.ruleId)
                && Objects.equals(ruleVersion, that.ruleVersion)
                && Objects.equals(subjectHash, that.subjectHash)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ruleId, ruleVersion, subjectHash, additionalProperties);
    }

    @Override
    public String toString() {
        return "ApproveChangeRequest{"
                + "ruleId="
                + ruleId
                + ", ruleVersion="
                + ruleVersion
                + ", subjectHash="
                + subjectHash
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApproveChangeRequest}. */
    public static final class Builder {
        private UUID ruleId;
        private Integer ruleVersion;
        private String subjectHash;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The rule whose approval is given, at the version <code>can_approve</code> gives.
         *
         * @param ruleId the value
         * @return this builder
         */
        public Builder ruleId(UUID ruleId) {
            this.ruleId = ruleId;
            return this;
        }

        /**
         * The {@code rule_version} property.
         *
         * @param ruleVersion the value
         * @return this builder
         */
        public Builder ruleVersion(Integer ruleVersion) {
            this.ruleVersion = ruleVersion;
            return this;
        }

        /**
         * The subject the caller saw: an approval of anything else is 409 <code>
         * approval_not_current</code>.
         *
         * @param subjectHash the value
         * @return this builder
         */
        public Builder subjectHash(String subjectHash) {
            this.subjectHash = subjectHash;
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
         * The {@code ApproveChangeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApproveChangeRequest build() {
            Utils.checkRequired(ruleId, "rule_id");
            Utils.checkRequired(ruleVersion, "rule_version");
            Utils.checkRequired(subjectHash, "subject_hash");
            return new ApproveChangeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApproveChangeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApproveChangeRequest fromJson(String json) {
        return Utils.parse(json, ApproveChangeRequest.class);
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
