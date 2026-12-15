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
 * One line of a diff, with its number on each side it is on.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DiffLine {
    @JsonProperty("kind")
    private DiffLineKind kind;

    @JsonProperty("new_line")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> newLine = JsonField.missing();

    @JsonProperty("old_line")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> oldLine = JsonField.missing();

    @JsonProperty("text")
    private String text;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DiffLine() {}

    private DiffLine(Builder builder) {
        this.kind = builder.kind;
        this.newLine = builder.newLine;
        this.oldLine = builder.oldLine;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DiffLine}.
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
        builder.newLine = newLine;
        builder.oldLine = oldLine;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public DiffLineKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code new_line} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> newLine() {
        return newLine.asOptional();
    }

    /**
     * The {@code old_line} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> oldLine() {
        return oldLine.asOptional();
    }

    /**
     * Without its line ending.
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
        DiffLine that = (DiffLine) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(newLine, that.newLine)
                && Objects.equals(oldLine, that.oldLine)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, newLine, oldLine, text, additionalProperties);
    }

    @Override
    public String toString() {
        return "DiffLine{"
                + "kind="
                + kind
                + ", newLine="
                + newLine
                + ", oldLine="
                + oldLine
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DiffLine}. */
    public static final class Builder {
        private DiffLineKind kind;
        private JsonField<Integer> newLine = JsonField.missing();
        private JsonField<Integer> oldLine = JsonField.missing();
        private String text;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(DiffLineKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code new_line} property.
         *
         * @param newLine the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder newLine(Integer newLine) {
            this.newLine = JsonField.ofNullable(newLine);
            return this;
        }

        /**
         * The {@code old_line} property.
         *
         * @param oldLine the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder oldLine(Integer oldLine) {
            this.oldLine = JsonField.ofNullable(oldLine);
            return this;
        }

        /**
         * Without its line ending.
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
         * The {@code DiffLine}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DiffLine build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(text, "text");
            return new DiffLine(this);
        }
    }

    /**
     * Parse {@code json} as {@code DiffLine}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DiffLine fromJson(String json) {
        return Utils.parse(json, DiffLine.class);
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
