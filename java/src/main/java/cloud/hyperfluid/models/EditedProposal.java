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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EditedProposal {
    @JsonProperty("body")
    private Map<String, Object> body;

    @JsonProperty("id")
    private String id;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EditedProposal() {}

    private EditedProposal(Builder builder) {
        this.body = Utils.copyMap(builder.body);
        this.id = builder.id;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EditedProposal}.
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
        builder.body = Utils.mutableMap(body);
        builder.id = id;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code body} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> body() {
        return Utils.required(body, "body");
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
        EditedProposal that = (EditedProposal) o;
        return Objects.equals(body, that.body)
                && Objects.equals(id, that.id)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(body, id, additionalProperties);
    }

    @Override
    public String toString() {
        return "EditedProposal{"
                + "body="
                + body
                + ", id="
                + id
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EditedProposal}. */
    public static final class Builder {
        private Map<String, Object> body;
        private String id;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code body} property.
         *
         * @param body the value
         * @return this builder
         */
        public Builder body(Map<String, Object> body) {
            this.body = Utils.mutableMap(body);
            return this;
        }

        /**
         * Puts an entry in {@code body}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putBodyItem(String key, Object item) {
            if (this.body == null) {
                this.body = new LinkedHashMap<>();
            }
            this.body.put(key, item);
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
         * The {@code EditedProposal}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EditedProposal build() {
            Utils.checkRequired(body, "body");
            Utils.checkRequired(id, "id");
            return new EditedProposal(this);
        }
    }

    /**
     * Parse {@code json} as {@code EditedProposal}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EditedProposal fromJson(String json) {
        return Utils.parse(json, EditedProposal.class);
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
