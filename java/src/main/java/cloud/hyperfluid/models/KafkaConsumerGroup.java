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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaConsumerGroup {
    @JsonProperty("group_id")
    private String groupId;

    @JsonProperty("members")
    private Integer members;

    @JsonProperty("state")
    private String state;

    @JsonProperty("topics")
    private List<String> topics;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaConsumerGroup() {}

    private KafkaConsumerGroup(Builder builder) {
        this.groupId = builder.groupId;
        this.members = builder.members;
        this.state = builder.state;
        this.topics = Utils.copyList(builder.topics);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaConsumerGroup}.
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
        builder.groupId = groupId;
        builder.members = members;
        builder.state = state;
        builder.topics = Utils.mutableList(topics);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code group_id} property.
     *
     * @return the value, never null
     */
    public String groupId() {
        return Utils.required(groupId, "group_id");
    }

    /**
     * The {@code members} property.
     *
     * @return the value, never null
     */
    public Integer members() {
        return Utils.required(members, "members");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code topics} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> topics() {
        return Optional.ofNullable(topics);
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
        KafkaConsumerGroup that = (KafkaConsumerGroup) o;
        return Objects.equals(groupId, that.groupId)
                && Objects.equals(members, that.members)
                && Objects.equals(state, that.state)
                && Objects.equals(topics, that.topics)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupId, members, state, topics, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaConsumerGroup{"
                + "groupId="
                + groupId
                + ", members="
                + members
                + ", state="
                + state
                + ", topics="
                + topics
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaConsumerGroup}. */
    public static final class Builder {
        private String groupId;
        private Integer members;
        private String state;
        private List<String> topics;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code group_id} property.
         *
         * @param groupId the value
         * @return this builder
         */
        public Builder groupId(String groupId) {
            this.groupId = groupId;
            return this;
        }

        /**
         * The {@code members} property.
         *
         * @param members the value
         * @return this builder
         */
        public Builder members(Integer members) {
            this.members = members;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code topics} property.
         *
         * @param topics the value
         * @return this builder
         */
        public Builder topics(List<String> topics) {
            this.topics = Utils.mutableList(topics);
            return this;
        }

        /**
         * Adds an item to {@code topics}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTopicsItem(String item) {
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
         * The {@code KafkaConsumerGroup}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaConsumerGroup build() {
            Utils.checkRequired(groupId, "group_id");
            Utils.checkRequired(members, "members");
            Utils.checkRequired(state, "state");
            return new KafkaConsumerGroup(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaConsumerGroup}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaConsumerGroup fromJson(String json) {
        return Utils.parse(json, KafkaConsumerGroup.class);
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
