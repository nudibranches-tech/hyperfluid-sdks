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
public final class KafkaTopicConfigsResponse {
    @JsonProperty("configs")
    private List<KafkaConfigEntry> configs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaTopicConfigsResponse() {}

    private KafkaTopicConfigsResponse(Builder builder) {
        this.configs = Utils.copyList(builder.configs);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaTopicConfigsResponse}.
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
        builder.configs = Utils.mutableList(configs);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code configs} property.
     *
     * @return the value, never null
     */
    public List<KafkaConfigEntry> configs() {
        return Utils.required(configs, "configs");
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
        KafkaTopicConfigsResponse that = (KafkaTopicConfigsResponse) o;
        return Objects.equals(configs, that.configs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(configs, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaTopicConfigsResponse{"
                + "configs="
                + configs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaTopicConfigsResponse}. */
    public static final class Builder {
        private List<KafkaConfigEntry> configs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code configs} property.
         *
         * @param configs the value
         * @return this builder
         */
        public Builder configs(List<KafkaConfigEntry> configs) {
            this.configs = Utils.mutableList(configs);
            return this;
        }

        /**
         * Adds an item to {@code configs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConfigsItem(KafkaConfigEntry item) {
            if (this.configs == null) {
                this.configs = new ArrayList<>();
            }
            this.configs.add(item);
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
         * The {@code KafkaTopicConfigsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaTopicConfigsResponse build() {
            Utils.checkRequired(configs, "configs");
            return new KafkaTopicConfigsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaTopicConfigsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaTopicConfigsResponse fromJson(String json) {
        return Utils.parse(json, KafkaTopicConfigsResponse.class);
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
