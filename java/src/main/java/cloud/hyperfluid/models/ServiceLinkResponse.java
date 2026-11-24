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
 * A service link as surfaced to the console UI. Built directly from the CRD — there is no database
 * row (links are pure custom resources).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceLinkResponse {
    @JsonProperty("consumer")
    private ServiceRef consumer;

    @JsonProperty("harbor")
    private HarborRef harbor;

    @JsonProperty("name")
    private String name;

    @JsonProperty("ports")
    private List<ServiceLinkPort> ports;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("target")
    private ServiceRef target;

    @JsonProperty("target_port_names")
    private List<String> targetPortNames;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceLinkResponse() {}

    private ServiceLinkResponse(Builder builder) {
        this.consumer = builder.consumer;
        this.harbor = builder.harbor;
        this.name = builder.name;
        this.ports = Utils.copyList(builder.ports);
        this.ready = builder.ready;
        this.target = builder.target;
        this.targetPortNames = Utils.copyList(builder.targetPortNames);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceLinkResponse}.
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
        builder.consumer = consumer;
        builder.harbor = harbor;
        builder.name = name;
        builder.ports = Utils.mutableList(ports);
        builder.ready = ready;
        builder.target = target;
        builder.targetPortNames = Utils.mutableList(targetPortNames);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code consumer} property.
     *
     * @return the value, never null
     */
    public ServiceRef consumer() {
        return Utils.required(consumer, "consumer");
    }

    /**
     * The {@code harbor} property.
     *
     * @return the value, never null
     */
    public HarborRef harbor() {
        return Utils.required(harbor, "harbor");
    }

    /**
     * The CRD object name (also the link's identifier within a harbor).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The <code>(port, protocol)</code> pairs the operator opened for this link; empty until it has
     * reconciled.
     *
     * @return the value, never null
     */
    public List<ServiceLinkPort> ports() {
        return Utils.required(ports, "ports");
    }

    /**
     * Aggregate readiness from the CRD status conditions.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code target} property.
     *
     * @return the value, never null
     */
    public ServiceRef target() {
        return Utils.required(target, "target");
    }

    /**
     * The virtual machine ports the link was created to open, by name. Set on the create response
     * only: the list and the environment map are served from the read model, which projects the
     * resolved <code>ports</code> below and not the request.
     *
     * @return the value, never null
     */
    public List<String> targetPortNames() {
        return Utils.required(targetPortNames, "target_port_names");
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
        ServiceLinkResponse that = (ServiceLinkResponse) o;
        return Objects.equals(consumer, that.consumer)
                && Objects.equals(harbor, that.harbor)
                && Objects.equals(name, that.name)
                && Objects.equals(ports, that.ports)
                && Objects.equals(ready, that.ready)
                && Objects.equals(target, that.target)
                && Objects.equals(targetPortNames, that.targetPortNames)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                consumer,
                harbor,
                name,
                ports,
                ready,
                target,
                targetPortNames,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceLinkResponse{"
                + "consumer="
                + consumer
                + ", harbor="
                + harbor
                + ", name="
                + name
                + ", ports="
                + ports
                + ", ready="
                + ready
                + ", target="
                + target
                + ", targetPortNames="
                + targetPortNames
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceLinkResponse}. */
    public static final class Builder {
        private ServiceRef consumer;
        private HarborRef harbor;
        private String name;
        private List<ServiceLinkPort> ports;
        private Boolean ready;
        private ServiceRef target;
        private List<String> targetPortNames;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code consumer} property.
         *
         * @param consumer the value
         * @return this builder
         */
        public Builder consumer(ServiceRef consumer) {
            this.consumer = consumer;
            return this;
        }

        /**
         * The {@code harbor} property.
         *
         * @param harbor the value
         * @return this builder
         */
        public Builder harbor(HarborRef harbor) {
            this.harbor = harbor;
            return this;
        }

        /**
         * The CRD object name (also the link's identifier within a harbor).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The <code>(port, protocol)</code> pairs the operator opened for this link; empty until it
         * has reconciled.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<ServiceLinkPort> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(ServiceLinkPort item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
            return this;
        }

        /**
         * Aggregate readiness from the CRD status conditions.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code target} property.
         *
         * @param target the value
         * @return this builder
         */
        public Builder target(ServiceRef target) {
            this.target = target;
            return this;
        }

        /**
         * The virtual machine ports the link was created to open, by name. Set on the create
         * response only: the list and the environment map are served from the read model, which
         * projects the resolved <code>ports</code> below and not the request.
         *
         * @param targetPortNames the value
         * @return this builder
         */
        public Builder targetPortNames(List<String> targetPortNames) {
            this.targetPortNames = Utils.mutableList(targetPortNames);
            return this;
        }

        /**
         * Adds an item to {@code target_port_names}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTargetPortNamesItem(String item) {
            if (this.targetPortNames == null) {
                this.targetPortNames = new ArrayList<>();
            }
            this.targetPortNames.add(item);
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
         * The {@code ServiceLinkResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceLinkResponse build() {
            Utils.checkRequired(consumer, "consumer");
            Utils.checkRequired(harbor, "harbor");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(ports, "ports");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(target, "target");
            Utils.checkRequired(targetPortNames, "target_port_names");
            return new ServiceLinkResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceLinkResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceLinkResponse fromJson(String json) {
        return Utils.parse(json, ServiceLinkResponse.class);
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
