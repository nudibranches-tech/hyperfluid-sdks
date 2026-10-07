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
 * A ServiceLink edge, as surfaced on a workload's declared network view.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DeclaredLink {
    @JsonProperty("name")
    private String name;

    @JsonProperty("peer_kind")
    private WorkloadKind peerKind;

    @JsonProperty("peer_name")
    private String peerName;

    @JsonProperty("ports")
    private List<ServiceLinkPort> ports;

    @JsonProperty("ready")
    private Boolean ready;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DeclaredLink() {}

    private DeclaredLink(Builder builder) {
        this.name = builder.name;
        this.peerKind = builder.peerKind;
        this.peerName = builder.peerName;
        this.ports = Utils.copyList(builder.ports);
        this.ready = builder.ready;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DeclaredLink}.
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
        builder.name = name;
        builder.peerKind = peerKind;
        builder.peerName = peerName;
        builder.ports = Utils.mutableList(ports);
        builder.ready = ready;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code peer_kind} property.
     *
     * @return the value, never null
     */
    public WorkloadKind peerKind() {
        return Utils.required(peerKind, "peer_kind");
    }

    /**
     * The {@code peer_name} property.
     *
     * @return the value, never null
     */
    public String peerName() {
        return Utils.required(peerName, "peer_name");
    }

    /**
     * The {@code ports} property.
     *
     * @return the value, never null
     */
    public List<ServiceLinkPort> ports() {
        return Utils.required(ports, "ports");
    }

    /**
     * The {@code ready} property.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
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
        DeclaredLink that = (DeclaredLink) o;
        return Objects.equals(name, that.name)
                && Objects.equals(peerKind, that.peerKind)
                && Objects.equals(peerName, that.peerName)
                && Objects.equals(ports, that.ports)
                && Objects.equals(ready, that.ready)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, peerKind, peerName, ports, ready, additionalProperties);
    }

    @Override
    public String toString() {
        return "DeclaredLink{"
                + "name="
                + name
                + ", peerKind="
                + peerKind
                + ", peerName="
                + peerName
                + ", ports="
                + ports
                + ", ready="
                + ready
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DeclaredLink}. */
    public static final class Builder {
        private String name;
        private WorkloadKind peerKind;
        private String peerName;
        private List<ServiceLinkPort> ports;
        private Boolean ready;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code peer_kind} property.
         *
         * @param peerKind the value
         * @return this builder
         */
        public Builder peerKind(WorkloadKind peerKind) {
            this.peerKind = peerKind;
            return this;
        }

        /**
         * The {@code peer_name} property.
         *
         * @param peerName the value
         * @return this builder
         */
        public Builder peerName(String peerName) {
            this.peerName = peerName;
            return this;
        }

        /**
         * The {@code ports} property.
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
         * The {@code ready} property.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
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
         * The {@code DeclaredLink}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DeclaredLink build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(peerKind, "peer_kind");
            Utils.checkRequired(peerName, "peer_name");
            Utils.checkRequired(ports, "ports");
            Utils.checkRequired(ready, "ready");
            return new DeclaredLink(this);
        }
    }

    /**
     * Parse {@code json} as {@code DeclaredLink}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DeclaredLink fromJson(String json) {
        return Utils.parse(json, DeclaredLink.class);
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
