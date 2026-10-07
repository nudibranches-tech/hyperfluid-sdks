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
public final class ObservedFlow {
    @JsonProperty("count")
    private Long count;

    @JsonProperty("declared")
    private Boolean declared;

    @JsonProperty("direction")
    private FlowDirection direction;

    @JsonProperty("peer_namespace")
    private String peerNamespace;

    @JsonProperty("peer_workload")
    private String peerWorkload;

    @JsonProperty("verdict")
    private FlowVerdict verdict;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ObservedFlow() {}

    private ObservedFlow(Builder builder) {
        this.count = builder.count;
        this.declared = builder.declared;
        this.direction = builder.direction;
        this.peerNamespace = builder.peerNamespace;
        this.peerWorkload = builder.peerWorkload;
        this.verdict = builder.verdict;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ObservedFlow}.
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
        builder.count = count;
        builder.declared = declared;
        builder.direction = direction;
        builder.peerNamespace = peerNamespace;
        builder.peerWorkload = peerWorkload;
        builder.verdict = verdict;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code count} property.
     *
     * @return the value, never null
     */
    public Long count() {
        return Utils.required(count, "count");
    }

    /**
     * <code>true</code> when this flow matches a <code>ServiceLink</code> pair or is intra-
     * namespace traffic — i.e. it was expected, not just observed.
     *
     * @return the value, never null
     */
    public Boolean declared() {
        return Utils.required(declared, "declared");
    }

    /**
     * The {@code direction} property.
     *
     * @return the value, never null
     */
    public FlowDirection direction() {
        return Utils.required(direction, "direction");
    }

    /**
     * The {@code peer_namespace} property.
     *
     * @return the value, never null
     */
    public String peerNamespace() {
        return Utils.required(peerNamespace, "peer_namespace");
    }

    /**
     * The {@code peer_workload} property.
     *
     * @return the value, never null
     */
    public String peerWorkload() {
        return Utils.required(peerWorkload, "peer_workload");
    }

    /**
     * The {@code verdict} property.
     *
     * @return the value, never null
     */
    public FlowVerdict verdict() {
        return Utils.required(verdict, "verdict");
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
        ObservedFlow that = (ObservedFlow) o;
        return Objects.equals(count, that.count)
                && Objects.equals(declared, that.declared)
                && Objects.equals(direction, that.direction)
                && Objects.equals(peerNamespace, that.peerNamespace)
                && Objects.equals(peerWorkload, that.peerWorkload)
                && Objects.equals(verdict, that.verdict)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                count,
                declared,
                direction,
                peerNamespace,
                peerWorkload,
                verdict,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ObservedFlow{"
                + "count="
                + count
                + ", declared="
                + declared
                + ", direction="
                + direction
                + ", peerNamespace="
                + peerNamespace
                + ", peerWorkload="
                + peerWorkload
                + ", verdict="
                + verdict
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ObservedFlow}. */
    public static final class Builder {
        private Long count;
        private Boolean declared;
        private FlowDirection direction;
        private String peerNamespace;
        private String peerWorkload;
        private FlowVerdict verdict;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code count} property.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(Long count) {
            this.count = count;
            return this;
        }

        /**
         * <code>true</code> when this flow matches a <code>ServiceLink</code> pair or is intra-
         * namespace traffic — i.e. it was expected, not just observed.
         *
         * @param declared the value
         * @return this builder
         */
        public Builder declared(Boolean declared) {
            this.declared = declared;
            return this;
        }

        /**
         * The {@code direction} property.
         *
         * @param direction the value
         * @return this builder
         */
        public Builder direction(FlowDirection direction) {
            this.direction = direction;
            return this;
        }

        /**
         * The {@code peer_namespace} property.
         *
         * @param peerNamespace the value
         * @return this builder
         */
        public Builder peerNamespace(String peerNamespace) {
            this.peerNamespace = peerNamespace;
            return this;
        }

        /**
         * The {@code peer_workload} property.
         *
         * @param peerWorkload the value
         * @return this builder
         */
        public Builder peerWorkload(String peerWorkload) {
            this.peerWorkload = peerWorkload;
            return this;
        }

        /**
         * The {@code verdict} property.
         *
         * @param verdict the value
         * @return this builder
         */
        public Builder verdict(FlowVerdict verdict) {
            this.verdict = verdict;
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
         * The {@code ObservedFlow}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ObservedFlow build() {
            Utils.checkRequired(count, "count");
            Utils.checkRequired(declared, "declared");
            Utils.checkRequired(direction, "direction");
            Utils.checkRequired(peerNamespace, "peer_namespace");
            Utils.checkRequired(peerWorkload, "peer_workload");
            Utils.checkRequired(verdict, "verdict");
            return new ObservedFlow(this);
        }
    }

    /**
     * Parse {@code json} as {@code ObservedFlow}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ObservedFlow fromJson(String json) {
        return Utils.parse(json, ObservedFlow.class);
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
