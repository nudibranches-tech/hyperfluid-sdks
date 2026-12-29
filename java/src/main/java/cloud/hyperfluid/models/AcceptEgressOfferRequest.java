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
public final class AcceptEgressOfferRequest {
    @JsonProperty("comment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> comment = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expiresAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AcceptEgressOfferRequest() {}

    private AcceptEgressOfferRequest(Builder builder) {
        this.comment = builder.comment;
        this.expiresAt = builder.expiresAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AcceptEgressOfferRequest}.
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
        builder.comment = comment;
        builder.expiresAt = expiresAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code comment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> comment() {
        return comment.asOptional();
    }

    /**
     * RFC 3339, in the future.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> expiresAt() {
        return expiresAt.asOptional();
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
        AcceptEgressOfferRequest that = (AcceptEgressOfferRequest) o;
        return Objects.equals(comment, that.comment)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comment, expiresAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "AcceptEgressOfferRequest{"
                + "comment="
                + comment
                + ", expiresAt="
                + expiresAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AcceptEgressOfferRequest}. */
    public static final class Builder {
        private JsonField<String> comment = JsonField.missing();
        private JsonField<String> expiresAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code comment} property.
         *
         * @param comment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder comment(String comment) {
            this.comment = JsonField.ofNullable(comment);
            return this;
        }

        /**
         * RFC 3339, in the future.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(String expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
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
         * The {@code AcceptEgressOfferRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AcceptEgressOfferRequest build() {
            return new AcceptEgressOfferRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AcceptEgressOfferRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AcceptEgressOfferRequest fromJson(String json) {
        return Utils.parse(json, AcceptEgressOfferRequest.class);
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
