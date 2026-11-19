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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The network surface of a virtual machine.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualMachineNetworkResponse {
    @JsonProperty("cluster_ip")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clusterIp = JsonField.missing();

    @JsonProperty("ports")
    private List<VirtualMachinePortDto> ports;

    @JsonProperty("service_host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> serviceHost = JsonField.missing();

    @JsonProperty("service_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> serviceName = JsonField.missing();

    @JsonProperty("service_state")
    private VirtualMachineServiceState serviceState;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineNetworkResponse() {}

    private VirtualMachineNetworkResponse(Builder builder) {
        this.clusterIp = builder.clusterIp;
        this.ports = Utils.copyList(builder.ports);
        this.serviceHost = builder.serviceHost;
        this.serviceName = builder.serviceName;
        this.serviceState = builder.serviceState;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineNetworkResponse}.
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
        builder.clusterIp = clusterIp;
        builder.ports = Utils.mutableList(ports);
        builder.serviceHost = serviceHost;
        builder.serviceName = serviceName;
        builder.serviceState = serviceState;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * ClusterIP of the Service, once it is applied.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clusterIp() {
        return clusterIp.asOptional();
    }

    /**
     * The ports the VM declares. Empty means none is declared: nothing in the environment is
     * promised to reach the VM.
     *
     * @return the value, never null
     */
    public List<VirtualMachinePortDto> ports() {
        return Utils.required(ports, "ports");
    }

    /**
     * In-cluster DNS name of the Service, stable across restarts. Absent until the operator has
     * reported it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> serviceHost() {
        return serviceHost.asOptional();
    }

    /**
     * Name of the ClusterIP Service in front of the VM (<code>vm-&lt;name&gt;</code>); absent when
     * the VM name is too long to name one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> serviceName() {
        return serviceName.asOptional();
    }

    /**
     * The {@code service_state} property.
     *
     * @return the value, never null
     */
    public VirtualMachineServiceState serviceState() {
        return Utils.required(serviceState, "service_state");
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
        VirtualMachineNetworkResponse that = (VirtualMachineNetworkResponse) o;
        return Objects.equals(clusterIp, that.clusterIp)
                && Objects.equals(ports, that.ports)
                && Objects.equals(serviceHost, that.serviceHost)
                && Objects.equals(serviceName, that.serviceName)
                && Objects.equals(serviceState, that.serviceState)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clusterIp, ports, serviceHost, serviceName, serviceState, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineNetworkResponse{"
                + "clusterIp="
                + clusterIp
                + ", ports="
                + ports
                + ", serviceHost="
                + serviceHost
                + ", serviceName="
                + serviceName
                + ", serviceState="
                + serviceState
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineNetworkResponse}. */
    public static final class Builder {
        private JsonField<String> clusterIp = JsonField.missing();
        private List<VirtualMachinePortDto> ports;
        private JsonField<String> serviceHost = JsonField.missing();
        private JsonField<String> serviceName = JsonField.missing();
        private VirtualMachineServiceState serviceState;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * ClusterIP of the Service, once it is applied.
         *
         * @param clusterIp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clusterIp(String clusterIp) {
            this.clusterIp = JsonField.ofNullable(clusterIp);
            return this;
        }

        /**
         * The ports the VM declares. Empty means none is declared: nothing in the environment is
         * promised to reach the VM.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<VirtualMachinePortDto> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(VirtualMachinePortDto item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
            return this;
        }

        /**
         * In-cluster DNS name of the Service, stable across restarts. Absent until the operator has
         * reported it.
         *
         * @param serviceHost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceHost(String serviceHost) {
            this.serviceHost = JsonField.ofNullable(serviceHost);
            return this;
        }

        /**
         * Name of the ClusterIP Service in front of the VM (<code>vm-&lt;name&gt;</code>); absent
         * when the VM name is too long to name one.
         *
         * @param serviceName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceName(String serviceName) {
            this.serviceName = JsonField.ofNullable(serviceName);
            return this;
        }

        /**
         * The {@code service_state} property.
         *
         * @param serviceState the value
         * @return this builder
         */
        public Builder serviceState(VirtualMachineServiceState serviceState) {
            this.serviceState = serviceState;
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
         * The {@code VirtualMachineNetworkResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineNetworkResponse build() {
            Utils.checkRequired(ports, "ports");
            Utils.checkRequired(serviceState, "service_state");
            return new VirtualMachineNetworkResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineNetworkResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineNetworkResponse fromJson(String json) {
        return Utils.parse(json, VirtualMachineNetworkResponse.class);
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
