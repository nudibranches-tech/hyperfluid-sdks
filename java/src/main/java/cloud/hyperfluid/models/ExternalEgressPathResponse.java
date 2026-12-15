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
 * One custom egress host's path, as the operator rendered it: open or closed, and why (<code>
 * EgressOpen</code>, <code>DisabledBySecurityRule</code>, <code>SecurityRuleUnknown</code>, <code>
 * ClusterAddress</code>, <code>NodeAddress</code>, <code>ClusterAddressesUnknown</code>, <code>
 * TaskNamespacePending</code>, <code>HostRefused</code>, <code>PortsRefused</code>, <code>
 * DuplicateHost</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExternalEgressPathResponse {
    @JsonProperty("host")
    private String host;

    @JsonProperty("open")
    private Boolean open;

    @JsonProperty("ports")
    private List<Integer> ports;

    @JsonProperty("reason")
    private String reason;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExternalEgressPathResponse() {}

    private ExternalEgressPathResponse(Builder builder) {
        this.host = builder.host;
        this.open = builder.open;
        this.ports = Utils.copyList(builder.ports);
        this.reason = builder.reason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExternalEgressPathResponse}.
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
        builder.host = host;
        builder.open = open;
        builder.ports = Utils.mutableList(ports);
        builder.reason = reason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code open} property.
     *
     * @return the value, never null
     */
    public Boolean open() {
        return Utils.required(open, "open");
    }

    /**
     * The {@code ports} property.
     *
     * @return the value, never null
     */
    public List<Integer> ports() {
        return Utils.required(ports, "ports");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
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
        ExternalEgressPathResponse that = (ExternalEgressPathResponse) o;
        return Objects.equals(host, that.host)
                && Objects.equals(open, that.open)
                && Objects.equals(ports, that.ports)
                && Objects.equals(reason, that.reason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(host, open, ports, reason, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExternalEgressPathResponse{"
                + "host="
                + host
                + ", open="
                + open
                + ", ports="
                + ports
                + ", reason="
                + reason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExternalEgressPathResponse}. */
    public static final class Builder {
        private String host;
        private Boolean open;
        private List<Integer> ports;
        private String reason;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code open} property.
         *
         * @param open the value
         * @return this builder
         */
        public Builder open(Boolean open) {
            this.open = open;
            return this;
        }

        /**
         * The {@code ports} property.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<Integer> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(Integer item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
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
         * The {@code ExternalEgressPathResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExternalEgressPathResponse build() {
            Utils.checkRequired(host, "host");
            Utils.checkRequired(open, "open");
            Utils.checkRequired(ports, "ports");
            Utils.checkRequired(reason, "reason");
            return new ExternalEgressPathResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExternalEgressPathResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExternalEgressPathResponse fromJson(String json) {
        return Utils.parse(json, ExternalEgressPathResponse.class);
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
