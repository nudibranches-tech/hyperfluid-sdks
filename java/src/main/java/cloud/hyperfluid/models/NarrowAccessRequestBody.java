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
public final class NarrowAccessRequestBody {
    @JsonProperty("comment")
    private String comment;

    @JsonProperty("impact_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> impactHash = JsonField.missing();

    @JsonProperty("payload")
    private PermissionRequest payload;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NarrowAccessRequestBody() {}

    private NarrowAccessRequestBody(Builder builder) {
        this.comment = builder.comment;
        this.impactHash = builder.impactHash;
        this.payload = builder.payload;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NarrowAccessRequestBody}.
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
        builder.impactHash = impactHash;
        builder.payload = payload;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Why it is approved for less, 1 to 2000 characters. Kept with the approval and shown to the
     * requester.
     *
     * @return the value, never null
     */
    public String comment() {
        return Utils.required(comment, "comment");
    }

    /**
     * The <code>impact_hash</code> of the impact you read for this request (<code>GET .../impact
     * </code>). The decision is refused with <code>IMPACT_CHANGED</code> when the request, or what
     * approving it would do, is no longer what it was. The impact of the request as it stands, not
     * of the narrower value.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> impactHash() {
        return impactHash.asOptional();
    }

    /**
     * The {@code payload} property.
     *
     * @return the value, never null
     */
    public PermissionRequest payload() {
        return Utils.required(payload, "payload");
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
        NarrowAccessRequestBody that = (NarrowAccessRequestBody) o;
        return Objects.equals(comment, that.comment)
                && Objects.equals(impactHash, that.impactHash)
                && Objects.equals(payload, that.payload)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comment, impactHash, payload, additionalProperties);
    }

    @Override
    public String toString() {
        return "NarrowAccessRequestBody{"
                + "comment="
                + comment
                + ", impactHash="
                + impactHash
                + ", payload="
                + payload
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NarrowAccessRequestBody}. */
    public static final class Builder {
        private String comment;
        private JsonField<String> impactHash = JsonField.missing();
        private PermissionRequest payload;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Why it is approved for less, 1 to 2000 characters. Kept with the approval and shown to
         * the requester.
         *
         * @param comment the value
         * @return this builder
         */
        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        /**
         * The <code>impact_hash</code> of the impact you read for this request (<code>
         * GET .../impact</code>). The decision is refused with <code>IMPACT_CHANGED</code> when the
         * request, or what approving it would do, is no longer what it was. The impact of the
         * request as it stands, not of the narrower value.
         *
         * @param impactHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder impactHash(String impactHash) {
            this.impactHash = JsonField.ofNullable(impactHash);
            return this;
        }

        /**
         * The {@code payload} property.
         *
         * @param payload the value
         * @return this builder
         */
        public Builder payload(PermissionRequest payload) {
            this.payload = payload;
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
         * The {@code NarrowAccessRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NarrowAccessRequestBody build() {
            Utils.checkRequired(comment, "comment");
            Utils.checkRequired(payload, "payload");
            return new NarrowAccessRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code NarrowAccessRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NarrowAccessRequestBody fromJson(String json) {
        return Utils.parse(json, NarrowAccessRequestBody.class);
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
