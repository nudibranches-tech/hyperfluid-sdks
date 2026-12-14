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
public final class DropDescribeRequest {
    @JsonProperty("ids")
    private List<String> ids;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DropDescribeRequest() {}

    private DropDescribeRequest(Builder builder) {
        this.ids = Utils.copyList(builder.ids);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DropDescribeRequest}.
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
        builder.ids = Utils.mutableList(ids);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code ids} property.
     *
     * @return the value, never null
     */
    public List<String> ids() {
        return Utils.required(ids, "ids");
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
        DropDescribeRequest that = (DropDescribeRequest) o;
        return Objects.equals(ids, that.ids)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ids, additionalProperties);
    }

    @Override
    public String toString() {
        return "DropDescribeRequest{"
                + "ids="
                + ids
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DropDescribeRequest}. */
    public static final class Builder {
        private List<String> ids;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code ids} property.
         *
         * @param ids the value
         * @return this builder
         */
        public Builder ids(List<String> ids) {
            this.ids = Utils.mutableList(ids);
            return this;
        }

        /**
         * Adds an item to {@code ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIdsItem(String item) {
            if (this.ids == null) {
                this.ids = new ArrayList<>();
            }
            this.ids.add(item);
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
         * The {@code DropDescribeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DropDescribeRequest build() {
            Utils.checkRequired(ids, "ids");
            return new DropDescribeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code DropDescribeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DropDescribeRequest fromJson(String json) {
        return Utils.parse(json, DropDescribeRequest.class);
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
