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
public final class ResetKafkaConsumerGroupOffsetsRequest {
    @JsonProperty("dry_run")
    private Boolean dryRun;

    @JsonProperty("target")
    private KafkaOffsetTarget target;

    @JsonProperty("topics")
    private List<KafkaOffsetResetTopic> topics;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResetKafkaConsumerGroupOffsetsRequest() {}

    private ResetKafkaConsumerGroupOffsetsRequest(Builder builder) {
        this.dryRun = builder.dryRun;
        this.target = builder.target;
        this.topics = Utils.copyList(builder.topics);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResetKafkaConsumerGroupOffsetsRequest}.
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
        builder.dryRun = dryRun;
        builder.target = target;
        builder.topics = Utils.mutableList(topics);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Required: a reset the caller forgot to flag is never run by default.
     *
     * @return the value, never null
     */
    public Boolean dryRun() {
        return Utils.required(dryRun, "dry_run");
    }

    /**
     * The {@code target} property.
     *
     * @return the value, never null
     */
    public KafkaOffsetTarget target() {
        return Utils.required(target, "target");
    }

    /**
     * The {@code topics} property.
     *
     * @return the value, never null
     */
    public List<KafkaOffsetResetTopic> topics() {
        return Utils.required(topics, "topics");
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
        ResetKafkaConsumerGroupOffsetsRequest that = (ResetKafkaConsumerGroupOffsetsRequest) o;
        return Objects.equals(dryRun, that.dryRun)
                && Objects.equals(target, that.target)
                && Objects.equals(topics, that.topics)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dryRun, target, topics, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResetKafkaConsumerGroupOffsetsRequest{"
                + "dryRun="
                + dryRun
                + ", target="
                + target
                + ", topics="
                + topics
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResetKafkaConsumerGroupOffsetsRequest}. */
    public static final class Builder {
        private Boolean dryRun;
        private KafkaOffsetTarget target;
        private List<KafkaOffsetResetTopic> topics;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Required: a reset the caller forgot to flag is never run by default.
         *
         * @param dryRun the value
         * @return this builder
         */
        public Builder dryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }

        /**
         * The {@code target} property.
         *
         * @param target the value
         * @return this builder
         */
        public Builder target(KafkaOffsetTarget target) {
            this.target = target;
            return this;
        }

        /**
         * The {@code topics} property.
         *
         * @param topics the value
         * @return this builder
         */
        public Builder topics(List<KafkaOffsetResetTopic> topics) {
            this.topics = Utils.mutableList(topics);
            return this;
        }

        /**
         * Adds an item to {@code topics}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTopicsItem(KafkaOffsetResetTopic item) {
            if (this.topics == null) {
                this.topics = new ArrayList<>();
            }
            this.topics.add(item);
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
         * The {@code ResetKafkaConsumerGroupOffsetsRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResetKafkaConsumerGroupOffsetsRequest build() {
            Utils.checkRequired(dryRun, "dry_run");
            Utils.checkRequired(target, "target");
            Utils.checkRequired(topics, "topics");
            return new ResetKafkaConsumerGroupOffsetsRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResetKafkaConsumerGroupOffsetsRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResetKafkaConsumerGroupOffsetsRequest fromJson(String json) {
        return Utils.parse(json, ResetKafkaConsumerGroupOffsetsRequest.class);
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
