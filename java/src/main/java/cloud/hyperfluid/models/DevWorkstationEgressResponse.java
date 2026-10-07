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

/**
 * Response for <code>GET /api/dev/workstations/{id}/egress</code> and the network PATCH.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DevWorkstationEgressResponse {
    @JsonProperty("effective_fqdns")
    private List<String> effectiveFqdns;

    @JsonProperty("network")
    private DevWorkstationNetworkResponse network;

    @JsonProperty("pending")
    private Boolean pending;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DevWorkstationEgressResponse() {}

    private DevWorkstationEgressResponse(Builder builder) {
        this.effectiveFqdns = Utils.copyList(builder.effectiveFqdns);
        this.network = builder.network;
        this.pending = builder.pending;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DevWorkstationEgressResponse}.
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
        builder.effectiveFqdns = Utils.mutableList(effectiveFqdns);
        builder.network = network;
        builder.pending = pending;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The FQDN allow-list the operator actually rendered into the <code>CiliumNetworkPolicy</code>
     * on its most recent successful apply.
     *
     * @return the value, never null
     */
    public List<String> effectiveFqdns() {
        return Utils.required(effectiveFqdns, "effective_fqdns");
    }

    /**
     * The {@code network} property.
     *
     * @return the value, never null
     */
    public DevWorkstationNetworkResponse network() {
        return Utils.required(network, "network");
    }

    /**
     * <code>true</code> when the CR's <code>spec</code> has moved ahead of what the operator last
     * observed (<code>status.egressObservedGeneration != metadata.generation</code>) — i.e. <code>
     * effective_fqdns</code> may not reflect <code>network</code> yet.
     *
     * @return the value, never null
     */
    public Boolean pending() {
        return Utils.required(pending, "pending");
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
        DevWorkstationEgressResponse that = (DevWorkstationEgressResponse) o;
        return Objects.equals(effectiveFqdns, that.effectiveFqdns)
                && Objects.equals(network, that.network)
                && Objects.equals(pending, that.pending)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(effectiveFqdns, network, pending, additionalProperties);
    }

    @Override
    public String toString() {
        return "DevWorkstationEgressResponse{"
                + "effectiveFqdns="
                + effectiveFqdns
                + ", network="
                + network
                + ", pending="
                + pending
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DevWorkstationEgressResponse}. */
    public static final class Builder {
        private List<String> effectiveFqdns;
        private DevWorkstationNetworkResponse network;
        private Boolean pending;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The FQDN allow-list the operator actually rendered into the <code>CiliumNetworkPolicy
         * </code> on its most recent successful apply.
         *
         * @param effectiveFqdns the value
         * @return this builder
         */
        public Builder effectiveFqdns(List<String> effectiveFqdns) {
            this.effectiveFqdns = Utils.mutableList(effectiveFqdns);
            return this;
        }

        /**
         * Adds an item to {@code effective_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEffectiveFqdnsItem(String item) {
            if (this.effectiveFqdns == null) {
                this.effectiveFqdns = new ArrayList<>();
            }
            this.effectiveFqdns.add(item);
            return this;
        }

        /**
         * The {@code network} property.
         *
         * @param network the value
         * @return this builder
         */
        public Builder network(DevWorkstationNetworkResponse network) {
            this.network = network;
            return this;
        }

        /**
         * <code>true</code> when the CR's <code>spec</code> has moved ahead of what the operator
         * last observed (<code>status.egressObservedGeneration != metadata.generation</code>) —
         * i.e. <code>effective_fqdns</code> may not reflect <code>network</code> yet.
         *
         * @param pending the value
         * @return this builder
         */
        public Builder pending(Boolean pending) {
            this.pending = pending;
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
         * The {@code DevWorkstationEgressResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DevWorkstationEgressResponse build() {
            Utils.checkRequired(effectiveFqdns, "effective_fqdns");
            Utils.checkRequired(network, "network");
            Utils.checkRequired(pending, "pending");
            return new DevWorkstationEgressResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DevWorkstationEgressResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DevWorkstationEgressResponse fromJson(String json) {
        return Utils.parse(json, DevWorkstationEgressResponse.class);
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
