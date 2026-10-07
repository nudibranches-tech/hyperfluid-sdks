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
import java.util.UUID;

/**
 * Entry for a single user's attributes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UserAttributesEntry {
    @JsonProperty("attributes")
    private List<String> attributes;

    @JsonProperty("user_id")
    private UUID userId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UserAttributesEntry() {}

    private UserAttributesEntry(Builder builder) {
        this.attributes = Utils.copyList(builder.attributes);
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UserAttributesEntry}.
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
        builder.attributes = Utils.mutableList(attributes);
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * List of attributes in <code>namespace::value</code> format.
     *
     * @return the value, never null
     */
    public List<String> attributes() {
        return Utils.required(attributes, "attributes");
    }

    /**
     * User ID.
     *
     * @return the value, never null
     */
    public UUID userId() {
        return Utils.required(userId, "user_id");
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
        UserAttributesEntry that = (UserAttributesEntry) o;
        return Objects.equals(attributes, that.attributes)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attributes, userId, additionalProperties);
    }

    @Override
    public String toString() {
        return "UserAttributesEntry{"
                + "attributes="
                + attributes
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UserAttributesEntry}. */
    public static final class Builder {
        private List<String> attributes;
        private UUID userId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * List of attributes in <code>namespace::value</code> format.
         *
         * @param attributes the value
         * @return this builder
         */
        public Builder attributes(List<String> attributes) {
            this.attributes = Utils.mutableList(attributes);
            return this;
        }

        /**
         * Adds an item to {@code attributes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAttributesItem(String item) {
            if (this.attributes == null) {
                this.attributes = new ArrayList<>();
            }
            this.attributes.add(item);
            return this;
        }

        /**
         * User ID.
         *
         * @param userId the value
         * @return this builder
         */
        public Builder userId(UUID userId) {
            this.userId = userId;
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
         * The {@code UserAttributesEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UserAttributesEntry build() {
            Utils.checkRequired(attributes, "attributes");
            Utils.checkRequired(userId, "user_id");
            return new UserAttributesEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code UserAttributesEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UserAttributesEntry fromJson(String json) {
        return Utils.parse(json, UserAttributesEntry.class);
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
