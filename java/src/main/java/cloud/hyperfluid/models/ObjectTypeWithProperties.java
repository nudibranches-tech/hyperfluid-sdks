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
 * [<code>ObjectType</code>] plus its [<code>PropertyDefinition</code>]s — what <code>
 * get_object_type</code> returns, so a single call gets the whole shape of the type.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ObjectTypeWithProperties {
    @JsonProperty("object_type")
    private ObjectType objectType;

    @JsonProperty("properties")
    private List<PropertyDefinition> properties;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ObjectTypeWithProperties() {}

    private ObjectTypeWithProperties(Builder builder) {
        this.objectType = builder.objectType;
        this.properties = Utils.copyList(builder.properties);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ObjectTypeWithProperties}.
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
        builder.objectType = objectType;
        builder.properties = Utils.mutableList(properties);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code object_type} property.
     *
     * @return the value, never null
     */
    public ObjectType objectType() {
        return Utils.required(objectType, "object_type");
    }

    /**
     * The {@code properties} property.
     *
     * @return the value, never null
     */
    public List<PropertyDefinition> properties() {
        return Utils.required(properties, "properties");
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
        ObjectTypeWithProperties that = (ObjectTypeWithProperties) o;
        return Objects.equals(objectType, that.objectType)
                && Objects.equals(properties, that.properties)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(objectType, properties, additionalProperties);
    }

    @Override
    public String toString() {
        return "ObjectTypeWithProperties{"
                + "objectType="
                + objectType
                + ", properties="
                + properties
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ObjectTypeWithProperties}. */
    public static final class Builder {
        private ObjectType objectType;
        private List<PropertyDefinition> properties;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code object_type} property.
         *
         * @param objectType the value
         * @return this builder
         */
        public Builder objectType(ObjectType objectType) {
            this.objectType = objectType;
            return this;
        }

        /**
         * The {@code properties} property.
         *
         * @param properties the value
         * @return this builder
         */
        public Builder properties(List<PropertyDefinition> properties) {
            this.properties = Utils.mutableList(properties);
            return this;
        }

        /**
         * Adds an item to {@code properties}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPropertiesItem(PropertyDefinition item) {
            if (this.properties == null) {
                this.properties = new ArrayList<>();
            }
            this.properties.add(item);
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
         * The {@code ObjectTypeWithProperties}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ObjectTypeWithProperties build() {
            Utils.checkRequired(objectType, "object_type");
            Utils.checkRequired(properties, "properties");
            return new ObjectTypeWithProperties(this);
        }
    }

    /**
     * Parse {@code json} as {@code ObjectTypeWithProperties}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ObjectTypeWithProperties fromJson(String json) {
        return Utils.parse(json, ObjectTypeWithProperties.class);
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
