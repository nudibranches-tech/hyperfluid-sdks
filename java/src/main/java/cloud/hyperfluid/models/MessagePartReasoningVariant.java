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

/**
 * Model reasoning / thinking trace.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MessagePartReasoningVariant {
    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "reasoning";

    @JsonProperty("text")
    private String text;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MessagePartReasoningVariant() {}

    private MessagePartReasoningVariant(Builder builder) {
        this.durationMs = builder.durationMs;
        this.id = builder.id;
        this.kind = builder.kind;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MessagePartReasoningVariant}.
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
        builder.durationMs = durationMs;
        builder.id = id;
        builder.kind = kind;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How long it took, in milliseconds; absent while it runs and on engines that do not say.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * Id of the part (<code>prt_...</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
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
        MessagePartReasoningVariant that = (MessagePartReasoningVariant) o;
        return Objects.equals(durationMs, that.durationMs)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(durationMs, id, kind, text, additionalProperties);
    }

    @Override
    public String toString() {
        return "MessagePartReasoningVariant{"
                + "durationMs="
                + durationMs
                + ", id="
                + id
                + ", kind="
                + kind
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MessagePartReasoningVariant}. */
    public static final class Builder {
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<String> id = JsonField.missing();
        private String kind = "reasoning";
        private String text;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How long it took, in milliseconds; absent while it runs and on engines that do not say.
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * Id of the part (<code>prt_...</code>).
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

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
         * The {@code MessagePartReasoningVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MessagePartReasoningVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(text, "text");
            return new MessagePartReasoningVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code MessagePartReasoningVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessagePartReasoningVariant fromJson(String json) {
        return Utils.parse(json, MessagePartReasoningVariant.class);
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
