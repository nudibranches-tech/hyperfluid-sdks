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
 * The fact that made a rule fire, with the items of the new version it is about: the parts,
 * resources or models that are new or changed, the cost, nothing for a yes/no fact.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FactHeld {
    @JsonProperty("condition")
    private YggRuleCondition condition;

    @JsonProperty("items")
    private List<String> items;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FactHeld() {}

    private FactHeld(Builder builder) {
        this.condition = builder.condition;
        this.items = Utils.copyList(builder.items);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FactHeld}.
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
        builder.condition = condition;
        builder.items = Utils.mutableList(items);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code condition} property.
     *
     * @return the value, never null
     */
    public YggRuleCondition condition() {
        return Utils.required(condition, "condition");
    }

    /**
     * The {@code items} property.
     *
     * @return the value, never null
     */
    public List<String> items() {
        return Utils.required(items, "items");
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
        FactHeld that = (FactHeld) o;
        return Objects.equals(condition, that.condition)
                && Objects.equals(items, that.items)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(condition, items, additionalProperties);
    }

    @Override
    public String toString() {
        return "FactHeld{"
                + "condition="
                + condition
                + ", items="
                + items
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FactHeld}. */
    public static final class Builder {
        private YggRuleCondition condition;
        private List<String> items;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code condition} property.
         *
         * @param condition the value
         * @return this builder
         */
        public Builder condition(YggRuleCondition condition) {
            this.condition = condition;
            return this;
        }

        /**
         * The {@code items} property.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<String> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(String item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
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
         * The {@code FactHeld}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FactHeld build() {
            Utils.checkRequired(condition, "condition");
            Utils.checkRequired(items, "items");
            return new FactHeld(this);
        }
    }

    /**
     * Parse {@code json} as {@code FactHeld}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FactHeld fromJson(String json) {
        return Utils.parse(json, FactHeld.class);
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
