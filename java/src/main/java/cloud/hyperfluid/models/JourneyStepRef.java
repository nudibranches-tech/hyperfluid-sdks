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

/**
 * The step of a Journey that goes through a Screen ("J-1 · step 2").
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class JourneyStepRef {
    @JsonProperty("journey")
    private String journey;

    @JsonProperty("step")
    private Integer step;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private JourneyStepRef() {}

    private JourneyStepRef(Builder builder) {
        this.journey = builder.journey;
        this.step = builder.step;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code JourneyStepRef}.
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
        builder.journey = journey;
        builder.step = step;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code journey} property.
     *
     * @return the value, never null
     */
    public String journey() {
        return Utils.required(journey, "journey");
    }

    /**
     * From 1.
     *
     * @return the value, never null
     */
    public Integer step() {
        return Utils.required(step, "step");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        JourneyStepRef that = (JourneyStepRef) o;
        return Objects.equals(journey, that.journey)
                && Objects.equals(step, that.step)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(journey, step, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "JourneyStepRef{"
                + "journey="
                + journey
                + ", step="
                + step
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link JourneyStepRef}. */
    public static final class Builder {
        private String journey;
        private Integer step;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code journey} property.
         *
         * @param journey the value
         * @return this builder
         */
        public Builder journey(String journey) {
            this.journey = journey;
            return this;
        }

        /**
         * From 1.
         *
         * @param step the value
         * @return this builder
         */
        public Builder step(Integer step) {
            this.step = step;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code JourneyStepRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public JourneyStepRef build() {
            Utils.checkRequired(journey, "journey");
            Utils.checkRequired(step, "step");
            Utils.checkRequired(title, "title");
            return new JourneyStepRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code JourneyStepRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static JourneyStepRef fromJson(String json) {
        return Utils.parse(json, JourneyStepRef.class);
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
