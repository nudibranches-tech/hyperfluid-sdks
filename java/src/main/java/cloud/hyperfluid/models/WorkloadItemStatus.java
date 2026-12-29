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
public final class WorkloadItemStatus {
    @JsonProperty("destination")
    private String destination;

    @JsonProperty("heldByEnvironment")
    private Boolean heldByEnvironment;

    @JsonProperty("key")
    private String key;

    @JsonProperty("list")
    private String list;

    @JsonProperty("status")
    private ItemStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkloadItemStatus() {}

    private WorkloadItemStatus(Builder builder) {
        this.destination = builder.destination;
        this.heldByEnvironment = builder.heldByEnvironment;
        this.key = builder.key;
        this.list = builder.list;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkloadItemStatus}.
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
        builder.destination = destination;
        builder.heldByEnvironment = heldByEnvironment;
        builder.key = key;
        builder.list = list;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code destination} property.
     *
     * @return the value, never null
     */
    public String destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * The {@code heldByEnvironment} property.
     *
     * @return the value, never null
     */
    public Boolean heldByEnvironment() {
        return Utils.required(heldByEnvironment, "heldByEnvironment");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * List name, or "(environment)" for what the environment applies.
     *
     * @return the value, never null
     */
    public String list() {
        return Utils.required(list, "list");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public ItemStatus status() {
        return Utils.required(status, "status");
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
        WorkloadItemStatus that = (WorkloadItemStatus) o;
        return Objects.equals(destination, that.destination)
                && Objects.equals(heldByEnvironment, that.heldByEnvironment)
                && Objects.equals(key, that.key)
                && Objects.equals(list, that.list)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                destination, heldByEnvironment, key, list, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkloadItemStatus{"
                + "destination="
                + destination
                + ", heldByEnvironment="
                + heldByEnvironment
                + ", key="
                + key
                + ", list="
                + list
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkloadItemStatus}. */
    public static final class Builder {
        private String destination;
        private Boolean heldByEnvironment;
        private String key;
        private String list;
        private ItemStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code destination} property.
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * The {@code heldByEnvironment} property.
         *
         * @param heldByEnvironment the value
         * @return this builder
         */
        public Builder heldByEnvironment(Boolean heldByEnvironment) {
            this.heldByEnvironment = heldByEnvironment;
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * List name, or "(environment)" for what the environment applies.
         *
         * @param list the value
         * @return this builder
         */
        public Builder list(String list) {
            this.list = list;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(ItemStatus status) {
            this.status = status;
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
         * The {@code WorkloadItemStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkloadItemStatus build() {
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(heldByEnvironment, "heldByEnvironment");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(list, "list");
            Utils.checkRequired(status, "status");
            return new WorkloadItemStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkloadItemStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkloadItemStatus fromJson(String json) {
        return Utils.parse(json, WorkloadItemStatus.class);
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
