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
public final class SetBucketObjectLockRequest {
    @JsonProperty("default_retention")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DefaultRetentionInput> defaultRetention = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SetBucketObjectLockRequest() {}

    private SetBucketObjectLockRequest(Builder builder) {
        this.defaultRetention = builder.defaultRetention;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SetBucketObjectLockRequest}.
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
        builder.defaultRetention = defaultRetention;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code default_retention} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DefaultRetentionInput> defaultRetention() {
        return defaultRetention.asOptional();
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
        SetBucketObjectLockRequest that = (SetBucketObjectLockRequest) o;
        return Objects.equals(defaultRetention, that.defaultRetention)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(defaultRetention, additionalProperties);
    }

    @Override
    public String toString() {
        return "SetBucketObjectLockRequest{"
                + "defaultRetention="
                + defaultRetention
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SetBucketObjectLockRequest}. */
    public static final class Builder {
        private JsonField<DefaultRetentionInput> defaultRetention = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code default_retention} property.
         *
         * @param defaultRetention the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultRetention(DefaultRetentionInput defaultRetention) {
            this.defaultRetention = JsonField.ofNullable(defaultRetention);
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
         * The {@code SetBucketObjectLockRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SetBucketObjectLockRequest build() {
            return new SetBucketObjectLockRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SetBucketObjectLockRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SetBucketObjectLockRequest fromJson(String json) {
        return Utils.parse(json, SetBucketObjectLockRequest.class);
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
