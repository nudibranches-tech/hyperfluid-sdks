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

/**
 * Request changes on a Change in review instead of giving an approval a rule asks of it, at the
 * subject the reviewer read (as <code>can_approve</code> gives it): the Change goes back to its
 * author as a draft.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RequestChangesRequest {
    @JsonProperty("body")
    private String body;

    @JsonProperty("rule_id")
    private UUID ruleId;

    @JsonProperty("subject_hash")
    private String subjectHash;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RequestChangesRequest() {}

    private RequestChangesRequest(Builder builder) {
        this.body = builder.body;
        this.ruleId = builder.ruleId;
        this.subjectHash = builder.subjectHash;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RequestChangesRequest}.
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
        builder.body = body;
        builder.ruleId = ruleId;
        builder.subjectHash = subjectHash;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What has to change, 1 to 4000 characters once trimmed.
     *
     * @return the value, never null
     */
    public String body() {
        return Utils.required(body, "body");
    }

    /**
     * The rule whose approval the reviewer would give.
     *
     * @return the value, never null
     */
    public UUID ruleId() {
        return Utils.required(ruleId, "rule_id");
    }

    /**
     * The subject the reviewer read: a request about anything else is 409 <code>
     * approval_not_current</code>.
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
        RequestChangesRequest that = (RequestChangesRequest) o;
        return Objects.equals(body, that.body)
                && Objects.equals(ruleId, that.ruleId)
                && Objects.equals(subjectHash, that.subjectHash)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(body, ruleId, subjectHash, additionalProperties);
    }

    @Override
    public String toString() {
        return "RequestChangesRequest{"
                + "body="
                + body
                + ", ruleId="
                + ruleId
                + ", subjectHash="
                + subjectHash
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RequestChangesRequest}. */
    public static final class Builder {
        private String body;
        private UUID ruleId;
        private String subjectHash;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What has to change, 1 to 4000 characters once trimmed.
         *
         * @param body the value
         * @return this builder
         */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /**
         * The rule whose approval the reviewer would give.
         *
         * @param ruleId the value
         * @return this builder
         */
        public Builder ruleId(UUID ruleId) {
            this.ruleId = ruleId;
            return this;
        }

        /**
         * The subject the reviewer read: a request about anything else is 409 <code>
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
         * The {@code RequestChangesRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RequestChangesRequest build() {
            Utils.checkRequired(body, "body");
            Utils.checkRequired(ruleId, "rule_id");
            Utils.checkRequired(subjectHash, "subject_hash");
            return new RequestChangesRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code RequestChangesRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RequestChangesRequest fromJson(String json) {
        return Utils.parse(json, RequestChangesRequest.class);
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
