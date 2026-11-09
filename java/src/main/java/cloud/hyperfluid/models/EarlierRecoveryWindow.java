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
 * What an archive a database wrote before its current one can restore, kept until <code>expires_at
 * </code> (ADR-0047 D8).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EarlierRecoveryWindow {
    @JsonProperty("end")
    private OffsetDateTime end;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("start")
    private OffsetDateTime start;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EarlierRecoveryWindow() {}

    private EarlierRecoveryWindow(Builder builder) {
        this.end = builder.end;
        this.expiresAt = builder.expiresAt;
        this.start = builder.start;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EarlierRecoveryWindow}.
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
        builder.end = end;
        builder.expiresAt = expiresAt;
        builder.start = start;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code end} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime end() {
        return Utils.required(end, "end");
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime expiresAt() {
        return Utils.required(expiresAt, "expires_at");
    }

    /**
     * The {@code start} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime start() {
        return Utils.required(start, "start");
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
        EarlierRecoveryWindow that = (EarlierRecoveryWindow) o;
        return Objects.equals(end, that.end)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(start, that.start)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(end, expiresAt, start, additionalProperties);
    }

    @Override
    public String toString() {
        return "EarlierRecoveryWindow{"
                + "end="
                + end
                + ", expiresAt="
                + expiresAt
                + ", start="
                + start
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EarlierRecoveryWindow}. */
    public static final class Builder {
        private OffsetDateTime end;
        private OffsetDateTime expiresAt;
        private OffsetDateTime start;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code end} property.
         *
         * @param end the value
         * @return this builder
         */
        public Builder end(OffsetDateTime end) {
            this.end = end;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * The {@code start} property.
         *
         * @param start the value
         * @return this builder
         */
        public Builder start(OffsetDateTime start) {
            this.start = start;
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
         * The {@code EarlierRecoveryWindow}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EarlierRecoveryWindow build() {
            Utils.checkRequired(end, "end");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(start, "start");
            return new EarlierRecoveryWindow(this);
        }
    }

    /**
     * Parse {@code json} as {@code EarlierRecoveryWindow}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EarlierRecoveryWindow fromJson(String json) {
        return Utils.parse(json, EarlierRecoveryWindow.class);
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
