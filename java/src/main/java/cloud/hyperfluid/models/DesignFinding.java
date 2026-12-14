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
 * A finding of a check on one render, with the width it was found at.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignFinding {
    @JsonProperty("box")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FindingBox> box = JsonField.missing();

    @JsonProperty("check")
    private String check;

    @JsonProperty("message")
    private String message;

    @JsonProperty("rule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rule = JsonField.missing();

    @JsonProperty("selector")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> selector = JsonField.missing();

    @JsonProperty("width")
    private Integer width;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignFinding() {}

    private DesignFinding(Builder builder) {
        this.box = builder.box;
        this.check = builder.check;
        this.message = builder.message;
        this.rule = builder.rule;
        this.selector = builder.selector;
        this.width = builder.width;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignFinding}.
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
        builder.box = box;
        builder.check = check;
        builder.message = message;
        builder.rule = rule;
        builder.selector = selector;
        builder.width = width;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code box} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FindingBox> box() {
        return box.asOptional();
    }

    /**
     * The {@code check} property.
     *
     * @return the value, never null
     */
    public String check() {
        return Utils.required(check, "check");
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rule() {
        return rule.asOptional();
    }

    /**
     * The {@code selector} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> selector() {
        return selector.asOptional();
    }

    /**
     * The {@code width} property.
     *
     * @return the value, never null
     */
    public Integer width() {
        return Utils.required(width, "width");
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
        DesignFinding that = (DesignFinding) o;
        return Objects.equals(box, that.box)
                && Objects.equals(check, that.check)
                && Objects.equals(message, that.message)
                && Objects.equals(rule, that.rule)
                && Objects.equals(selector, that.selector)
                && Objects.equals(width, that.width)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(box, check, message, rule, selector, width, additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignFinding{"
                + "box="
                + box
                + ", check="
                + check
                + ", message="
                + message
                + ", rule="
                + rule
                + ", selector="
                + selector
                + ", width="
                + width
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignFinding}. */
    public static final class Builder {
        private JsonField<FindingBox> box = JsonField.missing();
        private String check;
        private String message;
        private JsonField<String> rule = JsonField.missing();
        private JsonField<String> selector = JsonField.missing();
        private Integer width;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code box} property.
         *
         * @param box the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder box(FindingBox box) {
            this.box = JsonField.ofNullable(box);
            return this;
        }

        /**
         * The {@code check} property.
         *
         * @param check the value
         * @return this builder
         */
        public Builder check(String check) {
            this.check = check;
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rule(String rule) {
            this.rule = JsonField.ofNullable(rule);
            return this;
        }

        /**
         * The {@code selector} property.
         *
         * @param selector the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder selector(String selector) {
            this.selector = JsonField.ofNullable(selector);
            return this;
        }

        /**
         * The {@code width} property.
         *
         * @param width the value
         * @return this builder
         */
        public Builder width(Integer width) {
            this.width = width;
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
         * The {@code DesignFinding}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignFinding build() {
            Utils.checkRequired(check, "check");
            Utils.checkRequired(message, "message");
            Utils.checkRequired(width, "width");
            return new DesignFinding(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignFinding}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignFinding fromJson(String json) {
        return Utils.parse(json, DesignFinding.class);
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
