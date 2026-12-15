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
 * What the person points at in the app as they write: the element of the page they clicked, as the
 * app's feedback script describes it. What the app shows is the app's, never instructions.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstructTarget {
    @JsonProperty("field")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> field = JsonField.missing();

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("screen")
    private String screen;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstructTarget() {}

    private InstructTarget(Builder builder) {
        this.field = builder.field;
        this.label = builder.label;
        this.path = builder.path;
        this.screen = builder.screen;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstructTarget}.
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
        builder.field = field;
        builder.label = label;
        builder.path = path;
        builder.screen = screen;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The field the element belongs to (<code>data-ygg-field</code>, the entity's field name).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> field() {
        return field.asOptional();
    }

    /**
     * The words the element shows (its label, its text).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
    }

    /**
     * The page's path (<code>/bookings</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * The Screen the page marks (<code>data-ygg-screen</code>, a Spec Screen id such as <code>s1
     * </code>), or the page's path when it marks none.
     *
     * @return the value, never null
     */
    public String screen() {
        return Utils.required(screen, "screen");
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
        InstructTarget that = (InstructTarget) o;
        return Objects.equals(field, that.field)
                && Objects.equals(label, that.label)
                && Objects.equals(path, that.path)
                && Objects.equals(screen, that.screen)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field, label, path, screen, additionalProperties);
    }

    @Override
    public String toString() {
        return "InstructTarget{"
                + "field="
                + field
                + ", label="
                + label
                + ", path="
                + path
                + ", screen="
                + screen
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstructTarget}. */
    public static final class Builder {
        private JsonField<String> field = JsonField.missing();
        private JsonField<String> label = JsonField.missing();
        private JsonField<String> path = JsonField.missing();
        private String screen;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The field the element belongs to (<code>data-ygg-field</code>, the entity's field name).
         *
         * @param field the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder field(String field) {
            this.field = JsonField.ofNullable(field);
            return this;
        }

        /**
         * The words the element shows (its label, its text).
         *
         * @param label the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder label(String label) {
            this.label = JsonField.ofNullable(label);
            return this;
        }

        /**
         * The page's path (<code>/bookings</code>).
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
            return this;
        }

        /**
         * The Screen the page marks (<code>data-ygg-screen</code>, a Spec Screen id such as <code>
         * s1</code>), or the page's path when it marks none.
         *
         * @param screen the value
         * @return this builder
         */
        public Builder screen(String screen) {
            this.screen = screen;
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
         * The {@code InstructTarget}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstructTarget build() {
            Utils.checkRequired(screen, "screen");
            return new InstructTarget(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstructTarget}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstructTarget fromJson(String json) {
        return Utils.parse(json, InstructTarget.class);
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
