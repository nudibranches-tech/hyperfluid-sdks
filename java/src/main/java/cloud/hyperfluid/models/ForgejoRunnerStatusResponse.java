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
 * Lifecycle status of the Forgejo runner, derived from <code>ForgejoRunnerStatus</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ForgejoRunnerStatusResponse {
    @JsonProperty("effective_egress_fqdns")
    private List<String> effectiveEgressFqdns;

    @JsonProperty("egress_observed_generation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> egressObservedGeneration = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("observed_pod")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> observedPod = JsonField.missing();

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phase = JsonField.missing();

    @JsonProperty("registered")
    private Boolean registered;

    @JsonProperty("unresolved_allowlists")
    private List<String> unresolvedAllowlists;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ForgejoRunnerStatusResponse() {}

    private ForgejoRunnerStatusResponse(Builder builder) {
        this.effectiveEgressFqdns = Utils.copyList(builder.effectiveEgressFqdns);
        this.egressObservedGeneration = builder.egressObservedGeneration;
        this.message = builder.message;
        this.observedPod = builder.observedPod;
        this.phase = builder.phase;
        this.registered = builder.registered;
        this.unresolvedAllowlists = Utils.copyList(builder.unresolvedAllowlists);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ForgejoRunnerStatusResponse}.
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
        builder.effectiveEgressFqdns = Utils.mutableList(effectiveEgressFqdns);
        builder.egressObservedGeneration = egressObservedGeneration;
        builder.message = message;
        builder.observedPod = observedPod;
        builder.phase = phase;
        builder.registered = registered;
        builder.unresolvedAllowlists = Utils.mutableList(unresolvedAllowlists);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Every FQDN the runner's network policy currently allows: registry hosts, extra FQDNs and the
     * resolved allow-lists.
     *
     * @return the value, never null
     */
    public List<String> effectiveEgressFqdns() {
        return Utils.required(effectiveEgressFqdns, "effective_egress_fqdns");
    }

    /**
     * CR generation the network policy was last rendered from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> egressObservedGeneration() {
        return egressObservedGeneration.asOptional();
    }

    /**
     * Human-readable status message (last error or transition reason).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Name of the Pod currently managed by the operator. <code>null</code> before the Pod is
     * created or after it is deleted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> observedPod() {
        return observedPod.asOptional();
    }

    /**
     * Current lifecycle phase string (<code>"Pending"</code>, <code>"Provisioning"</code>, <code>
     * "Registering"</code>, <code>"Running"</code>, <code>"Failed"</code>). <code>null</code>
     * before the operator acts on the CR.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phase() {
        return phase.asOptional();
    }

    /**
     * Whether the runner has successfully registered with its Forgejo instance.
     *
     * @return the value, never null
     */
    public Boolean registered() {
        return Utils.required(registered, "registered");
    }

    /**
     * Names from <code>allowlists</code> that could not be resolved on the most recent reconcile —
     * a dangling reference (the <code>EgressAllowlist</code> was deleted or never existed in this
     * harbor). Non-empty means the runner's egress policy is narrower than <code>allowlists</code>
     * implies.
     *
     * @return the value, never null
     */
    public List<String> unresolvedAllowlists() {
        return Utils.required(unresolvedAllowlists, "unresolved_allowlists");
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
        ForgejoRunnerStatusResponse that = (ForgejoRunnerStatusResponse) o;
        return Objects.equals(effectiveEgressFqdns, that.effectiveEgressFqdns)
                && Objects.equals(egressObservedGeneration, that.egressObservedGeneration)
                && Objects.equals(message, that.message)
                && Objects.equals(observedPod, that.observedPod)
                && Objects.equals(phase, that.phase)
                && Objects.equals(registered, that.registered)
                && Objects.equals(unresolvedAllowlists, that.unresolvedAllowlists)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                effectiveEgressFqdns,
                egressObservedGeneration,
                message,
                observedPod,
                phase,
                registered,
                unresolvedAllowlists,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ForgejoRunnerStatusResponse{"
                + "effectiveEgressFqdns="
                + effectiveEgressFqdns
                + ", egressObservedGeneration="
                + egressObservedGeneration
                + ", message="
                + message
                + ", observedPod="
                + observedPod
                + ", phase="
                + phase
                + ", registered="
                + registered
                + ", unresolvedAllowlists="
                + unresolvedAllowlists
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ForgejoRunnerStatusResponse}. */
    public static final class Builder {
        private List<String> effectiveEgressFqdns;
        private JsonField<Long> egressObservedGeneration = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private JsonField<String> observedPod = JsonField.missing();
        private JsonField<String> phase = JsonField.missing();
        private Boolean registered;
        private List<String> unresolvedAllowlists;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Every FQDN the runner's network policy currently allows: registry hosts, extra FQDNs and
         * the resolved allow-lists.
         *
         * @param effectiveEgressFqdns the value
         * @return this builder
         */
        public Builder effectiveEgressFqdns(List<String> effectiveEgressFqdns) {
            this.effectiveEgressFqdns = Utils.mutableList(effectiveEgressFqdns);
            return this;
        }

        /**
         * Adds an item to {@code effective_egress_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEffectiveEgressFqdnsItem(String item) {
            if (this.effectiveEgressFqdns == null) {
                this.effectiveEgressFqdns = new ArrayList<>();
            }
            this.effectiveEgressFqdns.add(item);
            return this;
        }

        /**
         * CR generation the network policy was last rendered from.
         *
         * @param egressObservedGeneration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressObservedGeneration(Long egressObservedGeneration) {
            this.egressObservedGeneration = JsonField.ofNullable(egressObservedGeneration);
            return this;
        }

        /**
         * Human-readable status message (last error or transition reason).
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Name of the Pod currently managed by the operator. <code>null</code> before the Pod is
         * created or after it is deleted.
         *
         * @param observedPod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder observedPod(String observedPod) {
            this.observedPod = JsonField.ofNullable(observedPod);
            return this;
        }

        /**
         * Current lifecycle phase string (<code>"Pending"</code>, <code>"Provisioning"</code>,
         * <code>"Registering"</code>, <code>"Running"</code>, <code>"Failed"</code>). <code>null
         * </code> before the operator acts on the CR.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = JsonField.ofNullable(phase);
            return this;
        }

        /**
         * Whether the runner has successfully registered with its Forgejo instance.
         *
         * @param registered the value
         * @return this builder
         */
        public Builder registered(Boolean registered) {
            this.registered = registered;
            return this;
        }

        /**
         * Names from <code>allowlists</code> that could not be resolved on the most recent
         * reconcile — a dangling reference (the <code>EgressAllowlist</code> was deleted or never
         * existed in this harbor). Non-empty means the runner's egress policy is narrower than
         * <code>allowlists</code> implies.
         *
         * @param unresolvedAllowlists the value
         * @return this builder
         */
        public Builder unresolvedAllowlists(List<String> unresolvedAllowlists) {
            this.unresolvedAllowlists = Utils.mutableList(unresolvedAllowlists);
            return this;
        }

        /**
         * Adds an item to {@code unresolved_allowlists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUnresolvedAllowlistsItem(String item) {
            if (this.unresolvedAllowlists == null) {
                this.unresolvedAllowlists = new ArrayList<>();
            }
            this.unresolvedAllowlists.add(item);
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
         * The {@code ForgejoRunnerStatusResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ForgejoRunnerStatusResponse build() {
            Utils.checkRequired(effectiveEgressFqdns, "effective_egress_fqdns");
            Utils.checkRequired(registered, "registered");
            Utils.checkRequired(unresolvedAllowlists, "unresolved_allowlists");
            return new ForgejoRunnerStatusResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ForgejoRunnerStatusResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ForgejoRunnerStatusResponse fromJson(String json) {
        return Utils.parse(json, ForgejoRunnerStatusResponse.class);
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
