// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Who acknowledged a change, and when.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Acknowledgement {
    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> by = JsonField.missing();

    @JsonProperty("display")
    private String display;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Acknowledgement() {}

    private Acknowledgement(Builder builder) {
        this.at = builder.at;
        this.by = builder.by;
        this.display = builder.display;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Acknowledgement}.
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
        builder.at = at;
        builder.by = by;
        builder.display = display;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> by() {
        return by.asOptional();
    }

    /**
     * The {@code display} property.
     *
     * @return the value, never null
     */
    public String display() {
        return Utils.required(display, "display");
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
        Acknowledgement that = (Acknowledgement) o;
        return Objects.equals(at, that.at)
                && Objects.equals(by, that.by)
                && Objects.equals(display, that.display)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at, by, display, additionalProperties);
    }

    @Override
    public String toString() {
        return "Acknowledgement{"
                + "at="
                + at
                + ", by="
                + by
                + ", display="
                + display
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Acknowledgement}. */
    public static final class Builder {
        private OffsetDateTime at;
        private JsonField<UUID> by = JsonField.missing();
        private String display;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code by} property.
         *
         * @param by the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder by(UUID by) {
            this.by = JsonField.ofNullable(by);
            return this;
        }

        /**
         * The {@code display} property.
         *
         * @param display the value
         * @return this builder
         */
        public Builder display(String display) {
            this.display = display;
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
         * The {@code Acknowledgement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Acknowledgement build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(display, "display");
            return new Acknowledgement(this);
        }
    }

    /**
     * Parse {@code json} as {@code Acknowledgement}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Acknowledgement fromJson(String json) {
        return Utils.parse(json, Acknowledgement.class);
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
