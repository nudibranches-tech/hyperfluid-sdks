// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/**
 * One resource group. <code>hard_concurrency_limit</code> and <code>max_queued</code> are required
 * by Trino itself, so they are required here rather than defaulted — a default would be a number
 * the platform invented and then froze into the user's configuration.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrinoResourceGroup {
    @JsonProperty("hardConcurrencyLimit")
    private Integer hardConcurrencyLimit;

    @JsonProperty("maxQueued")
    private Integer maxQueued;

    @JsonProperty("name")
    private String name;

    @JsonProperty("schedulingPolicy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedulingPolicy = JsonField.missing();

    @JsonProperty("softMemoryLimit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> softMemoryLimit = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrinoResourceGroup() {}

    private TrinoResourceGroup(Builder builder) {
        this.hardConcurrencyLimit = builder.hardConcurrencyLimit;
        this.maxQueued = builder.maxQueued;
        this.name = builder.name;
        this.schedulingPolicy = builder.schedulingPolicy;
        this.softMemoryLimit = builder.softMemoryLimit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrinoResourceGroup}.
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
        builder.hardConcurrencyLimit = hardConcurrencyLimit;
        builder.maxQueued = maxQueued;
        builder.name = name;
        builder.schedulingPolicy = schedulingPolicy;
        builder.softMemoryLimit = softMemoryLimit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Queries this group may run at once.
     *
     * @return the value, never null
     */
    public Integer hardConcurrencyLimit() {
        return Utils.required(hardConcurrencyLimit, "hardConcurrencyLimit");
    }

    /**
     * Queries that may wait. Beyond it, Trino rejects with <code>QUERY_QUEUE_FULL</code> rather
     * than queueing further.
     *
     * @return the value, never null
     */
    public Integer maxQueued() {
        return Utils.required(maxQueued, "maxQueued");
    }

    /**
     * Dotted path, e.g. <code>global</code> or <code>global.batch</code>.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * <code>fair</code>, <code>weighted</code>, <code>weighted_fair</code> or <code>query_priority
     * </code>. Absent means Trino's own default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedulingPolicy() {
        return schedulingPolicy.asOptional();
    }

    /**
     * Share of cluster memory, as a percentage (<code>"50%"</code>) or an absolute size (<code>
     * "10GB"</code>). Absent means Trino's own default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> softMemoryLimit() {
        return softMemoryLimit.asOptional();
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
        TrinoResourceGroup that = (TrinoResourceGroup) o;
        return Objects.equals(hardConcurrencyLimit, that.hardConcurrencyLimit)
                && Objects.equals(maxQueued, that.maxQueued)
                && Objects.equals(name, that.name)
                && Objects.equals(schedulingPolicy, that.schedulingPolicy)
                && Objects.equals(softMemoryLimit, that.softMemoryLimit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                hardConcurrencyLimit,
                maxQueued,
                name,
                schedulingPolicy,
                softMemoryLimit,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TrinoResourceGroup{"
                + "hardConcurrencyLimit="
                + hardConcurrencyLimit
                + ", maxQueued="
                + maxQueued
                + ", name="
                + name
                + ", schedulingPolicy="
                + schedulingPolicy
                + ", softMemoryLimit="
                + softMemoryLimit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrinoResourceGroup}. */
    public static final class Builder {
        private Integer hardConcurrencyLimit;
        private Integer maxQueued;
        private String name;
        private JsonField<String> schedulingPolicy = JsonField.missing();
        private JsonField<String> softMemoryLimit = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Queries this group may run at once.
         *
         * @param hardConcurrencyLimit the value
         * @return this builder
         */
        public Builder hardConcurrencyLimit(Integer hardConcurrencyLimit) {
            this.hardConcurrencyLimit = hardConcurrencyLimit;
            return this;
        }

        /**
         * Queries that may wait. Beyond it, Trino rejects with <code>QUERY_QUEUE_FULL</code> rather
         * than queueing further.
         *
         * @param maxQueued the value
         * @return this builder
         */
        public Builder maxQueued(Integer maxQueued) {
            this.maxQueued = maxQueued;
            return this;
        }

        /**
         * Dotted path, e.g. <code>global</code> or <code>global.batch</code>.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <code>fair</code>, <code>weighted</code>, <code>weighted_fair</code> or <code>
         * query_priority</code>. Absent means Trino's own default.
         *
         * @param schedulingPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedulingPolicy(String schedulingPolicy) {
            this.schedulingPolicy = JsonField.ofNullable(schedulingPolicy);
            return this;
        }

        /**
         * Share of cluster memory, as a percentage (<code>"50%"</code>) or an absolute size (<code>
         * "10GB"</code>). Absent means Trino's own default.
         *
         * @param softMemoryLimit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder softMemoryLimit(String softMemoryLimit) {
            this.softMemoryLimit = JsonField.ofNullable(softMemoryLimit);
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
         * The {@code TrinoResourceGroup}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrinoResourceGroup build() {
            Utils.checkRequired(hardConcurrencyLimit, "hardConcurrencyLimit");
            Utils.checkRequired(maxQueued, "maxQueued");
            Utils.checkRequired(name, "name");
            return new TrinoResourceGroup(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrinoResourceGroup}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TrinoResourceGroup fromJson(String json) {
        return Utils.parse(json, TrinoResourceGroup.class);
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
