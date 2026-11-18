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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Which parts of a logs answer were computed (ADR-0064 §4.1). A part that is <code>skipped</code>,
 * <code>failed</code>, <code>timeout</code> or <code>busy</code> is empty on purpose: the status is
 * what tells "nothing matched" from "not answered".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogsPartsDto {
    @JsonProperty("entries")
    private PartStatus entries;

    @JsonProperty("histogram")
    private PartStatus histogram;

    @JsonProperty("sources")
    private PartStatus sources;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogsPartsDto() {}

    private LogsPartsDto(Builder builder) {
        this.entries = builder.entries;
        this.histogram = builder.histogram;
        this.sources = builder.sources;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogsPartsDto}.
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
        builder.entries = entries;
        builder.histogram = histogram;
        builder.sources = sources;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code entries} property.
     *
     * @return the value, never null
     */
    public PartStatus entries() {
        return Utils.required(entries, "entries");
    }

    /**
     * The {@code histogram} property.
     *
     * @return the value, never null
     */
    public PartStatus histogram() {
        return Utils.required(histogram, "histogram");
    }

    /**
     * The {@code sources} property.
     *
     * @return the value, never null
     */
    public PartStatus sources() {
        return Utils.required(sources, "sources");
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
        LogsPartsDto that = (LogsPartsDto) o;
        return Objects.equals(entries, that.entries)
                && Objects.equals(histogram, that.histogram)
                && Objects.equals(sources, that.sources)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entries, histogram, sources, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogsPartsDto{"
                + "entries="
                + entries
                + ", histogram="
                + histogram
                + ", sources="
                + sources
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogsPartsDto}. */
    public static final class Builder {
        private PartStatus entries;
        private PartStatus histogram;
        private PartStatus sources;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code entries} property.
         *
         * @param entries the value
         * @return this builder
         */
        public Builder entries(PartStatus entries) {
            this.entries = entries;
            return this;
        }

        /**
         * The {@code histogram} property.
         *
         * @param histogram the value
         * @return this builder
         */
        public Builder histogram(PartStatus histogram) {
            this.histogram = histogram;
            return this;
        }

        /**
         * The {@code sources} property.
         *
         * @param sources the value
         * @return this builder
         */
        public Builder sources(PartStatus sources) {
            this.sources = sources;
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
         * The {@code LogsPartsDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogsPartsDto build() {
            Utils.checkRequired(entries, "entries");
            Utils.checkRequired(histogram, "histogram");
            Utils.checkRequired(sources, "sources");
            return new LogsPartsDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogsPartsDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogsPartsDto fromJson(String json) {
        return Utils.parse(json, LogsPartsDto.class);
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
