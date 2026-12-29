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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeCommandOutput {
    @JsonProperty("cursor")
    private Long cursor;

    @JsonProperty("output")
    private String output;

    @JsonProperty("skipped")
    private Boolean skipped;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeCommandOutput() {}

    private CodeCommandOutput(Builder builder) {
        this.cursor = builder.cursor;
        this.output = builder.output;
        this.skipped = builder.skipped;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeCommandOutput}.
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
        builder.cursor = cursor;
        builder.output = output;
        builder.skipped = skipped;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Where the next read starts.
     *
     * @return the value, never null
     */
    public Long cursor() {
        return Utils.required(cursor, "cursor");
    }

    /**
     * What the command printed, standard output and errors together.
     *
     * @return the value, never null
     */
    public String output() {
        return Utils.required(output, "output");
    }

    /**
     * More was printed than one read returns: <code>output</code> is its last 64 KiB, and does not
     * follow the previous read.
     *
     * @return the value, never null
     */
    public Boolean skipped() {
        return Utils.required(skipped, "skipped");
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
        CodeCommandOutput that = (CodeCommandOutput) o;
        return Objects.equals(cursor, that.cursor)
                && Objects.equals(output, that.output)
                && Objects.equals(skipped, that.skipped)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cursor, output, skipped, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeCommandOutput{"
                + "cursor="
                + cursor
                + ", output="
                + output
                + ", skipped="
                + skipped
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeCommandOutput}. */
    public static final class Builder {
        private Long cursor;
        private String output;
        private Boolean skipped;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Where the next read starts.
         *
         * @param cursor the value
         * @return this builder
         */
        public Builder cursor(Long cursor) {
            this.cursor = cursor;
            return this;
        }

        /**
         * What the command printed, standard output and errors together.
         *
         * @param output the value
         * @return this builder
         */
        public Builder output(String output) {
            this.output = output;
            return this;
        }

        /**
         * More was printed than one read returns: <code>output</code> is its last 64 KiB, and does
         * not follow the previous read.
         *
         * @param skipped the value
         * @return this builder
         */
        public Builder skipped(Boolean skipped) {
            this.skipped = skipped;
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
         * The {@code CodeCommandOutput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeCommandOutput build() {
            Utils.checkRequired(cursor, "cursor");
            Utils.checkRequired(output, "output");
            Utils.checkRequired(skipped, "skipped");
            return new CodeCommandOutput(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeCommandOutput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeCommandOutput fromJson(String json) {
        return Utils.parse(json, CodeCommandOutput.class);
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
