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
 * Sound part of the summary.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AudioChannelSummary {
    @JsonProperty("in")
    private ChannelState in;

    @JsonProperty("out")
    private ChannelState out;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AudioChannelSummary() {}

    private AudioChannelSummary(Builder builder) {
        this.in = builder.in;
        this.out = builder.out;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AudioChannelSummary}.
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
        builder.in = in;
        builder.out = out;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code in} property.
     *
     * @return the value, never null
     */
    public ChannelState in() {
        return Utils.required(in, "in");
    }

    /**
     * The {@code out} property.
     *
     * @return the value, never null
     */
    public ChannelState out() {
        return Utils.required(out, "out");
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
        AudioChannelSummary that = (AudioChannelSummary) o;
        return Objects.equals(in, that.in)
                && Objects.equals(out, that.out)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(in, out, additionalProperties);
    }

    @Override
    public String toString() {
        return "AudioChannelSummary{"
                + "in="
                + in
                + ", out="
                + out
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AudioChannelSummary}. */
    public static final class Builder {
        private ChannelState in;
        private ChannelState out;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code in} property.
         *
         * @param in the value
         * @return this builder
         */
        public Builder in(ChannelState in) {
            this.in = in;
            return this;
        }

        /**
         * The {@code out} property.
         *
         * @param out the value
         * @return this builder
         */
        public Builder out(ChannelState out) {
            this.out = out;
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
         * The {@code AudioChannelSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AudioChannelSummary build() {
            Utils.checkRequired(in, "in");
            Utils.checkRequired(out, "out");
            return new AudioChannelSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code AudioChannelSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AudioChannelSummary fromJson(String json) {
        return Utils.parse(json, AudioChannelSummary.class);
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
