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
public final class ArgocdCounters {
    @JsonProperty("failing")
    private Integer failing;

    @JsonProperty("out_of_sync")
    private Integer outOfSync;

    @JsonProperty("paused")
    private Integer paused;

    @JsonProperty("synced")
    private Integer synced;

    @JsonProperty("total")
    private Integer total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdCounters() {}

    private ArgocdCounters(Builder builder) {
        this.failing = builder.failing;
        this.outOfSync = builder.outOfSync;
        this.paused = builder.paused;
        this.synced = builder.synced;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdCounters}.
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
        builder.failing = failing;
        builder.outOfSync = outOfSync;
        builder.paused = paused;
        builder.synced = synced;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code failing} property.
     *
     * @return the value, never null
     */
    public Integer failing() {
        return Utils.required(failing, "failing");
    }

    /**
     * The {@code out_of_sync} property.
     *
     * @return the value, never null
     */
    public Integer outOfSync() {
        return Utils.required(outOfSync, "out_of_sync");
    }

    /**
     * The {@code paused} property.
     *
     * @return the value, never null
     */
    public Integer paused() {
        return Utils.required(paused, "paused");
    }

    /**
     * The {@code synced} property.
     *
     * @return the value, never null
     */
    public Integer synced() {
        return Utils.required(synced, "synced");
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Integer total() {
        return Utils.required(total, "total");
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
        ArgocdCounters that = (ArgocdCounters) o;
        return Objects.equals(failing, that.failing)
                && Objects.equals(outOfSync, that.outOfSync)
                && Objects.equals(paused, that.paused)
                && Objects.equals(synced, that.synced)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(failing, outOfSync, paused, synced, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdCounters{"
                + "failing="
                + failing
                + ", outOfSync="
                + outOfSync
                + ", paused="
                + paused
                + ", synced="
                + synced
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdCounters}. */
    public static final class Builder {
        private Integer failing;
        private Integer outOfSync;
        private Integer paused;
        private Integer synced;
        private Integer total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code failing} property.
         *
         * @param failing the value
         * @return this builder
         */
        public Builder failing(Integer failing) {
            this.failing = failing;
            return this;
        }

        /**
         * The {@code out_of_sync} property.
         *
         * @param outOfSync the value
         * @return this builder
         */
        public Builder outOfSync(Integer outOfSync) {
            this.outOfSync = outOfSync;
            return this;
        }

        /**
         * The {@code paused} property.
         *
         * @param paused the value
         * @return this builder
         */
        public Builder paused(Integer paused) {
            this.paused = paused;
            return this;
        }

        /**
         * The {@code synced} property.
         *
         * @param synced the value
         * @return this builder
         */
        public Builder synced(Integer synced) {
            this.synced = synced;
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Integer total) {
            this.total = total;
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
         * The {@code ArgocdCounters}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdCounters build() {
            Utils.checkRequired(failing, "failing");
            Utils.checkRequired(outOfSync, "out_of_sync");
            Utils.checkRequired(paused, "paused");
            Utils.checkRequired(synced, "synced");
            Utils.checkRequired(total, "total");
            return new ArgocdCounters(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdCounters}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdCounters fromJson(String json) {
        return Utils.parse(json, ArgocdCounters.class);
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
