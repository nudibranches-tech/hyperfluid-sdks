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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PinRequest {
    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("release_id")
    private UUID releaseId;

    @JsonProperty("reviewed_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reviewedHash = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PinRequest() {}

    private PinRequest(Builder builder) {
        this.reason = builder.reason;
        this.releaseId = builder.releaseId;
        this.reviewedHash = builder.reviewedHash;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PinRequest}.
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
        builder.reason = reason;
        builder.releaseId = releaseId;
        builder.reviewedHash = reviewedHash;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Why, in the person's words: asked on a Return, kept in the pin ledger.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code release_id} property.
     *
     * @return the value, never null
     */
    public UUID releaseId() {
        return Utils.required(releaseId, "release_id");
    }

    /**
     * Production only: the <code>content_hash</code> of the release the reviewer read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reviewedHash() {
        return reviewedHash.asOptional();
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
        PinRequest that = (PinRequest) o;
        return Objects.equals(reason, that.reason)
                && Objects.equals(releaseId, that.releaseId)
                && Objects.equals(reviewedHash, that.reviewedHash)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reason, releaseId, reviewedHash, additionalProperties);
    }

    @Override
    public String toString() {
        return "PinRequest{"
                + "reason="
                + reason
                + ", releaseId="
                + releaseId
                + ", reviewedHash="
                + reviewedHash
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PinRequest}. */
    public static final class Builder {
        private JsonField<String> reason = JsonField.missing();
        private UUID releaseId;
        private JsonField<String> reviewedHash = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Why, in the person's words: asked on a Return, kept in the pin ledger.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code release_id} property.
         *
         * @param releaseId the value
         * @return this builder
         */
        public Builder releaseId(UUID releaseId) {
            this.releaseId = releaseId;
            return this;
        }

        /**
         * Production only: the <code>content_hash</code> of the release the reviewer read.
         *
         * @param reviewedHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reviewedHash(String reviewedHash) {
            this.reviewedHash = JsonField.ofNullable(reviewedHash);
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
         * The {@code PinRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PinRequest build() {
            Utils.checkRequired(releaseId, "release_id");
            return new PinRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PinRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PinRequest fromJson(String json) {
        return Utils.parse(json, PinRequest.class);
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
