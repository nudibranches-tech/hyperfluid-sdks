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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HfKeyValueCacheCrdSpecResponse {
    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("egress_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();

    @JsonProperty("image")
    private String image;

    @JsonProperty("maxmemory")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maxmemory = JsonField.missing();

    @JsonProperty("maxmemory_policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> maxmemoryPolicy = JsonField.missing();

    @JsonProperty("port_forward")
    private Boolean portForward;

    @JsonProperty("port_forward_allowed")
    private Boolean portForwardAllowed;

    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HfKeyValueCacheCrdSpecResponse() {}

    private HfKeyValueCacheCrdSpecResponse(Builder builder) {
        this.egress = builder.egress;
        this.egressStatus = builder.egressStatus;
        this.image = builder.image;
        this.maxmemory = builder.maxmemory;
        this.maxmemoryPolicy = builder.maxmemoryPolicy;
        this.portForward = builder.portForward;
        this.portForwardAllowed = builder.portForwardAllowed;
        this.resources = builder.resources;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HfKeyValueCacheCrdSpecResponse}.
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
        builder.egress = egress;
        builder.egressStatus = egressStatus;
        builder.image = image;
        builder.maxmemory = maxmemory;
        builder.maxmemoryPolicy = maxmemoryPolicy;
        builder.portForward = portForward;
        builder.portForwardAllowed = portForwardAllowed;
        builder.resources = resources;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code egress_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgressStatus> egressStatus() {
        return egressStatus.asOptional();
    }

    /**
     * The {@code image} property.
     *
     * @return the value, never null
     */
    public String image() {
        return Utils.required(image, "image");
    }

    /**
     * The {@code maxmemory} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maxmemory() {
        return maxmemory.asOptional();
    }

    /**
     * The {@code maxmemory_policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> maxmemoryPolicy() {
        return maxmemoryPolicy.asOptional();
    }

    /**
     * Whether port forwarding (<code>spec.portForward</code>) is on for this cache: principals
     * holding <code>hf_key_value_cache:port_forward</code> on it can open a tunnel to its port.
     * Tunnels open only while the platform's rules allow them too (<code>port_forward_allowed
     * </code>). Absent reads as off.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> portForward() {
        return Optional.ofNullable(portForward);
    }

    /**
     * Whether the platform allows port forwarding for this cache's organization: the effective
     * <code>key_value_caches_port_forward</code> security rule, which folds in the platform-wide
     * <code>port_forward</code> rule and the availability. Off means a platform administrator must
     * allow it before the owner's flag (<code>port_forward</code>) can take effect. Read-only,
     * never accepted as input.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> portForwardAllowed() {
        return Optional.ofNullable(portForwardAllowed);
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceRequirementsSpec> resources() {
        return resources.asOptional();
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
        HfKeyValueCacheCrdSpecResponse that = (HfKeyValueCacheCrdSpecResponse) o;
        return Objects.equals(egress, that.egress)
                && Objects.equals(egressStatus, that.egressStatus)
                && Objects.equals(image, that.image)
                && Objects.equals(maxmemory, that.maxmemory)
                && Objects.equals(maxmemoryPolicy, that.maxmemoryPolicy)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(portForwardAllowed, that.portForwardAllowed)
                && Objects.equals(resources, that.resources)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                egress,
                egressStatus,
                image,
                maxmemory,
                maxmemoryPolicy,
                portForward,
                portForwardAllowed,
                resources,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HfKeyValueCacheCrdSpecResponse{"
                + "egress="
                + egress
                + ", egressStatus="
                + egressStatus
                + ", image="
                + image
                + ", maxmemory="
                + maxmemory
                + ", maxmemoryPolicy="
                + maxmemoryPolicy
                + ", portForward="
                + portForward
                + ", portForwardAllowed="
                + portForwardAllowed
                + ", resources="
                + resources
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HfKeyValueCacheCrdSpecResponse}. */
    public static final class Builder {
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<WorkloadEgressStatus> egressStatus = JsonField.missing();
        private String image;
        private JsonField<String> maxmemory = JsonField.missing();
        private JsonField<String> maxmemoryPolicy = JsonField.missing();
        private Boolean portForward;
        private Boolean portForwardAllowed;
        private JsonField<ResourceRequirementsSpec> resources = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code egress_status} property.
         *
         * @param egressStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressStatus(WorkloadEgressStatus egressStatus) {
            this.egressStatus = JsonField.ofNullable(egressStatus);
            return this;
        }

        /**
         * The {@code image} property.
         *
         * @param image the value
         * @return this builder
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * The {@code maxmemory} property.
         *
         * @param maxmemory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxmemory(String maxmemory) {
            this.maxmemory = JsonField.ofNullable(maxmemory);
            return this;
        }

        /**
         * The {@code maxmemory_policy} property.
         *
         * @param maxmemoryPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxmemoryPolicy(String maxmemoryPolicy) {
            this.maxmemoryPolicy = JsonField.ofNullable(maxmemoryPolicy);
            return this;
        }

        /**
         * Whether port forwarding (<code>spec.portForward</code>) is on for this cache: principals
         * holding <code>hf_key_value_cache:port_forward</code> on it can open a tunnel to its port.
         * Tunnels open only while the platform's rules allow them too (<code>port_forward_allowed
         * </code>). Absent reads as off.
         *
         * @param portForward the value
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = portForward;
            return this;
        }

        /**
         * Whether the platform allows port forwarding for this cache's organization: the effective
         * <code>key_value_caches_port_forward</code> security rule, which folds in the
         * platform-wide <code>port_forward</code> rule and the availability. Off means a platform
         * administrator must allow it before the owner's flag (<code>port_forward</code>) can take
         * effect. Read-only, never accepted as input.
         *
         * @param portForwardAllowed the value
         * @return this builder
         */
        public Builder portForwardAllowed(Boolean portForwardAllowed) {
            this.portForwardAllowed = portForwardAllowed;
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resources(ResourceRequirementsSpec resources) {
            this.resources = JsonField.ofNullable(resources);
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
         * The {@code HfKeyValueCacheCrdSpecResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HfKeyValueCacheCrdSpecResponse build() {
            Utils.checkRequired(image, "image");
            return new HfKeyValueCacheCrdSpecResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HfKeyValueCacheCrdSpecResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HfKeyValueCacheCrdSpecResponse fromJson(String json) {
        return Utils.parse(json, HfKeyValueCacheCrdSpecResponse.class);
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
