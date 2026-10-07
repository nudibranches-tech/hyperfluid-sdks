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
 * Prose (markdown).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MessagePartTextVariant {
    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "text";

    @JsonProperty("text")
    private String text;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MessagePartTextVariant() {}

    private MessagePartTextVariant(Builder builder) {
        this.id = builder.id;
        this.kind = builder.kind;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MessagePartTextVariant}.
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
        builder.kind = kind;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * opencode part id (<code>prt_...</code>). Optional for back-compat: rows from an older BFF
     * omit it and the reducer falls back to append-only ordering.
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
        MessagePartTextVariant that = (MessagePartTextVariant) o;
        return Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, kind, text, additionalProperties);
    }

    @Override
    public String toString() {
        return "MessagePartTextVariant{"
                + "id="
                + id
                + ", kind="
                + kind
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MessagePartTextVariant}. */
    public static final class Builder {
        private JsonField<String> id = JsonField.missing();
        private String kind = "text";
        private String text;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * opencode part id (<code>prt_...</code>). Optional for back-compat: rows from an older BFF
         * omit it and the reducer falls back to append-only ordering.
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
         * The {@code MessagePartTextVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MessagePartTextVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(text, "text");
            return new MessagePartTextVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code MessagePartTextVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessagePartTextVariant fromJson(String json) {
        return Utils.parse(json, MessagePartTextVariant.class);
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
