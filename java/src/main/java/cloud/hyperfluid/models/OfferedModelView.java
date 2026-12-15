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
 * A model the organization's AI gateway offers this product.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferedModelView {
    @JsonProperty("id")
    private String id;

    @JsonProperty("platform_hosted")
    private Boolean platformHosted;

    @JsonProperty("purposes")
    private List<String> purposes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferedModelView() {}

    private OfferedModelView(Builder builder) {
        this.id = builder.id;
        this.platformHosted = builder.platformHosted;
        this.purposes = Utils.copyList(builder.purposes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferedModelView}.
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
        builder.id = id;
        builder.platformHosted = platformHosted;
        builder.purposes = Utils.mutableList(purposes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code platform_hosted} property.
     *
     * @return the value, never null
     */
    public Boolean platformHosted() {
        return Utils.required(platformHosted, "platform_hosted");
    }

    /**
     * <code>chat</code>, <code>embeddings</code>, <code>ocr</code>, <code>vision</code>.
     *
     * @return the value, never null
     */
    public List<String> purposes() {
        return Utils.required(purposes, "purposes");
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
        OfferedModelView that = (OfferedModelView) o;
        return Objects.equals(id, that.id)
                && Objects.equals(platformHosted, that.platformHosted)
                && Objects.equals(purposes, that.purposes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, platformHosted, purposes, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferedModelView{"
                + "id="
                + id
                + ", platformHosted="
                + platformHosted
                + ", purposes="
                + purposes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferedModelView}. */
    public static final class Builder {
        private String id;
        private Boolean platformHosted;
        private List<String> purposes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code platform_hosted} property.
         *
         * @param platformHosted the value
         * @return this builder
         */
        public Builder platformHosted(Boolean platformHosted) {
            this.platformHosted = platformHosted;
            return this;
        }

        /**
         * <code>chat</code>, <code>embeddings</code>, <code>ocr</code>, <code>vision</code>.
         *
         * @param purposes the value
         * @return this builder
         */
        public Builder purposes(List<String> purposes) {
            this.purposes = Utils.mutableList(purposes);
            return this;
        }

        /**
         * Adds an item to {@code purposes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPurposesItem(String item) {
            if (this.purposes == null) {
                this.purposes = new ArrayList<>();
            }
            this.purposes.add(item);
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
         * The {@code OfferedModelView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferedModelView build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(platformHosted, "platform_hosted");
            Utils.checkRequired(purposes, "purposes");
            return new OfferedModelView(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferedModelView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OfferedModelView fromJson(String json) {
        return Utils.parse(json, OfferedModelView.class);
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
