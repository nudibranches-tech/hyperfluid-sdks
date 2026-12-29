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
import java.util.Optional;

/**
 * The objects a person picked in one folder, exported as one zip. Zip entry names are the keys
 * minus <code>base_prefix</code>, so a picked folder keeps its tree.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchiveSelection {
    @JsonProperty("base_prefix")
    private String basePrefix;

    @JsonProperty("keys")
    private List<String> keys;

    @JsonProperty("prefixes")
    private List<String> prefixes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchiveSelection() {}

    private ArchiveSelection(Builder builder) {
        this.basePrefix = builder.basePrefix;
        this.keys = Utils.copyList(builder.keys);
        this.prefixes = Utils.copyList(builder.prefixes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchiveSelection}.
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
        builder.basePrefix = basePrefix;
        builder.keys = Utils.mutableList(keys);
        builder.prefixes = Utils.mutableList(prefixes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The folder the person is in: <code>""</code> or a value ending in <code>/</code>.
     *
     * @return the value, never null
     */
    public String basePrefix() {
        return Utils.required(basePrefix, "base_prefix");
    }

    /**
     * Objects, each under <code>base_prefix</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> keys() {
        return Optional.ofNullable(keys);
    }

    /**
     * Folders, each under <code>base_prefix</code> and ending in <code>/</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> prefixes() {
        return Optional.ofNullable(prefixes);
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
        ArchiveSelection that = (ArchiveSelection) o;
        return Objects.equals(basePrefix, that.basePrefix)
                && Objects.equals(keys, that.keys)
                && Objects.equals(prefixes, that.prefixes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(basePrefix, keys, prefixes, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchiveSelection{"
                + "basePrefix="
                + basePrefix
                + ", keys="
                + keys
                + ", prefixes="
                + prefixes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchiveSelection}. */
    public static final class Builder {
        private String basePrefix;
        private List<String> keys;
        private List<String> prefixes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The folder the person is in: <code>""</code> or a value ending in <code>/</code>.
         *
         * @param basePrefix the value
         * @return this builder
         */
        public Builder basePrefix(String basePrefix) {
            this.basePrefix = basePrefix;
            return this;
        }

        /**
         * Objects, each under <code>base_prefix</code>.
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
         * Folders, each under <code>base_prefix</code> and ending in <code>/</code>.
         *
         * @param prefixes the value
         * @return this builder
         */
        public Builder prefixes(List<String> prefixes) {
            this.prefixes = Utils.mutableList(prefixes);
            return this;
        }

        /**
         * Adds an item to {@code prefixes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPrefixesItem(String item) {
            if (this.prefixes == null) {
                this.prefixes = new ArrayList<>();
            }
            this.prefixes.add(item);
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
         * The {@code ArchiveSelection}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchiveSelection build() {
            Utils.checkRequired(basePrefix, "base_prefix");
            return new ArchiveSelection(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchiveSelection}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchiveSelection fromJson(String json) {
        return Utils.parse(json, ArchiveSelection.class);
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
