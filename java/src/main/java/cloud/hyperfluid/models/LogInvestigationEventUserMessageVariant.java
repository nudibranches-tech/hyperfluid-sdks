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
public final class LogInvestigationEventUserMessageVariant {
    @JsonProperty("kind")
    private String kind = "user_message";

    @JsonProperty("message_kind")
    private UserMessageKind messageKind;

    @JsonProperty("text")
    private String text;

    @JsonProperty("turn")
    private Integer turn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationEventUserMessageVariant() {}

    private LogInvestigationEventUserMessageVariant(Builder builder) {
        this.kind = builder.kind;
        this.messageKind = builder.messageKind;
        this.text = builder.text;
        this.turn = builder.turn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationEventUserMessageVariant}.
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
        builder.kind = kind;
        builder.messageKind = messageKind;
        builder.text = text;
        builder.turn = turn;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code message_kind} property.
     *
     * @return the value, never null
     */
    public UserMessageKind messageKind() {
        return Utils.required(messageKind, "message_kind");
    }

    /**
     * Masked, as the model sees it.
     *
     * @return the value, never null
     */
    public String text() {
        return Utils.required(text, "text");
    }

    /**
     * The {@code turn} property.
     *
     * @return the value, never null
     */
    public Integer turn() {
        return Utils.required(turn, "turn");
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
        LogInvestigationEventUserMessageVariant that = (LogInvestigationEventUserMessageVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(messageKind, that.messageKind)
                && Objects.equals(text, that.text)
                && Objects.equals(turn, that.turn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, messageKind, text, turn, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationEventUserMessageVariant{"
                + "kind="
                + kind
                + ", messageKind="
                + messageKind
                + ", text="
                + text
                + ", turn="
                + turn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationEventUserMessageVariant}. */
    public static final class Builder {
        private String kind = "user_message";
        private UserMessageKind messageKind;
        private String text;
        private Integer turn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code message_kind} property.
         *
         * @param messageKind the value
         * @return this builder
         */
        public Builder messageKind(UserMessageKind messageKind) {
            this.messageKind = messageKind;
            return this;
        }

        /**
         * Masked, as the model sees it.
         *
         * @param text the value
         * @return this builder
         */
        public Builder text(String text) {
            this.text = text;
            return this;
        }

        /**
         * The {@code turn} property.
         *
         * @param turn the value
         * @return this builder
         */
        public Builder turn(Integer turn) {
            this.turn = turn;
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
         * The {@code LogInvestigationEventUserMessageVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationEventUserMessageVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(messageKind, "message_kind");
            Utils.checkRequired(text, "text");
            Utils.checkRequired(turn, "turn");
            return new LogInvestigationEventUserMessageVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationEventUserMessageVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationEventUserMessageVariant fromJson(String json) {
        return Utils.parse(json, LogInvestigationEventUserMessageVariant.class);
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
