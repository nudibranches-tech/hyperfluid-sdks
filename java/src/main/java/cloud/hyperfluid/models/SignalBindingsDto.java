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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SignalBindingsDto {
    @JsonProperty("channel_ids")
    private List<UUID> channelIds;

    @JsonProperty("signal")
    private String signal;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SignalBindingsDto() {}

    private SignalBindingsDto(Builder builder) {
        this.channelIds = Utils.copyList(builder.channelIds);
        this.signal = builder.signal;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SignalBindingsDto}.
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
        builder.channelIds = Utils.mutableList(channelIds);
        builder.signal = signal;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code channel_ids} property.
     *
     * @return the value, never null
     */
    public List<UUID> channelIds() {
        return Utils.required(channelIds, "channel_ids");
    }

    /**
     * The {@code signal} property.
     *
     * @return the value, never null
     */
    public String signal() {
        return Utils.required(signal, "signal");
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
        SignalBindingsDto that = (SignalBindingsDto) o;
        return Objects.equals(channelIds, that.channelIds)
                && Objects.equals(signal, that.signal)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(channelIds, signal, additionalProperties);
    }

    @Override
    public String toString() {
        return "SignalBindingsDto{"
                + "channelIds="
                + channelIds
                + ", signal="
                + signal
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SignalBindingsDto}. */
    public static final class Builder {
        private List<UUID> channelIds;
        private String signal;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code channel_ids} property.
         *
         * @param channelIds the value
         * @return this builder
         */
        public Builder channelIds(List<UUID> channelIds) {
            this.channelIds = Utils.mutableList(channelIds);
            return this;
        }

        /**
         * Adds an item to {@code channel_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChannelIdsItem(UUID item) {
            if (this.channelIds == null) {
                this.channelIds = new ArrayList<>();
            }
            this.channelIds.add(item);
            return this;
        }

        /**
         * The {@code signal} property.
         *
         * @param signal the value
         * @return this builder
         */
        public Builder signal(String signal) {
            this.signal = signal;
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
         * The {@code SignalBindingsDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SignalBindingsDto build() {
            Utils.checkRequired(channelIds, "channel_ids");
            Utils.checkRequired(signal, "signal");
            return new SignalBindingsDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code SignalBindingsDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SignalBindingsDto fromJson(String json) {
        return Utils.parse(json, SignalBindingsDto.class);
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
