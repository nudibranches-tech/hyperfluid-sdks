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

/**
 * What was masked before the text left the platform, per secret kind (<code>SecretKind::as_str
 * </code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MaskedCount {
    @JsonProperty("by_kind")
    private Map<String, Integer> byKind;

    @JsonProperty("total")
    private Integer total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MaskedCount() {}

    private MaskedCount(Builder builder) {
        this.byKind = Utils.copyMap(builder.byKind);
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MaskedCount}.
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
        builder.byKind = Utils.mutableMap(byKind);
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code by_kind} property.
     *
     * @return the value, never null
     */
    public Map<String, Integer> byKind() {
        return Utils.required(byKind, "by_kind");
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Integer total() {
        return Utils.required(total, "total");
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
        MaskedCount that = (MaskedCount) o;
        return Objects.equals(byKind, that.byKind)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(byKind, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "MaskedCount{"
                + "byKind="
                + byKind
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MaskedCount}. */
    public static final class Builder {
        private Map<String, Integer> byKind;
        private Integer total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code by_kind} property.
         *
         * @param byKind the value
         * @return this builder
         */
        public Builder byKind(Map<String, Integer> byKind) {
            this.byKind = Utils.mutableMap(byKind);
            return this;
        }

        /**
         * Puts an entry in {@code by_kind}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putByKindItem(String key, Integer item) {
            if (this.byKind == null) {
                this.byKind = new LinkedHashMap<>();
            }
            this.byKind.put(key, item);
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Integer total) {
            this.total = total;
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
         * The {@code MaskedCount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MaskedCount build() {
            Utils.checkRequired(byKind, "by_kind");
            Utils.checkRequired(total, "total");
            return new MaskedCount(this);
        }
    }

    /**
     * Parse {@code json} as {@code MaskedCount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MaskedCount fromJson(String json) {
        return Utils.parse(json, MaskedCount.class);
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
