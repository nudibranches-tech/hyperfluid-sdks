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
 * How many Spec items the version adds, rewrites and removes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ItemCounts {
    @JsonProperty("added")
    private Integer added;

    @JsonProperty("modified")
    private Integer modified;

    @JsonProperty("removed")
    private Integer removed;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ItemCounts() {}

    private ItemCounts(Builder builder) {
        this.added = builder.added;
        this.modified = builder.modified;
        this.removed = builder.removed;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ItemCounts}.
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
        builder.added = added;
        builder.modified = modified;
        builder.removed = removed;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code added} property.
     *
     * @return the value, never null
     */
    public Integer added() {
        return Utils.required(added, "added");
    }

    /**
     * The {@code modified} property.
     *
     * @return the value, never null
     */
    public Integer modified() {
        return Utils.required(modified, "modified");
    }

    /**
     * The {@code removed} property.
     *
     * @return the value, never null
     */
    public Integer removed() {
        return Utils.required(removed, "removed");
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
        ItemCounts that = (ItemCounts) o;
        return Objects.equals(added, that.added)
                && Objects.equals(modified, that.modified)
                && Objects.equals(removed, that.removed)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(added, modified, removed, additionalProperties);
    }

    @Override
    public String toString() {
        return "ItemCounts{"
                + "added="
                + added
                + ", modified="
                + modified
                + ", removed="
                + removed
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ItemCounts}. */
    public static final class Builder {
        private Integer added;
        private Integer modified;
        private Integer removed;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code added} property.
         *
         * @param added the value
         * @return this builder
         */
        public Builder added(Integer added) {
            this.added = added;
            return this;
        }

        /**
         * The {@code modified} property.
         *
         * @param modified the value
         * @return this builder
         */
        public Builder modified(Integer modified) {
            this.modified = modified;
            return this;
        }

        /**
         * The {@code removed} property.
         *
         * @param removed the value
         * @return this builder
         */
        public Builder removed(Integer removed) {
            this.removed = removed;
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
         * The {@code ItemCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ItemCounts build() {
            Utils.checkRequired(added, "added");
            Utils.checkRequired(modified, "modified");
            Utils.checkRequired(removed, "removed");
            return new ItemCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code ItemCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ItemCounts fromJson(String json) {
        return Utils.parse(json, ItemCounts.class);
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
