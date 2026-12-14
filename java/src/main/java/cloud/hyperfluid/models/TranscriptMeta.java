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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What <code>RunView.transcript</code> says of the kept transcript, without its parts.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TranscriptMeta {
    @JsonProperty("bytes")
    private Integer bytes;

    @JsonProperty("complete")
    private Boolean complete;

    @JsonProperty("kept_at")
    private OffsetDateTime keptAt;

    @JsonProperty("parts")
    private Integer parts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TranscriptMeta() {}

    private TranscriptMeta(Builder builder) {
        this.bytes = builder.bytes;
        this.complete = builder.complete;
        this.keptAt = builder.keptAt;
        this.parts = builder.parts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TranscriptMeta}.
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
        builder.bytes = bytes;
        builder.complete = complete;
        builder.keptAt = keptAt;
        builder.parts = parts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bytes} property.
     *
     * @return the value, never null
     */
    public Integer bytes() {
        return Utils.required(bytes, "bytes");
    }

    /**
     * The {@code complete} property.
     *
     * @return the value, never null
     */
    public Boolean complete() {
        return Utils.required(complete, "complete");
    }

    /**
     * The {@code kept_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime keptAt() {
        return Utils.required(keptAt, "kept_at");
    }

    /**
     * The {@code parts} property.
     *
     * @return the value, never null
     */
    public Integer parts() {
        return Utils.required(parts, "parts");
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
        TranscriptMeta that = (TranscriptMeta) o;
        return Objects.equals(bytes, that.bytes)
                && Objects.equals(complete, that.complete)
                && Objects.equals(keptAt, that.keptAt)
                && Objects.equals(parts, that.parts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bytes, complete, keptAt, parts, additionalProperties);
    }

    @Override
    public String toString() {
        return "TranscriptMeta{"
                + "bytes="
                + bytes
                + ", complete="
                + complete
                + ", keptAt="
                + keptAt
                + ", parts="
                + parts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TranscriptMeta}. */
    public static final class Builder {
        private Integer bytes;
        private Boolean complete;
        private OffsetDateTime keptAt;
        private Integer parts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bytes} property.
         *
         * @param bytes the value
         * @return this builder
         */
        public Builder bytes(Integer bytes) {
            this.bytes = bytes;
            return this;
        }

        /**
         * The {@code complete} property.
         *
         * @param complete the value
         * @return this builder
         */
        public Builder complete(Boolean complete) {
            this.complete = complete;
            return this;
        }

        /**
         * The {@code kept_at} property.
         *
         * @param keptAt the value
         * @return this builder
         */
        public Builder keptAt(OffsetDateTime keptAt) {
            this.keptAt = keptAt;
            return this;
        }

        /**
         * The {@code parts} property.
         *
         * @param parts the value
         * @return this builder
         */
        public Builder parts(Integer parts) {
            this.parts = parts;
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
         * The {@code TranscriptMeta}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TranscriptMeta build() {
            Utils.checkRequired(bytes, "bytes");
            Utils.checkRequired(complete, "complete");
            Utils.checkRequired(keptAt, "kept_at");
            Utils.checkRequired(parts, "parts");
            return new TranscriptMeta(this);
        }
    }

    /**
     * Parse {@code json} as {@code TranscriptMeta}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TranscriptMeta fromJson(String json) {
        return Utils.parse(json, TranscriptMeta.class);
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
