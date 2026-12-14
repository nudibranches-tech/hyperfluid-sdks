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
 * Egress an environment's task pods are granted **on top of** the fixed platform baseline
 * (Execution API, object store, Bifrost, DNS). The baseline is not editable and never appears here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AirflowEgressRequest {
    @JsonProperty("allowlists")
    private List<String> allowlists;

    @JsonProperty("fqdns")
    private List<String> fqdns;

    @JsonProperty("hosts")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<AirflowEgressHostRequest>> hosts = JsonField.missing();

    @JsonProperty("in_cluster")
    private List<AirflowInClusterLinkRequest> inCluster;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AirflowEgressRequest() {}

    private AirflowEgressRequest(Builder builder) {
        this.allowlists = Utils.copyList(builder.allowlists);
        this.fqdns = Utils.copyList(builder.fqdns);
        this.hosts = builder.hosts.map(Utils::copyList);
        this.inCluster = Utils.copyList(builder.inCluster);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AirflowEgressRequest}.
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
        builder.allowlists = Utils.mutableList(allowlists);
        builder.fqdns = Utils.mutableList(fqdns);
        builder.hosts = hosts.map(Utils::mutableList);
        builder.inCluster = Utils.mutableList(inCluster);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Names of the harbor's egress allow-lists to attach — the same named lists dev workstations
     * and CI runners attach, managed on the harbor's allow-lists screen. At most <code>
     * MAX_ALLOWLISTS_PER_WORKLOAD</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowlists() {
        return Optional.ofNullable(allowlists);
    }

    /**
     * Public FQDNs task pods may reach on 443 (<code>example.com</code>, <code>*.example.org</code>
     * ). No IP literals, no bare wildcards; at most <code>MAX_ALLOWLIST_FQDNS</code> entries.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> fqdns() {
        return Optional.ofNullable(fqdns);
    }

    /**
     * Public hosts task pods may reach on explicit TCP ports (1 to 5 per host, at most
     * `MAX_EGRESS_HOSTS` hosts). Each entry is refused with `400 egress host refused: `` when its
     * host is not public, names a cluster service or a wildcard-IP DNS service, or a port is one of
     * the abuse ports 25, 23, 135-139, 445, 3389 (the message names the port and why).
     *
     * <p>On a `PATCH`, **absent keeps** the environment's current entries (a client that predates
     * the field never clears them) and `[]` clears them. On a create, absent means none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<AirflowEgressHostRequest>> hosts() {
        return hosts.asOptional();
    }

    /**
     * Same-Harbor services task pods may reach (by kind + name).
     *
     * @return the value, empty when unset
     */
    public Optional<List<AirflowInClusterLinkRequest>> inCluster() {
        return Optional.ofNullable(inCluster);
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
        AirflowEgressRequest that = (AirflowEgressRequest) o;
        return Objects.equals(allowlists, that.allowlists)
                && Objects.equals(fqdns, that.fqdns)
                && Objects.equals(hosts, that.hosts)
                && Objects.equals(inCluster, that.inCluster)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowlists, fqdns, hosts, inCluster, additionalProperties);
    }

    @Override
    public String toString() {
        return "AirflowEgressRequest{"
                + "allowlists="
                + allowlists
                + ", fqdns="
                + fqdns
                + ", hosts="
                + hosts
                + ", inCluster="
                + inCluster
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AirflowEgressRequest}. */
    public static final class Builder {
        private List<String> allowlists;
        private List<String> fqdns;
        private JsonField<List<AirflowEgressHostRequest>> hosts = JsonField.missing();
        private List<AirflowInClusterLinkRequest> inCluster;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Names of the harbor's egress allow-lists to attach — the same named lists dev
         * workstations and CI runners attach, managed on the harbor's allow-lists screen. At most
         * <code>MAX_ALLOWLISTS_PER_WORKLOAD</code>.
         *
         * @param allowlists the value
         * @return this builder
         */
        public Builder allowlists(List<String> allowlists) {
            this.allowlists = Utils.mutableList(allowlists);
            return this;
        }

        /**
         * Adds an item to {@code allowlists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowlistsItem(String item) {
            if (this.allowlists == null) {
                this.allowlists = new ArrayList<>();
            }
            this.allowlists.add(item);
            return this;
        }

        /**
         * Public FQDNs task pods may reach on 443 (<code>example.com</code>, <code>*.example.org
         * </code>). No IP literals, no bare wildcards; at most <code>MAX_ALLOWLIST_FQDNS</code>
         * entries.
         *
         * @param fqdns the value
         * @return this builder
         */
        public Builder fqdns(List<String> fqdns) {
            this.fqdns = Utils.mutableList(fqdns);
            return this;
        }

        /**
         * Adds an item to {@code fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFqdnsItem(String item) {
            if (this.fqdns == null) {
                this.fqdns = new ArrayList<>();
            }
            this.fqdns.add(item);
            return this;
        }

        /**
         * Public hosts task pods may reach on explicit TCP ports (1 to 5 per host, at most
         * `MAX_EGRESS_HOSTS` hosts). Each entry is refused with `400 egress host refused: `` when
         * its host is not public, names a cluster service or a wildcard-IP DNS service, or a port
         * is one of the abuse ports 25, 23, 135-139, 445, 3389 (the message names the port and
         * why).
         *
         * <p>On a `PATCH`, **absent keeps** the environment's current entries (a client that
         * predates the field never clears them) and `[]` clears them. On a create, absent means
         * none.
         *
         * @param hosts the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hosts(List<AirflowEgressHostRequest> hosts) {
            this.hosts = JsonField.ofNullable(Utils.mutableList(hosts));
            return this;
        }

        /**
         * Adds an item to {@code hosts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHostsItem(AirflowEgressHostRequest item) {
            List<AirflowEgressHostRequest> items = this.hosts.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.hosts = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Same-Harbor services task pods may reach (by kind + name).
         *
         * @param inCluster the value
         * @return this builder
         */
        public Builder inCluster(List<AirflowInClusterLinkRequest> inCluster) {
            this.inCluster = Utils.mutableList(inCluster);
            return this;
        }

        /**
         * Adds an item to {@code in_cluster}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInClusterItem(AirflowInClusterLinkRequest item) {
            if (this.inCluster == null) {
                this.inCluster = new ArrayList<>();
            }
            this.inCluster.add(item);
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
         * The {@code AirflowEgressRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AirflowEgressRequest build() {
            return new AirflowEgressRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AirflowEgressRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AirflowEgressRequest fromJson(String json) {
        return Utils.parse(json, AirflowEgressRequest.class);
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
