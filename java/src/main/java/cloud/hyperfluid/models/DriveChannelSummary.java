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
 * Shared folder part of the summary.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DriveChannelSummary {
    @JsonProperty("read")
    private ChannelState read;

    @JsonProperty("write")
    private ChannelState write;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DriveChannelSummary() {}

    private DriveChannelSummary(Builder builder) {
        this.read = builder.read;
        this.write = builder.write;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DriveChannelSummary}.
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
        builder.read = read;
        builder.write = write;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code read} property.
     *
     * @return the value, never null
     */
    public ChannelState read() {
        return Utils.required(read, "read");
    }

    /**
     * The {@code write} property.
     *
     * @return the value, never null
     */
    public ChannelState write() {
        return Utils.required(write, "write");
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
        DriveChannelSummary that = (DriveChannelSummary) o;
        return Objects.equals(read, that.read)
                && Objects.equals(write, that.write)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(read, write, additionalProperties);
    }

    @Override
    public String toString() {
        return "DriveChannelSummary{"
                + "read="
                + read
                + ", write="
                + write
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DriveChannelSummary}. */
    public static final class Builder {
        private ChannelState read;
        private ChannelState write;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code read} property.
         *
         * @param read the value
         * @return this builder
         */
        public Builder read(ChannelState read) {
            this.read = read;
            return this;
        }

        /**
         * The {@code write} property.
         *
         * @param write the value
         * @return this builder
         */
        public Builder write(ChannelState write) {
            this.write = write;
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
         * The {@code DriveChannelSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DriveChannelSummary build() {
            Utils.checkRequired(read, "read");
            Utils.checkRequired(write, "write");
            return new DriveChannelSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code DriveChannelSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DriveChannelSummary fromJson(String json) {
        return Utils.parse(json, DriveChannelSummary.class);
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
