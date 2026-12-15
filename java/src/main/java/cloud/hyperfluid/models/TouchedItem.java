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
public final class TouchedItem {
    @JsonProperty("hash_after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> hashAfter = JsonField.missing();

    @JsonProperty("hash_before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> hashBefore = JsonField.missing();

    @JsonProperty("key")
    private String key;

    @JsonProperty("op")
    private DeltaOp op;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TouchedItem() {}

    private TouchedItem(Builder builder) {
        this.hashAfter = builder.hashAfter;
        this.hashBefore = builder.hashBefore;
        this.key = builder.key;
        this.op = builder.op;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TouchedItem}.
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
        builder.hashAfter = hashAfter;
        builder.hashBefore = hashBefore;
        builder.key = key;
        builder.op = op;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code hash_after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> hashAfter() {
        return hashAfter.asOptional();
    }

    /**
     * The {@code hash_before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> hashBefore() {
        return hashBefore.asOptional();
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code op} property.
     *
     * @return the value, never null
     */
    public DeltaOp op() {
        return Utils.required(op, "op");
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
        TouchedItem that = (TouchedItem) o;
        return Objects.equals(hashAfter, that.hashAfter)
                && Objects.equals(hashBefore, that.hashBefore)
                && Objects.equals(key, that.key)
                && Objects.equals(op, that.op)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hashAfter, hashBefore, key, op, additionalProperties);
    }

    @Override
    public String toString() {
        return "TouchedItem{"
                + "hashAfter="
                + hashAfter
                + ", hashBefore="
                + hashBefore
                + ", key="
                + key
                + ", op="
                + op
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TouchedItem}. */
    public static final class Builder {
        private JsonField<String> hashAfter = JsonField.missing();
        private JsonField<String> hashBefore = JsonField.missing();
        private String key;
        private DeltaOp op;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code hash_after} property.
         *
         * @param hashAfter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hashAfter(String hashAfter) {
            this.hashAfter = JsonField.ofNullable(hashAfter);
            return this;
        }

        /**
         * The {@code hash_before} property.
         *
         * @param hashBefore the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hashBefore(String hashBefore) {
            this.hashBefore = JsonField.ofNullable(hashBefore);
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code op} property.
         *
         * @param op the value
         * @return this builder
         */
        public Builder op(DeltaOp op) {
            this.op = op;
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
         * The {@code TouchedItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TouchedItem build() {
            Utils.checkRequired(key, "key");
            Utils.checkRequired(op, "op");
            return new TouchedItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code TouchedItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TouchedItem fromJson(String json) {
        return Utils.parse(json, TouchedItem.class);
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
