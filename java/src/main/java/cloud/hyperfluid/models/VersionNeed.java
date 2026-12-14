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
 * Something a version needs from the platform, in everyday words.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VersionNeed {
    @JsonProperty("kind")
    private YggResourceKind kind;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("purpose")
    private String purpose;

    @JsonProperty("why")
    private String why;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VersionNeed() {}

    private VersionNeed(Builder builder) {
        this.kind = builder.kind;
        this.model = builder.model;
        this.purpose = builder.purpose;
        this.why = builder.why;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VersionNeed}.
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
        builder.model = model;
        builder.purpose = purpose;
        builder.why = why;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public YggResourceKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * What a model is for: <code>chat</code>, <code>embeddings</code>, <code>ocr</code> or <code>
     * vision</code> (<code>chat</code> when absent). Only for a model.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * What it is, as the person reads it ("A database for the team").
     *
     * @return the value, never null
     */
    public String purpose() {
        return Utils.required(purpose, "purpose");
    }

    /**
     * Why the version needs it, in one short sentence.
     *
     * @return the value, empty when unset
     */
    public Optional<String> why() {
        return Optional.ofNullable(why);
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
        VersionNeed that = (VersionNeed) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(model, that.model)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(why, that.why)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, model, purpose, why, additionalProperties);
    }

    @Override
    public String toString() {
        return "VersionNeed{"
                + "kind="
                + kind
                + ", model="
                + model
                + ", purpose="
                + purpose
                + ", why="
                + why
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VersionNeed}. */
    public static final class Builder {
        private YggResourceKind kind;
        private JsonField<String> model = JsonField.missing();
        private String purpose;
        private String why;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(YggResourceKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * What a model is for: <code>chat</code>, <code>embeddings</code>, <code>ocr</code> or
         * <code>vision</code> (<code>chat</code> when absent). Only for a model.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * What it is, as the person reads it ("A database for the team").
         *
         * @param purpose the value
         * @return this builder
         */
        public Builder purpose(String purpose) {
            this.purpose = purpose;
            return this;
        }

        /**
         * Why the version needs it, in one short sentence.
         *
         * @param why the value
         * @return this builder
         */
        public Builder why(String why) {
            this.why = why;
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
         * The {@code VersionNeed}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VersionNeed build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(purpose, "purpose");
            return new VersionNeed(this);
        }
    }

    /**
     * Parse {@code json} as {@code VersionNeed}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VersionNeed fromJson(String json) {
        return Utils.parse(json, VersionNeed.class);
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
