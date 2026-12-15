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
public final class Entity {
    @JsonProperty("fields")
    private List<Field> fields;

    @JsonProperty("id")
    private String id;

    @JsonProperty("label")
    private String label;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Entity() {}

    private Entity(Builder builder) {
        this.fields = Utils.copyList(builder.fields);
        this.id = builder.id;
        this.label = builder.label;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Entity}.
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
        builder.fields = Utils.mutableList(fields);
        builder.id = id;
        builder.label = label;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code fields} property.
     *
     * @return the value, never null
     */
    public List<Field> fields() {
        return Utils.required(fields, "fields");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code label} property.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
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
        Entity that = (Entity) o;
        return Objects.equals(fields, that.fields)
                && Objects.equals(id, that.id)
                && Objects.equals(label, that.label)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, id, label, additionalProperties);
    }

    @Override
    public String toString() {
        return "Entity{"
                + "fields="
                + fields
                + ", id="
                + id
                + ", label="
                + label
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Entity}. */
    public static final class Builder {
        private List<Field> fields;
        private String id;
        private String label;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code fields} property.
         *
         * @param fields the value
         * @return this builder
         */
        public Builder fields(List<Field> fields) {
            this.fields = Utils.mutableList(fields);
            return this;
        }

        /**
         * Adds an item to {@code fields}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFieldsItem(Field item) {
            if (this.fields == null) {
                this.fields = new ArrayList<>();
            }
            this.fields.add(item);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code label} property.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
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
         * The {@code Entity}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Entity build() {
            Utils.checkRequired(fields, "fields");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(label, "label");
            return new Entity(this);
        }
    }

    /**
     * Parse {@code json} as {@code Entity}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Entity fromJson(String json) {
        return Utils.parse(json, Entity.class);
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
