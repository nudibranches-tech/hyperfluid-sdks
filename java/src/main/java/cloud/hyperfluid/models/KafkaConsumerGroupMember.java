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
public final class KafkaConsumerGroupMember {
    @JsonProperty("assignments")
    private List<KafkaConsumerGroupAssignment> assignments;

    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("host")
    private String host;

    @JsonProperty("member_id")
    private String memberId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaConsumerGroupMember() {}

    private KafkaConsumerGroupMember(Builder builder) {
        this.assignments = Utils.copyList(builder.assignments);
        this.clientId = builder.clientId;
        this.host = builder.host;
        this.memberId = builder.memberId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaConsumerGroupMember}.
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
        builder.assignments = Utils.mutableList(assignments);
        builder.clientId = clientId;
        builder.host = host;
        builder.memberId = memberId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code assignments} property.
     *
     * @return the value, never null
     */
    public List<KafkaConsumerGroupAssignment> assignments() {
        return Utils.required(assignments, "assignments");
    }

    /**
     * The {@code client_id} property.
     *
     * @return the value, never null
     */
    public String clientId() {
        return Utils.required(clientId, "client_id");
    }

    /**
     * The {@code host} property.
     *
     * @return the value, never null
     */
    public String host() {
        return Utils.required(host, "host");
    }

    /**
     * The {@code member_id} property.
     *
     * @return the value, never null
     */
    public String memberId() {
        return Utils.required(memberId, "member_id");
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
        KafkaConsumerGroupMember that = (KafkaConsumerGroupMember) o;
        return Objects.equals(assignments, that.assignments)
                && Objects.equals(clientId, that.clientId)
                && Objects.equals(host, that.host)
                && Objects.equals(memberId, that.memberId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assignments, clientId, host, memberId, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaConsumerGroupMember{"
                + "assignments="
                + assignments
                + ", clientId="
                + clientId
                + ", host="
                + host
                + ", memberId="
                + memberId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaConsumerGroupMember}. */
    public static final class Builder {
        private List<KafkaConsumerGroupAssignment> assignments;
        private String clientId;
        private String host;
        private String memberId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code assignments} property.
         *
         * @param assignments the value
         * @return this builder
         */
        public Builder assignments(List<KafkaConsumerGroupAssignment> assignments) {
            this.assignments = Utils.mutableList(assignments);
            return this;
        }

        /**
         * Adds an item to {@code assignments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAssignmentsItem(KafkaConsumerGroupAssignment item) {
            if (this.assignments == null) {
                this.assignments = new ArrayList<>();
            }
            this.assignments.add(item);
            return this;
        }

        /**
         * The {@code client_id} property.
         *
         * @param clientId the value
         * @return this builder
         */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        /**
         * The {@code host} property.
         *
         * @param host the value
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * The {@code member_id} property.
         *
         * @param memberId the value
         * @return this builder
         */
        public Builder memberId(String memberId) {
            this.memberId = memberId;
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
         * The {@code KafkaConsumerGroupMember}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaConsumerGroupMember build() {
            Utils.checkRequired(assignments, "assignments");
            Utils.checkRequired(clientId, "client_id");
            Utils.checkRequired(host, "host");
            Utils.checkRequired(memberId, "member_id");
            return new KafkaConsumerGroupMember(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaConsumerGroupMember}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaConsumerGroupMember fromJson(String json) {
        return Utils.parse(json, KafkaConsumerGroupMember.class);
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
