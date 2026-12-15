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
 * A resource a choice would need, as the reader names it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChoiceNeed {
    @JsonProperty("kind")
    private YggResourceKind kind;

    @JsonProperty("purpose")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> purpose = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChoiceNeed() {}

    private ChoiceNeed(Builder builder) {
        this.kind = builder.kind;
        this.purpose = builder.purpose;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChoiceNeed}.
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
        builder.purpose = purpose;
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
     * For a <code>model</code>: what it is for (<code>chat</code>, <code>embeddings</code>, <code>
     * ocr</code>, <code>vision</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> purpose() {
        return purpose.asOptional();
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
        ChoiceNeed that = (ChoiceNeed) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, purpose, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChoiceNeed{"
                + "kind="
                + kind
                + ", purpose="
                + purpose
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChoiceNeed}. */
    public static final class Builder {
        private YggResourceKind kind;
        private JsonField<String> purpose = JsonField.missing();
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
         * For a <code>model</code>: what it is for (<code>chat</code>, <code>embeddings</code>,
         * <code>ocr</code>, <code>vision</code>).
         *
         * @param purpose the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purpose(String purpose) {
            this.purpose = JsonField.ofNullable(purpose);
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
         * The {@code ChoiceNeed}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChoiceNeed build() {
            Utils.checkRequired(kind, "kind");
            return new ChoiceNeed(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChoiceNeed}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChoiceNeed fromJson(String json) {
        return Utils.parse(json, ChoiceNeed.class);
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
