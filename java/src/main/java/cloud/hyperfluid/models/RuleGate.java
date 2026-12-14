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

/**
 * The gate of a version: each needed approval, met or not, on the subject they bind to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RuleGate {
    @JsonProperty("items")
    private List<GateItem> items;

    @JsonProperty("subject_hash")
    private String subjectHash;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RuleGate() {}

    private RuleGate(Builder builder) {
        this.items = Utils.copyList(builder.items);
        this.subjectHash = builder.subjectHash;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RuleGate}.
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
        builder.items = Utils.mutableList(items);
        builder.subjectHash = subjectHash;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code items} property.
     *
     * @return the value, never null
     */
    public List<GateItem> items() {
        return Utils.required(items, "items");
    }

    /**
     * What an approval binds to now: send it back with an approval.
     *
     * @return the value, never null
     */
    public String subjectHash() {
        return Utils.required(subjectHash, "subject_hash");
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
        RuleGate that = (RuleGate) o;
        return Objects.equals(items, that.items)
                && Objects.equals(subjectHash, that.subjectHash)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, subjectHash, additionalProperties);
    }

    @Override
    public String toString() {
        return "RuleGate{"
                + "items="
                + items
                + ", subjectHash="
                + subjectHash
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RuleGate}. */
    public static final class Builder {
        private List<GateItem> items;
        private String subjectHash;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code items} property.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<GateItem> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(GateItem item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * What an approval binds to now: send it back with an approval.
         *
         * @param subjectHash the value
         * @return this builder
         */
        public Builder subjectHash(String subjectHash) {
            this.subjectHash = subjectHash;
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
         * The {@code RuleGate}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RuleGate build() {
            Utils.checkRequired(items, "items");
            Utils.checkRequired(subjectHash, "subject_hash");
            return new RuleGate(this);
        }
    }

    /**
     * Parse {@code json} as {@code RuleGate}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RuleGate fromJson(String json) {
        return Utils.parse(json, RuleGate.class);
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
