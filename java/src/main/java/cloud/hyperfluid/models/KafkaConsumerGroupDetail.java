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
public final class KafkaConsumerGroupDetail {
    @JsonProperty("group_id")
    private String groupId;

    @JsonProperty("members")
    private List<KafkaConsumerGroupMember> members;

    @JsonProperty("offsets")
    private List<KafkaConsumerGroupOffset> offsets;

    @JsonProperty("protocol")
    private String protocol;

    @JsonProperty("state")
    private String state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaConsumerGroupDetail() {}

    private KafkaConsumerGroupDetail(Builder builder) {
        this.groupId = builder.groupId;
        this.members = Utils.copyList(builder.members);
        this.offsets = Utils.copyList(builder.offsets);
        this.protocol = builder.protocol;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaConsumerGroupDetail}.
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
        builder.members = Utils.mutableList(members);
        builder.offsets = Utils.mutableList(offsets);
        builder.protocol = protocol;
        builder.state = state;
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
    public List<KafkaConsumerGroupMember> members() {
        return Utils.required(members, "members");
    }

    /**
     * The {@code offsets} property.
     *
     * @return the value, never null
     */
    public List<KafkaConsumerGroupOffset> offsets() {
        return Utils.required(offsets, "offsets");
    }

    /**
     * The {@code protocol} property.
     *
     * @return the value, never null
     */
    public String protocol() {
        return Utils.required(protocol, "protocol");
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
        KafkaConsumerGroupDetail that = (KafkaConsumerGroupDetail) o;
        return Objects.equals(groupId, that.groupId)
                && Objects.equals(members, that.members)
                && Objects.equals(offsets, that.offsets)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupId, members, offsets, protocol, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaConsumerGroupDetail{"
                + "groupId="
                + groupId
                + ", members="
                + members
                + ", offsets="
                + offsets
                + ", protocol="
                + protocol
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaConsumerGroupDetail}. */
    public static final class Builder {
        private String groupId;
        private List<KafkaConsumerGroupMember> members;
        private List<KafkaConsumerGroupOffset> offsets;
        private String protocol;
        private String state;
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
        public Builder members(List<KafkaConsumerGroupMember> members) {
            this.members = Utils.mutableList(members);
            return this;
        }

        /**
         * Adds an item to {@code members}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMembersItem(KafkaConsumerGroupMember item) {
            if (this.members == null) {
                this.members = new ArrayList<>();
            }
            this.members.add(item);
            return this;
        }

        /**
         * The {@code offsets} property.
         *
         * @param offsets the value
         * @return this builder
         */
        public Builder offsets(List<KafkaConsumerGroupOffset> offsets) {
            this.offsets = Utils.mutableList(offsets);
            return this;
        }

        /**
         * Adds an item to {@code offsets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOffsetsItem(KafkaConsumerGroupOffset item) {
            if (this.offsets == null) {
                this.offsets = new ArrayList<>();
            }
            this.offsets.add(item);
            return this;
        }

        /**
         * The {@code protocol} property.
         *
         * @param protocol the value
         * @return this builder
         */
        public Builder protocol(String protocol) {
            this.protocol = protocol;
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
         * The {@code KafkaConsumerGroupDetail}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaConsumerGroupDetail build() {
            Utils.checkRequired(groupId, "group_id");
            Utils.checkRequired(members, "members");
            Utils.checkRequired(offsets, "offsets");
            Utils.checkRequired(protocol, "protocol");
            Utils.checkRequired(state, "state");
            return new KafkaConsumerGroupDetail(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaConsumerGroupDetail}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaConsumerGroupDetail fromJson(String json) {
        return Utils.parse(json, KafkaConsumerGroupDetail.class);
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
