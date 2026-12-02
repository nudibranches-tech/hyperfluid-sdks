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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionLedgerSecret {
    @JsonProperty("keys")
    private List<String> keys;

    @JsonProperty("name")
    private String name;

    @JsonProperty("used_by")
    private List<HelmConversionObjectRef> usedBy;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionLedgerSecret() {}

    private HelmConversionLedgerSecret(Builder builder) {
        this.keys = Utils.copyList(builder.keys);
        this.name = builder.name;
        this.usedBy = Utils.copyList(builder.usedBy);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionLedgerSecret}.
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
        builder.keys = Utils.mutableList(keys);
        builder.name = name;
        builder.usedBy = Utils.mutableList(usedBy);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code keys} property.
     *
     * @return the value, never null
     */
    public List<String> keys() {
        return Utils.required(keys, "keys");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code used_by} property.
     *
     * @return the value, never null
     */
    public List<HelmConversionObjectRef> usedBy() {
        return Utils.required(usedBy, "used_by");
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
        HelmConversionLedgerSecret that = (HelmConversionLedgerSecret) o;
        return Objects.equals(keys, that.keys)
                && Objects.equals(name, that.name)
                && Objects.equals(usedBy, that.usedBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(keys, name, usedBy, additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionLedgerSecret{"
                + "keys="
                + keys
                + ", name="
                + name
                + ", usedBy="
                + usedBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionLedgerSecret}. */
    public static final class Builder {
        private List<String> keys;
        private String name;
        private List<HelmConversionObjectRef> usedBy;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code keys} property.
         *
         * @param keys the value
         * @return this builder
         */
        public Builder keys(List<String> keys) {
            this.keys = Utils.mutableList(keys);
            return this;
        }

        /**
         * Adds an item to {@code keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeysItem(String item) {
            if (this.keys == null) {
                this.keys = new ArrayList<>();
            }
            this.keys.add(item);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code used_by} property.
         *
         * @param usedBy the value
         * @return this builder
         */
        public Builder usedBy(List<HelmConversionObjectRef> usedBy) {
            this.usedBy = Utils.mutableList(usedBy);
            return this;
        }

        /**
         * Adds an item to {@code used_by}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUsedByItem(HelmConversionObjectRef item) {
            if (this.usedBy == null) {
                this.usedBy = new ArrayList<>();
            }
            this.usedBy.add(item);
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
         * The {@code HelmConversionLedgerSecret}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionLedgerSecret build() {
            Utils.checkRequired(keys, "keys");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(usedBy, "used_by");
            return new HelmConversionLedgerSecret(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionLedgerSecret}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionLedgerSecret fromJson(String json) {
        return Utils.parse(json, HelmConversionLedgerSecret.class);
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
