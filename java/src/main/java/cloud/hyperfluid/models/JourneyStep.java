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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class JourneyStep {
    @JsonProperty("action")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> action = JsonField.missing();

    @JsonProperty("example")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> example = JsonField.missing();

    @JsonProperty("need")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> need = JsonField.missing();

    @JsonProperty("screen")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> screen = JsonField.missing();

    @JsonProperty("text")
    private String text;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private JourneyStep() {}

    private JourneyStep(Builder builder) {
        this.action = builder.action;
        this.example = builder.example;
        this.need = builder.need;
        this.screen = builder.screen;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code JourneyStep}.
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
        builder.action = action;
        builder.example = example;
        builder.need = need;
        builder.screen = screen;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>create</code>, <code>update</code> or a transition of the Screen's entity.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> action() {
        return action.asOptional();
    }

    /**
     * The Example that proves the step.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> example() {
        return example.asOptional();
    }

    /**
     * The {@code need} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> need() {
        return need.asOptional();
    }

    /**
     * The {@code screen} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> screen() {
        return screen.asOptional();
    }

    /**
     * The {@code text} property.
     *
     * @return the value, never null
     */
    public String text() {
        return Utils.required(text, "text");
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
        JourneyStep that = (JourneyStep) o;
        return Objects.equals(action, that.action)
                && Objects.equals(example, that.example)
                && Objects.equals(need, that.need)
                && Objects.equals(screen, that.screen)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, example, need, screen, text, additionalProperties);
    }

    @Override
    public String toString() {
        return "JourneyStep{"
                + "action="
                + action
                + ", example="
                + example
                + ", need="
                + need
                + ", screen="
                + screen
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link JourneyStep}. */
    public static final class Builder {
        private JsonField<String> action = JsonField.missing();
        private JsonField<String> example = JsonField.missing();
        private JsonField<String> need = JsonField.missing();
        private JsonField<String> screen = JsonField.missing();
        private String text;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>create</code>, <code>update</code> or a transition of the Screen's entity.
         *
         * @param action the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder action(String action) {
            this.action = JsonField.ofNullable(action);
            return this;
        }

        /**
         * The Example that proves the step.
         *
         * @param example the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder example(String example) {
            this.example = JsonField.ofNullable(example);
            return this;
        }

        /**
         * The {@code need} property.
         *
         * @param need the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder need(String need) {
            this.need = JsonField.ofNullable(need);
            return this;
        }

        /**
         * The {@code screen} property.
         *
         * @param screen the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder screen(String screen) {
            this.screen = JsonField.ofNullable(screen);
            return this;
        }

        /**
         * The {@code text} property.
         *
         * @param text the value
         * @return this builder
         */
        public Builder text(String text) {
            this.text = text;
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
         * The {@code JourneyStep}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public JourneyStep build() {
            Utils.checkRequired(text, "text");
            return new JourneyStep(this);
        }
    }

    /**
     * Parse {@code json} as {@code JourneyStep}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static JourneyStep fromJson(String json) {
        return Utils.parse(json, JourneyStep.class);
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
