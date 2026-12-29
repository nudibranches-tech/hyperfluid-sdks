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
 * <code>timestamp_ms</code> is required for <code>timestamp</code>, <code>offset</code> for <code>
 * offset</code>; the other kinds take neither.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaOffsetTarget {
    @JsonProperty("kind")
    private KafkaOffsetTargetKind kind;

    @JsonProperty("offset")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> offset = JsonField.missing();

    @JsonProperty("timestamp_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> timestampMs = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaOffsetTarget() {}

    private KafkaOffsetTarget(Builder builder) {
        this.kind = builder.kind;
        this.offset = builder.offset;
        this.timestampMs = builder.timestampMs;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaOffsetTarget}.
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
        builder.offset = offset;
        builder.timestampMs = timestampMs;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public KafkaOffsetTargetKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code offset} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> offset() {
        return offset.asOptional();
    }

    /**
     * The {@code timestamp_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> timestampMs() {
        return timestampMs.asOptional();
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
        KafkaOffsetTarget that = (KafkaOffsetTarget) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(offset, that.offset)
                && Objects.equals(timestampMs, that.timestampMs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, offset, timestampMs, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaOffsetTarget{"
                + "kind="
                + kind
                + ", offset="
                + offset
                + ", timestampMs="
                + timestampMs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaOffsetTarget}. */
    public static final class Builder {
        private KafkaOffsetTargetKind kind;
        private JsonField<Long> offset = JsonField.missing();
        private JsonField<Long> timestampMs = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(KafkaOffsetTargetKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code offset} property.
         *
         * @param offset the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offset(Long offset) {
            this.offset = JsonField.ofNullable(offset);
            return this;
        }

        /**
         * The {@code timestamp_ms} property.
         *
         * @param timestampMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder timestampMs(Long timestampMs) {
            this.timestampMs = JsonField.ofNullable(timestampMs);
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
         * The {@code KafkaOffsetTarget}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaOffsetTarget build() {
            Utils.checkRequired(kind, "kind");
            return new KafkaOffsetTarget(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaOffsetTarget}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaOffsetTarget fromJson(String json) {
        return Utils.parse(json, KafkaOffsetTarget.class);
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
