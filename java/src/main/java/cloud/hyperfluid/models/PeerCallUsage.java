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
 * What a call used, and how that is known.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PeerCallUsage {
    @JsonProperty("cached_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> cachedTokens = JsonField.missing();

    @JsonProperty("completion_tokens")
    private Long completionTokens;

    @JsonProperty("counted")
    private String counted;

    @JsonProperty("prompt_tokens")
    private Long promptTokens;

    @JsonProperty("quantity")
    private Long quantity;

    @JsonProperty("unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unit = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PeerCallUsage() {}

    private PeerCallUsage(Builder builder) {
        this.cachedTokens = builder.cachedTokens;
        this.completionTokens = builder.completionTokens;
        this.counted = builder.counted;
        this.promptTokens = builder.promptTokens;
        this.quantity = builder.quantity;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PeerCallUsage}.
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
        builder.cachedTokens = cachedTokens;
        builder.completionTokens = completionTokens;
        builder.counted = counted;
        builder.promptTokens = promptTokens;
        builder.quantity = quantity;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cached_tokens} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> cachedTokens() {
        return cachedTokens.asOptional();
    }

    /**
     * The {@code completion_tokens} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> completionTokens() {
        return Optional.ofNullable(completionTokens);
    }

    /**
     * <code>reported</code> by the engine, <code>estimated</code>, <code>interrupted</code>, <code>
     * abandoned</code>, <code>not_metered</code> or <code>unanswered</code>.
     *
     * @return the value, never null
     */
    public String counted() {
        return Utils.required(counted, "counted");
    }

    /**
     * The {@code prompt_tokens} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> promptTokens() {
        return Optional.ofNullable(promptTokens);
    }

    /**
     * The {@code quantity} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> quantity() {
        return Optional.ofNullable(quantity);
    }

    /**
     * <code>documents</code>, <code>characters</code>, <code>images</code> or <code>audio_seconds
     * </code>, for a call that is not counted in tokens.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unit() {
        return unit.asOptional();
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
        PeerCallUsage that = (PeerCallUsage) o;
        return Objects.equals(cachedTokens, that.cachedTokens)
                && Objects.equals(completionTokens, that.completionTokens)
                && Objects.equals(counted, that.counted)
                && Objects.equals(promptTokens, that.promptTokens)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cachedTokens,
                completionTokens,
                counted,
                promptTokens,
                quantity,
                unit,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PeerCallUsage{"
                + "cachedTokens="
                + cachedTokens
                + ", completionTokens="
                + completionTokens
                + ", counted="
                + counted
                + ", promptTokens="
                + promptTokens
                + ", quantity="
                + quantity
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PeerCallUsage}. */
    public static final class Builder {
        private JsonField<Long> cachedTokens = JsonField.missing();
        private Long completionTokens;
        private String counted;
        private Long promptTokens;
        private Long quantity;
        private JsonField<String> unit = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cached_tokens} property.
         *
         * @param cachedTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cachedTokens(Long cachedTokens) {
            this.cachedTokens = JsonField.ofNullable(cachedTokens);
            return this;
        }

        /**
         * The {@code completion_tokens} property.
         *
         * @param completionTokens the value
         * @return this builder
         */
        public Builder completionTokens(Long completionTokens) {
            this.completionTokens = completionTokens;
            return this;
        }

        /**
         * <code>reported</code> by the engine, <code>estimated</code>, <code>interrupted</code>,
         * <code>abandoned</code>, <code>not_metered</code> or <code>unanswered</code>.
         *
         * @param counted the value
         * @return this builder
         */
        public Builder counted(String counted) {
            this.counted = counted;
            return this;
        }

        /**
         * The {@code prompt_tokens} property.
         *
         * @param promptTokens the value
         * @return this builder
         */
        public Builder promptTokens(Long promptTokens) {
            this.promptTokens = promptTokens;
            return this;
        }

        /**
         * The {@code quantity} property.
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(Long quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * <code>documents</code>, <code>characters</code>, <code>images</code> or <code>
         * audio_seconds</code>, for a call that is not counted in tokens.
         *
         * @param unit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = JsonField.ofNullable(unit);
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
         * The {@code PeerCallUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PeerCallUsage build() {
            Utils.checkRequired(counted, "counted");
            return new PeerCallUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code PeerCallUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PeerCallUsage fromJson(String json) {
        return Utils.parse(json, PeerCallUsage.class);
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
