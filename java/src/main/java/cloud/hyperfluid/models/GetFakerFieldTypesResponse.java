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
public final class GetFakerFieldTypesResponse {
    @JsonProperty("data")
    private List<FakerFieldType> data;

    @JsonProperty("templates")
    private List<FakerTableTemplate> templates;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private GetFakerFieldTypesResponse() {}

    private GetFakerFieldTypesResponse(Builder builder) {
        this.data = Utils.copyList(builder.data);
        this.templates = Utils.copyList(builder.templates);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code GetFakerFieldTypesResponse}.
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
        builder.data = Utils.mutableList(data);
        builder.templates = Utils.mutableList(templates);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public List<FakerFieldType> data() {
        return Utils.required(data, "data");
    }

    /**
     * The {@code templates} property.
     *
     * @return the value, never null
     */
    public List<FakerTableTemplate> templates() {
        return Utils.required(templates, "templates");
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
        GetFakerFieldTypesResponse that = (GetFakerFieldTypesResponse) o;
        return Objects.equals(data, that.data)
                && Objects.equals(templates, that.templates)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data, templates, additionalProperties);
    }

    @Override
    public String toString() {
        return "GetFakerFieldTypesResponse{"
                + "data="
                + data
                + ", templates="
                + templates
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link GetFakerFieldTypesResponse}. */
    public static final class Builder {
        private List<FakerFieldType> data;
        private List<FakerTableTemplate> templates;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data} property.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(List<FakerFieldType> data) {
            this.data = Utils.mutableList(data);
            return this;
        }

        /**
         * Adds an item to {@code data}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataItem(FakerFieldType item) {
            if (this.data == null) {
                this.data = new ArrayList<>();
            }
            this.data.add(item);
            return this;
        }

        /**
         * The {@code templates} property.
         *
         * @param templates the value
         * @return this builder
         */
        public Builder templates(List<FakerTableTemplate> templates) {
            this.templates = Utils.mutableList(templates);
            return this;
        }

        /**
         * Adds an item to {@code templates}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTemplatesItem(FakerTableTemplate item) {
            if (this.templates == null) {
                this.templates = new ArrayList<>();
            }
            this.templates.add(item);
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
         * The {@code GetFakerFieldTypesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public GetFakerFieldTypesResponse build() {
            Utils.checkRequired(data, "data");
            Utils.checkRequired(templates, "templates");
            return new GetFakerFieldTypesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code GetFakerFieldTypesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static GetFakerFieldTypesResponse fromJson(String json) {
        return Utils.parse(json, GetFakerFieldTypesResponse.class);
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
