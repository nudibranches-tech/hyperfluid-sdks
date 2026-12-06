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
public final class DecideAccessRequestBody {
    @JsonProperty("comment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> comment = JsonField.missing();

    @JsonProperty("impact_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> impactHash = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecideAccessRequestBody() {}

    private DecideAccessRequestBody(Builder builder) {
        this.comment = builder.comment;
        this.impactHash = builder.impactHash;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecideAccessRequestBody}.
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
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * An optional note kept with the approval, at most 2000 characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> comment() {
        return comment.asOptional();
    }

    /**
     * The <code>impact_hash</code> of the impact you read for this request (<code>GET .../impact
     * </code>). The decision is refused with <code>IMPACT_CHANGED</code> when the request, or what
     * approving it would do, is no longer what it was. Required for a request for access; a request
     * of another kind has no impact and ignores it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> impactHash() {
        return impactHash.asOptional();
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
        DecideAccessRequestBody that = (DecideAccessRequestBody) o;
        return Objects.equals(comment, that.comment)
                && Objects.equals(impactHash, that.impactHash)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comment, impactHash, additionalProperties);
    }

    @Override
    public String toString() {
        return "DecideAccessRequestBody{"
                + "comment="
                + comment
                + ", impactHash="
                + impactHash
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DecideAccessRequestBody}. */
    public static final class Builder {
        private JsonField<String> comment = JsonField.missing();
        private JsonField<String> impactHash = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * An optional note kept with the approval, at most 2000 characters.
         *
         * @param comment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder comment(String comment) {
            this.comment = JsonField.ofNullable(comment);
            return this;
        }

        /**
         * The <code>impact_hash</code> of the impact you read for this request (<code>
         * GET .../impact</code>). The decision is refused with <code>IMPACT_CHANGED</code> when the
         * request, or what approving it would do, is no longer what it was. Required for a request
         * for access; a request of another kind has no impact and ignores it.
         *
         * @param impactHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder impactHash(String impactHash) {
            this.impactHash = JsonField.ofNullable(impactHash);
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
         * The {@code DecideAccessRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecideAccessRequestBody build() {
            return new DecideAccessRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecideAccessRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DecideAccessRequestBody fromJson(String json) {
        return Utils.parse(json, DecideAccessRequestBody.class);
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
