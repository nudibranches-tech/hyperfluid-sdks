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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateServiceLinkRequestBody {
    @JsonProperty("consumer")
    private ServiceRef consumer;

    @JsonProperty("target")
    private ServiceRef target;

    @JsonProperty("target_port_names")
    private List<String> targetPortNames;

    @JsonProperty("target_ports")
    private List<ServiceLinkPort> targetPorts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateServiceLinkRequestBody() {}

    private CreateServiceLinkRequestBody(Builder builder) {
        this.consumer = builder.consumer;
        this.target = builder.target;
        this.targetPortNames = Utils.copyList(builder.targetPortNames);
        this.targetPorts = Utils.copyList(builder.targetPorts);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateServiceLinkRequestBody}.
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
        builder.target = target;
        builder.targetPortNames = Utils.mutableList(targetPortNames);
        builder.targetPorts = Utils.mutableList(targetPorts);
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
     * The {@code target} property.
     *
     * @return the value, never null
     */
    public ServiceRef target() {
        return Utils.required(target, "target");
    }

    /**
     * The ports of a virtual machine target this link opens, by the names the VM declares them
     * under. A virtual machine target needs this or a non-empty <code>target_ports</code>: a link
     * opens the explicit list it was created with, never every declared port and never one declared
     * later.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> targetPortNames() {
        return Optional.ofNullable(targetPortNames);
    }

    /**
     * Specific target ports to open. Empty ⇒ the operator resolves the default (a ContainerApp's
     * primary port, or a fixed-port kind's known port).
     *
     * @return the value, empty when unset
     */
    public Optional<List<ServiceLinkPort>> targetPorts() {
        return Optional.ofNullable(targetPorts);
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
        CreateServiceLinkRequestBody that = (CreateServiceLinkRequestBody) o;
        return Objects.equals(consumer, that.consumer)
                && Objects.equals(target, that.target)
                && Objects.equals(targetPortNames, that.targetPortNames)
                && Objects.equals(targetPorts, that.targetPorts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(consumer, target, targetPortNames, targetPorts, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateServiceLinkRequestBody{"
                + "consumer="
                + consumer
                + ", target="
                + target
                + ", targetPortNames="
                + targetPortNames
                + ", targetPorts="
                + targetPorts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateServiceLinkRequestBody}. */
    public static final class Builder {
        private ServiceRef consumer;
        private ServiceRef target;
        private List<String> targetPortNames;
        private List<ServiceLinkPort> targetPorts;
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
         * The ports of a virtual machine target this link opens, by the names the VM declares them
         * under. A virtual machine target needs this or a non-empty <code>target_ports</code>: a
         * link opens the explicit list it was created with, never every declared port and never one
         * declared later.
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
         * Specific target ports to open. Empty ⇒ the operator resolves the default (a
         * ContainerApp's primary port, or a fixed-port kind's known port).
         *
         * @param targetPorts the value
         * @return this builder
         */
        public Builder targetPorts(List<ServiceLinkPort> targetPorts) {
            this.targetPorts = Utils.mutableList(targetPorts);
            return this;
        }

        /**
         * Adds an item to {@code target_ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTargetPortsItem(ServiceLinkPort item) {
            if (this.targetPorts == null) {
                this.targetPorts = new ArrayList<>();
            }
            this.targetPorts.add(item);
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
         * The {@code CreateServiceLinkRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateServiceLinkRequestBody build() {
            Utils.checkRequired(consumer, "consumer");
            Utils.checkRequired(target, "target");
            return new CreateServiceLinkRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateServiceLinkRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateServiceLinkRequestBody fromJson(String json) {
        return Utils.parse(json, CreateServiceLinkRequestBody.class);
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
