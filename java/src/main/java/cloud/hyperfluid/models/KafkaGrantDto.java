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
public final class KafkaGrantDto {
    @JsonProperty("name")
    private String name;

    @JsonProperty("operations")
    private List<KafkaOperationDto> operations;

    @JsonProperty("pattern_type")
    private KafkaPatternTypeDto patternType;

    @JsonProperty("resource_type")
    private KafkaResourceTypeDto resourceType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaGrantDto() {}

    private KafkaGrantDto(Builder builder) {
        this.name = builder.name;
        this.operations = Utils.copyList(builder.operations);
        this.patternType = builder.patternType;
        this.resourceType = builder.resourceType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaGrantDto}.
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
        builder.name = name;
        builder.operations = Utils.mutableList(operations);
        builder.patternType = patternType;
        builder.resourceType = resourceType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 1 to 249 characters. A topic name uses the characters Kafka accepts for one.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * At least one operation. <code>write</code> does not imply <code>read</code>; <code>describe
     * </code> is implied by any other operation on the resource.
     *
     * @return the value, never null
     */
    public List<KafkaOperationDto> operations() {
        return Utils.required(operations, "operations");
    }

    /**
     * The {@code pattern_type} property.
     *
     * @return the value, never null
     */
    public KafkaPatternTypeDto patternType() {
        return Utils.required(patternType, "pattern_type");
    }

    /**
     * The {@code resource_type} property.
     *
     * @return the value, never null
     */
    public KafkaResourceTypeDto resourceType() {
        return Utils.required(resourceType, "resource_type");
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
        KafkaGrantDto that = (KafkaGrantDto) o;
        return Objects.equals(name, that.name)
                && Objects.equals(operations, that.operations)
                && Objects.equals(patternType, that.patternType)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, operations, patternType, resourceType, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaGrantDto{"
                + "name="
                + name
                + ", operations="
                + operations
                + ", patternType="
                + patternType
                + ", resourceType="
                + resourceType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaGrantDto}. */
    public static final class Builder {
        private String name;
        private List<KafkaOperationDto> operations;
        private KafkaPatternTypeDto patternType;
        private KafkaResourceTypeDto resourceType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 1 to 249 characters. A topic name uses the characters Kafka accepts for one.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * At least one operation. <code>write</code> does not imply <code>read</code>; <code>
         * describe</code> is implied by any other operation on the resource.
         *
         * @param operations the value
         * @return this builder
         */
        public Builder operations(List<KafkaOperationDto> operations) {
            this.operations = Utils.mutableList(operations);
            return this;
        }

        /**
         * Adds an item to {@code operations}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOperationsItem(KafkaOperationDto item) {
            if (this.operations == null) {
                this.operations = new ArrayList<>();
            }
            this.operations.add(item);
            return this;
        }

        /**
         * The {@code pattern_type} property.
         *
         * @param patternType the value
         * @return this builder
         */
        public Builder patternType(KafkaPatternTypeDto patternType) {
            this.patternType = patternType;
            return this;
        }

        /**
         * The {@code resource_type} property.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(KafkaResourceTypeDto resourceType) {
            this.resourceType = resourceType;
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
         * The {@code KafkaGrantDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaGrantDto build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(operations, "operations");
            Utils.checkRequired(patternType, "pattern_type");
            Utils.checkRequired(resourceType, "resource_type");
            return new KafkaGrantDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaGrantDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaGrantDto fromJson(String json) {
        return Utils.parse(json, KafkaGrantDto.class);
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
