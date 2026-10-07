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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DeclaredNetwork {
    @JsonProperty("egress_policy")
    private Boolean egressPolicy;

    @JsonProperty("exposed")
    private Boolean exposed;

    @JsonProperty("exposure_hosts")
    private List<String> exposureHosts;

    @JsonProperty("ingress_policy")
    private Boolean ingressPolicy;

    @JsonProperty("links_in")
    private List<DeclaredLink> linksIn;

    @JsonProperty("links_out")
    private List<DeclaredLink> linksOut;

    @JsonProperty("network_isolation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> networkIsolation = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DeclaredNetwork() {}

    private DeclaredNetwork(Builder builder) {
        this.egressPolicy = builder.egressPolicy;
        this.exposed = builder.exposed;
        this.exposureHosts = Utils.copyList(builder.exposureHosts);
        this.ingressPolicy = builder.ingressPolicy;
        this.linksIn = Utils.copyList(builder.linksIn);
        this.linksOut = Utils.copyList(builder.linksOut);
        this.networkIsolation = builder.networkIsolation;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DeclaredNetwork}.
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
        builder.egressPolicy = egressPolicy;
        builder.exposed = exposed;
        builder.exposureHosts = Utils.mutableList(exposureHosts);
        builder.ingressPolicy = ingressPolicy;
        builder.linksIn = Utils.mutableList(linksIn);
        builder.linksOut = Utils.mutableList(linksOut);
        builder.networkIsolation = networkIsolation;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code egress_policy} property.
     *
     * @return the value, never null
     */
    public Boolean egressPolicy() {
        return Utils.required(egressPolicy, "egress_policy");
    }

    /**
     * The {@code exposed} property.
     *
     * @return the value, never null
     */
    public Boolean exposed() {
        return Utils.required(exposed, "exposed");
    }

    /**
     * The {@code exposure_hosts} property.
     *
     * @return the value, never null
     */
    public List<String> exposureHosts() {
        return Utils.required(exposureHosts, "exposure_hosts");
    }

    /**
     * The {@code ingress_policy} property.
     *
     * @return the value, never null
     */
    public Boolean ingressPolicy() {
        return Utils.required(ingressPolicy, "ingress_policy");
    }

    /**
     * The {@code links_in} property.
     *
     * @return the value, never null
     */
    public List<DeclaredLink> linksIn() {
        return Utils.required(linksIn, "links_in");
    }

    /**
     * The {@code links_out} property.
     *
     * @return the value, never null
     */
    public List<DeclaredLink> linksOut() {
        return Utils.required(linksOut, "links_out");
    }

    /**
     * The {@code network_isolation} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> networkIsolation() {
        return networkIsolation.asOptional();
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
        DeclaredNetwork that = (DeclaredNetwork) o;
        return Objects.equals(egressPolicy, that.egressPolicy)
                && Objects.equals(exposed, that.exposed)
                && Objects.equals(exposureHosts, that.exposureHosts)
                && Objects.equals(ingressPolicy, that.ingressPolicy)
                && Objects.equals(linksIn, that.linksIn)
                && Objects.equals(linksOut, that.linksOut)
                && Objects.equals(networkIsolation, that.networkIsolation)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                egressPolicy,
                exposed,
                exposureHosts,
                ingressPolicy,
                linksIn,
                linksOut,
                networkIsolation,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DeclaredNetwork{"
                + "egressPolicy="
                + egressPolicy
                + ", exposed="
                + exposed
                + ", exposureHosts="
                + exposureHosts
                + ", ingressPolicy="
                + ingressPolicy
                + ", linksIn="
                + linksIn
                + ", linksOut="
                + linksOut
                + ", networkIsolation="
                + networkIsolation
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DeclaredNetwork}. */
    public static final class Builder {
        private Boolean egressPolicy;
        private Boolean exposed;
        private List<String> exposureHosts;
        private Boolean ingressPolicy;
        private List<DeclaredLink> linksIn;
        private List<DeclaredLink> linksOut;
        private JsonField<String> networkIsolation = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code egress_policy} property.
         *
         * @param egressPolicy the value
         * @return this builder
         */
        public Builder egressPolicy(Boolean egressPolicy) {
            this.egressPolicy = egressPolicy;
            return this;
        }

        /**
         * The {@code exposed} property.
         *
         * @param exposed the value
         * @return this builder
         */
        public Builder exposed(Boolean exposed) {
            this.exposed = exposed;
            return this;
        }

        /**
         * The {@code exposure_hosts} property.
         *
         * @param exposureHosts the value
         * @return this builder
         */
        public Builder exposureHosts(List<String> exposureHosts) {
            this.exposureHosts = Utils.mutableList(exposureHosts);
            return this;
        }

        /**
         * Adds an item to {@code exposure_hosts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExposureHostsItem(String item) {
            if (this.exposureHosts == null) {
                this.exposureHosts = new ArrayList<>();
            }
            this.exposureHosts.add(item);
            return this;
        }

        /**
         * The {@code ingress_policy} property.
         *
         * @param ingressPolicy the value
         * @return this builder
         */
        public Builder ingressPolicy(Boolean ingressPolicy) {
            this.ingressPolicy = ingressPolicy;
            return this;
        }

        /**
         * The {@code links_in} property.
         *
         * @param linksIn the value
         * @return this builder
         */
        public Builder linksIn(List<DeclaredLink> linksIn) {
            this.linksIn = Utils.mutableList(linksIn);
            return this;
        }

        /**
         * Adds an item to {@code links_in}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinksInItem(DeclaredLink item) {
            if (this.linksIn == null) {
                this.linksIn = new ArrayList<>();
            }
            this.linksIn.add(item);
            return this;
        }

        /**
         * The {@code links_out} property.
         *
         * @param linksOut the value
         * @return this builder
         */
        public Builder linksOut(List<DeclaredLink> linksOut) {
            this.linksOut = Utils.mutableList(linksOut);
            return this;
        }

        /**
         * Adds an item to {@code links_out}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinksOutItem(DeclaredLink item) {
            if (this.linksOut == null) {
                this.linksOut = new ArrayList<>();
            }
            this.linksOut.add(item);
            return this;
        }

        /**
         * The {@code network_isolation} property.
         *
         * @param networkIsolation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder networkIsolation(String networkIsolation) {
            this.networkIsolation = JsonField.ofNullable(networkIsolation);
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
         * The {@code DeclaredNetwork}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DeclaredNetwork build() {
            Utils.checkRequired(egressPolicy, "egress_policy");
            Utils.checkRequired(exposed, "exposed");
            Utils.checkRequired(exposureHosts, "exposure_hosts");
            Utils.checkRequired(ingressPolicy, "ingress_policy");
            Utils.checkRequired(linksIn, "links_in");
            Utils.checkRequired(linksOut, "links_out");
            return new DeclaredNetwork(this);
        }
    }

    /**
     * Parse {@code json} as {@code DeclaredNetwork}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DeclaredNetwork fromJson(String json) {
        return Utils.parse(json, DeclaredNetwork.class);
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
