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
 * Observed state of one attachment (<code>status.externalNetworks[]</code>), written by the
 * platform only.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExternalNetworkAttachmentStatus {
    @JsonProperty("conditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<Map<String, Object>>> conditions = JsonField.missing();

    @JsonProperty("network")
    private String network;

    @JsonProperty("pods")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ExternalNetworkPodAddress>> pods = JsonField.missing();

    @JsonProperty("range")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> range = JsonField.missing();

    @JsonProperty("rulesDigest")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rulesDigest = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExternalNetworkAttachmentStatus() {}

    private ExternalNetworkAttachmentStatus(Builder builder) {
        this.conditions = builder.conditions.map(Utils::copyList);
        this.network = builder.network;
        this.pods = builder.pods.map(Utils::copyList);
        this.range = builder.range;
        this.rulesDigest = builder.rulesDigest;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExternalNetworkAttachmentStatus}.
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
        builder.conditions = conditions.map(Utils::mutableList);
        builder.network = network;
        builder.pods = pods.map(Utils::mutableList);
        builder.range = range;
        builder.rulesDigest = rulesDigest;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>Attached</code>: whether the app is attached to the network. Its reason says why it is
     * not, such as <code>NetworkNotFound</code>, <code>EnvironmentNotAllowed</code>, <code>
     * DestinationNotOffered</code> or <code>RangeExhausted</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<Map<String, Object>>> conditions() {
        return conditions.asOptional();
    }

    /**
     * The {@code network} property.
     *
     * @return the value, never null
     */
    public String network() {
        return Utils.required(network, "network");
    }

    /**
     * Pods holding an address, as the agent's leases report.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ExternalNetworkPodAddress>> pods() {
        return pods.asOptional();
    }

    /**
     * The CIDR carved for the app. Absent until an allocation exists.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> range() {
        return range.asOptional();
    }

    /**
     * Digest of the rules rendered in the NAD (<code>sha256:&lt;hex&gt;</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rulesDigest() {
        return rulesDigest.asOptional();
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
        ExternalNetworkAttachmentStatus that = (ExternalNetworkAttachmentStatus) o;
        return Objects.equals(conditions, that.conditions)
                && Objects.equals(network, that.network)
                && Objects.equals(pods, that.pods)
                && Objects.equals(range, that.range)
                && Objects.equals(rulesDigest, that.rulesDigest)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(conditions, network, pods, range, rulesDigest, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExternalNetworkAttachmentStatus{"
                + "conditions="
                + conditions
                + ", network="
                + network
                + ", pods="
                + pods
                + ", range="
                + range
                + ", rulesDigest="
                + rulesDigest
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExternalNetworkAttachmentStatus}. */
    public static final class Builder {
        private JsonField<List<Map<String, Object>>> conditions = JsonField.missing();
        private String network;
        private JsonField<List<ExternalNetworkPodAddress>> pods = JsonField.missing();
        private JsonField<String> range = JsonField.missing();
        private JsonField<String> rulesDigest = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>Attached</code>: whether the app is attached to the network. Its reason says why it
         * is not, such as <code>NetworkNotFound</code>, <code>EnvironmentNotAllowed</code>, <code>
         * DestinationNotOffered</code> or <code>RangeExhausted</code>.
         *
         * @param conditions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder conditions(List<Map<String, Object>> conditions) {
            this.conditions = JsonField.ofNullable(Utils.mutableList(conditions));
            return this;
        }

        /**
         * Adds an item to {@code conditions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConditionsItem(Map<String, Object> item) {
            List<Map<String, Object>> items = this.conditions.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.conditions = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code network} property.
         *
         * @param network the value
         * @return this builder
         */
        public Builder network(String network) {
            this.network = network;
            return this;
        }

        /**
         * Pods holding an address, as the agent's leases report.
         *
         * @param pods the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pods(List<ExternalNetworkPodAddress> pods) {
            this.pods = JsonField.ofNullable(Utils.mutableList(pods));
            return this;
        }

        /**
         * Adds an item to {@code pods}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPodsItem(ExternalNetworkPodAddress item) {
            List<ExternalNetworkPodAddress> items = this.pods.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.pods = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The CIDR carved for the app. Absent until an allocation exists.
         *
         * @param range the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder range(String range) {
            this.range = JsonField.ofNullable(range);
            return this;
        }

        /**
         * Digest of the rules rendered in the NAD (<code>sha256:&lt;hex&gt;</code>).
         *
         * @param rulesDigest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rulesDigest(String rulesDigest) {
            this.rulesDigest = JsonField.ofNullable(rulesDigest);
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
         * The {@code ExternalNetworkAttachmentStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExternalNetworkAttachmentStatus build() {
            Utils.checkRequired(network, "network");
            return new ExternalNetworkAttachmentStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExternalNetworkAttachmentStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExternalNetworkAttachmentStatus fromJson(String json) {
        return Utils.parse(json, ExternalNetworkAttachmentStatus.class);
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
