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
public final class CreateFakerTableStructuredRequest {
    @JsonProperty("fields")
    private List<FakerTableFields> fields;

    @JsonProperty("table_name")
    private String tableName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateFakerTableStructuredRequest() {}

    private CreateFakerTableStructuredRequest(Builder builder) {
        this.fields = Utils.copyList(builder.fields);
        this.tableName = builder.tableName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateFakerTableStructuredRequest}.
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
        builder.tableName = tableName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code fields} property.
     *
     * @return the value, never null
     */
    public List<FakerTableFields> fields() {
        return Utils.required(fields, "fields");
    }

    /**
     * The {@code table_name} property.
     *
     * @return the value, never null
     */
    public String tableName() {
        return Utils.required(tableName, "table_name");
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
        CreateFakerTableStructuredRequest that = (CreateFakerTableStructuredRequest) o;
        return Objects.equals(fields, that.fields)
                && Objects.equals(tableName, that.tableName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, tableName, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateFakerTableStructuredRequest{"
                + "fields="
                + fields
                + ", tableName="
                + tableName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateFakerTableStructuredRequest}. */
    public static final class Builder {
        private List<FakerTableFields> fields;
        private String tableName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code fields} property.
         *
         * @param fields the value
         * @return this builder
         */
        public Builder fields(List<FakerTableFields> fields) {
            this.fields = Utils.mutableList(fields);
            return this;
        }

        /**
         * Adds an item to {@code fields}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFieldsItem(FakerTableFields item) {
            if (this.fields == null) {
                this.fields = new ArrayList<>();
            }
            this.fields.add(item);
            return this;
        }

        /**
         * The {@code table_name} property.
         *
         * @param tableName the value
         * @return this builder
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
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
         * The {@code CreateFakerTableStructuredRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateFakerTableStructuredRequest build() {
            Utils.checkRequired(fields, "fields");
            Utils.checkRequired(tableName, "table_name");
            return new CreateFakerTableStructuredRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateFakerTableStructuredRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateFakerTableStructuredRequest fromJson(String json) {
        return Utils.parse(json, CreateFakerTableStructuredRequest.class);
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
