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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaMessagesPage {
    @JsonProperty("messages")
    private List<KafkaMessage> messages;

    @JsonProperty("next_offsets")
    private Map<String, Long> nextOffsets;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaMessagesPage() {}

    private KafkaMessagesPage(Builder builder) {
        this.messages = Utils.copyList(builder.messages);
        this.nextOffsets = Utils.copyMap(builder.nextOffsets);
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaMessagesPage}.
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
        builder.messages = Utils.mutableList(messages);
        builder.nextOffsets = Utils.mutableMap(nextOffsets);
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code messages} property.
     *
     * @return the value, never null
     */
    public List<KafkaMessage> messages() {
        return Utils.required(messages, "messages");
    }

    /**
     * Per partition read: where the next read starts.
     *
     * @return the value, never null
     */
    public Map<String, Long> nextOffsets() {
        return Utils.required(nextOffsets, "next_offsets");
    }

    /**
     * A cap or the 10 s read timeout stopped the read before the partitions were exhausted.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        KafkaMessagesPage that = (KafkaMessagesPage) o;
        return Objects.equals(messages, that.messages)
                && Objects.equals(nextOffsets, that.nextOffsets)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(messages, nextOffsets, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaMessagesPage{"
                + "messages="
                + messages
                + ", nextOffsets="
                + nextOffsets
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaMessagesPage}. */
    public static final class Builder {
        private List<KafkaMessage> messages;
        private Map<String, Long> nextOffsets;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code messages} property.
         *
         * @param messages the value
         * @return this builder
         */
        public Builder messages(List<KafkaMessage> messages) {
            this.messages = Utils.mutableList(messages);
            return this;
        }

        /**
         * Adds an item to {@code messages}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMessagesItem(KafkaMessage item) {
            if (this.messages == null) {
                this.messages = new ArrayList<>();
            }
            this.messages.add(item);
            return this;
        }

        /**
         * Per partition read: where the next read starts.
         *
         * @param nextOffsets the value
         * @return this builder
         */
        public Builder nextOffsets(Map<String, Long> nextOffsets) {
            this.nextOffsets = Utils.mutableMap(nextOffsets);
            return this;
        }

        /**
         * Puts an entry in {@code next_offsets}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putNextOffsetsItem(String key, Long item) {
            if (this.nextOffsets == null) {
                this.nextOffsets = new LinkedHashMap<>();
            }
            this.nextOffsets.put(key, item);
            return this;
        }

        /**
         * A cap or the 10 s read timeout stopped the read before the partitions were exhausted.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code KafkaMessagesPage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaMessagesPage build() {
            Utils.checkRequired(messages, "messages");
            Utils.checkRequired(nextOffsets, "next_offsets");
            Utils.checkRequired(truncated, "truncated");
            return new KafkaMessagesPage(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaMessagesPage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaMessagesPage fromJson(String json) {
        return Utils.parse(json, KafkaMessagesPage.class);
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
