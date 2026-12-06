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
 * What approving a request would do, and what the viewer needs to know to decide it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestImpact {
    @JsonProperty("eligibility_basis")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EligibilityBasis> eligibilityBasis = JsonField.missing();

    @JsonProperty("extension")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ExtensionChain> extension = JsonField.missing();

    @JsonProperty("holders_here")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<HoldersSummary> holdersHere = JsonField.missing();

    @JsonProperty("impact_hash")
    private String impactHash;

    @JsonProperty("keys")
    private List<ImpactKey> keys;

    @JsonProperty("reciprocity_30d")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> reciprocity30d = JsonField.missing();

    @JsonProperty("requester_holds_role")
    private Boolean requesterHoldsRole;

    @JsonProperty("role_grew_since_asked")
    private Boolean roleGrewSinceAsked;

    @JsonProperty("roles_are_live")
    private Boolean rolesAreLive;

    @JsonProperty("rule")
    private RuleSummary rule;

    @JsonProperty("scope")
    private ImpactScope scope;

    @JsonProperty("service_account")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ServiceAccountImpact> serviceAccount = JsonField.missing();

    @JsonProperty("step_up_max_age_secs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> stepUpMaxAgeSecs = JsonField.missing();

    @JsonProperty("tag_counts")
    private Map<String, Integer> tagCounts;

    @JsonProperty("target_today")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TargetSummary> targetToday = JsonField.missing();

    @JsonProperty("writes")
    private List<PlannedWrite> writes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestImpact() {}

    private AccessRequestImpact(Builder builder) {
        this.eligibilityBasis = builder.eligibilityBasis;
        this.extension = builder.extension;
        this.holdersHere = builder.holdersHere;
        this.impactHash = builder.impactHash;
        this.keys = Utils.copyList(builder.keys);
        this.reciprocity30d = builder.reciprocity30d;
        this.requesterHoldsRole = builder.requesterHoldsRole;
        this.roleGrewSinceAsked = builder.roleGrewSinceAsked;
        this.rolesAreLive = builder.rolesAreLive;
        this.rule = builder.rule;
        this.scope = builder.scope;
        this.serviceAccount = builder.serviceAccount;
        this.stepUpMaxAgeSecs = builder.stepUpMaxAgeSecs;
        this.tagCounts = Utils.copyMap(builder.tagCounts);
        this.targetToday = builder.targetToday;
        this.writes = Utils.copyList(builder.writes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestImpact}.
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
        builder.eligibilityBasis = eligibilityBasis;
        builder.extension = extension;
        builder.holdersHere = holdersHere;
        builder.impactHash = impactHash;
        builder.keys = Utils.mutableList(keys);
        builder.reciprocity30d = reciprocity30d;
        builder.requesterHoldsRole = requesterHoldsRole;
        builder.roleGrewSinceAsked = roleGrewSinceAsked;
        builder.rolesAreLive = rolesAreLive;
        builder.rule = rule;
        builder.scope = scope;
        builder.serviceAccount = serviceAccount;
        builder.stepUpMaxAgeSecs = stepUpMaxAgeSecs;
        builder.tagCounts = Utils.mutableMap(tagCounts);
        builder.targetToday = targetToday;
        builder.writes = Utils.mutableList(writes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code eligibility_basis} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EligibilityBasis> eligibilityBasis() {
        return eligibilityBasis.asOptional();
    }

    /**
     * The {@code extension} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ExtensionChain> extension() {
        return extension.asOptional();
    }

    /**
     * The {@code holders_here} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<HoldersSummary> holdersHere() {
        return holdersHere.asOptional();
    }

    /**
     * A digest of the request and of everything above that a decision rests on, as this viewer is
     * shown it. A decider sends it back with the decision; the decision is refused (<code>
     * IMPACT_CHANGED</code>) when what the request says or what it would do is no longer what
     * produced it. The time-relative end of a planned write and the names of the holders are left
     * out: they move without the request changing.
     *
     * @return the value, never null
     */
    public String impactHash() {
        return Utils.required(impactHash, "impact_hash");
    }

    /**
     * The {@code keys} property.
     *
     * @return the value, never null
     */
    public List<ImpactKey> keys() {
        return Utils.required(keys, "keys");
    }

    /**
     * How many of the viewer's own requests the requester approved in the last 30 days. Only for a
     * viewer who can decide.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> reciprocity30d() {
        return reciprocity30d.asOptional();
    }

    /**
     * A <code>role_change</code> of a role the requester holds themselves: the change widens their
     * own access too.
     *
     * @return the value, never null
     */
    public Boolean requesterHoldsRole() {
        return Utils.required(requesterHoldsRole, "requester_holds_role");
    }

    /**
     * The role gained a permission that makes the request sensitive since it was opened.
     *
     * @return the value, never null
     */
    public Boolean roleGrewSinceAsked() {
        return Utils.required(roleGrewSinceAsked, "role_grew_since_asked");
    }

    /**
     * The request is for a role: later edits of the role apply to the requester.
     *
     * @return the value, never null
     */
    public Boolean rolesAreLive() {
        return Utils.required(rolesAreLive, "roles_are_live");
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, never null
     */
    public RuleSummary rule() {
        return Utils.required(rule, "rule");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public ImpactScope scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * The {@code service_account} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ServiceAccountImpact> serviceAccount() {
        return serviceAccount.asOptional();
    }

    /**
     * How recent the decider's login must be for a decision, in seconds (<code>STEP_UP_REQUIRED
     * </code> otherwise). Absent when the platform asks nothing.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> stepUpMaxAgeSecs() {
        return stepUpMaxAgeSecs.asOptional();
    }

    /**
     * The risk tags of the keys the requester does not hold yet, counted.
     *
     * @return the value, never null
     */
    public Map<String, Integer> tagCounts() {
        return Utils.required(tagCounts, "tag_counts");
    }

    /**
     * The {@code target_today} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TargetSummary> targetToday() {
        return targetToday.asOptional();
    }

    /**
     * Empty once the request is no longer open.
     *
     * @return the value, never null
     */
    public List<PlannedWrite> writes() {
        return Utils.required(writes, "writes");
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
        AccessRequestImpact that = (AccessRequestImpact) o;
        return Objects.equals(eligibilityBasis, that.eligibilityBasis)
                && Objects.equals(extension, that.extension)
                && Objects.equals(holdersHere, that.holdersHere)
                && Objects.equals(impactHash, that.impactHash)
                && Objects.equals(keys, that.keys)
                && Objects.equals(reciprocity30d, that.reciprocity30d)
                && Objects.equals(requesterHoldsRole, that.requesterHoldsRole)
                && Objects.equals(roleGrewSinceAsked, that.roleGrewSinceAsked)
                && Objects.equals(rolesAreLive, that.rolesAreLive)
                && Objects.equals(rule, that.rule)
                && Objects.equals(scope, that.scope)
                && Objects.equals(serviceAccount, that.serviceAccount)
                && Objects.equals(stepUpMaxAgeSecs, that.stepUpMaxAgeSecs)
                && Objects.equals(tagCounts, that.tagCounts)
                && Objects.equals(targetToday, that.targetToday)
                && Objects.equals(writes, that.writes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                eligibilityBasis,
                extension,
                holdersHere,
                impactHash,
                keys,
                reciprocity30d,
                requesterHoldsRole,
                roleGrewSinceAsked,
                rolesAreLive,
                rule,
                scope,
                serviceAccount,
                stepUpMaxAgeSecs,
                tagCounts,
                targetToday,
                writes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestImpact{"
                + "eligibilityBasis="
                + eligibilityBasis
                + ", extension="
                + extension
                + ", holdersHere="
                + holdersHere
                + ", impactHash="
                + impactHash
                + ", keys="
                + keys
                + ", reciprocity30d="
                + reciprocity30d
                + ", requesterHoldsRole="
                + requesterHoldsRole
                + ", roleGrewSinceAsked="
                + roleGrewSinceAsked
                + ", rolesAreLive="
                + rolesAreLive
                + ", rule="
                + rule
                + ", scope="
                + scope
                + ", serviceAccount="
                + serviceAccount
                + ", stepUpMaxAgeSecs="
                + stepUpMaxAgeSecs
                + ", tagCounts="
                + tagCounts
                + ", targetToday="
                + targetToday
                + ", writes="
                + writes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestImpact}. */
    public static final class Builder {
        private JsonField<EligibilityBasis> eligibilityBasis = JsonField.missing();
        private JsonField<ExtensionChain> extension = JsonField.missing();
        private JsonField<HoldersSummary> holdersHere = JsonField.missing();
        private String impactHash;
        private List<ImpactKey> keys;
        private JsonField<Integer> reciprocity30d = JsonField.missing();
        private Boolean requesterHoldsRole;
        private Boolean roleGrewSinceAsked;
        private Boolean rolesAreLive;
        private RuleSummary rule;
        private ImpactScope scope;
        private JsonField<ServiceAccountImpact> serviceAccount = JsonField.missing();
        private JsonField<Integer> stepUpMaxAgeSecs = JsonField.missing();
        private Map<String, Integer> tagCounts;
        private JsonField<TargetSummary> targetToday = JsonField.missing();
        private List<PlannedWrite> writes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code eligibility_basis} property.
         *
         * @param eligibilityBasis the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder eligibilityBasis(EligibilityBasis eligibilityBasis) {
            this.eligibilityBasis = JsonField.ofNullable(eligibilityBasis);
            return this;
        }

        /**
         * The {@code extension} property.
         *
         * @param extension the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder extension(ExtensionChain extension) {
            this.extension = JsonField.ofNullable(extension);
            return this;
        }

        /**
         * The {@code holders_here} property.
         *
         * @param holdersHere the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder holdersHere(HoldersSummary holdersHere) {
            this.holdersHere = JsonField.ofNullable(holdersHere);
            return this;
        }

        /**
         * A digest of the request and of everything above that a decision rests on, as this viewer
         * is shown it. A decider sends it back with the decision; the decision is refused (<code>
         * IMPACT_CHANGED</code>) when what the request says or what it would do is no longer what
         * produced it. The time-relative end of a planned write and the names of the holders are
         * left out: they move without the request changing.
         *
         * @param impactHash the value
         * @return this builder
         */
        public Builder impactHash(String impactHash) {
            this.impactHash = impactHash;
            return this;
        }

        /**
         * The {@code keys} property.
         *
         * @param keys the value
         * @return this builder
         */
        public Builder keys(List<ImpactKey> keys) {
            this.keys = Utils.mutableList(keys);
            return this;
        }

        /**
         * Adds an item to {@code keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeysItem(ImpactKey item) {
            if (this.keys == null) {
                this.keys = new ArrayList<>();
            }
            this.keys.add(item);
            return this;
        }

        /**
         * How many of the viewer's own requests the requester approved in the last 30 days. Only
         * for a viewer who can decide.
         *
         * @param reciprocity30d the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reciprocity30d(Integer reciprocity30d) {
            this.reciprocity30d = JsonField.ofNullable(reciprocity30d);
            return this;
        }

        /**
         * A <code>role_change</code> of a role the requester holds themselves: the change widens
         * their own access too.
         *
         * @param requesterHoldsRole the value
         * @return this builder
         */
        public Builder requesterHoldsRole(Boolean requesterHoldsRole) {
            this.requesterHoldsRole = requesterHoldsRole;
            return this;
        }

        /**
         * The role gained a permission that makes the request sensitive since it was opened.
         *
         * @param roleGrewSinceAsked the value
         * @return this builder
         */
        public Builder roleGrewSinceAsked(Boolean roleGrewSinceAsked) {
            this.roleGrewSinceAsked = roleGrewSinceAsked;
            return this;
        }

        /**
         * The request is for a role: later edits of the role apply to the requester.
         *
         * @param rolesAreLive the value
         * @return this builder
         */
        public Builder rolesAreLive(Boolean rolesAreLive) {
            this.rolesAreLive = rolesAreLive;
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(RuleSummary rule) {
            this.rule = rule;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(ImpactScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The {@code service_account} property.
         *
         * @param serviceAccount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccount(ServiceAccountImpact serviceAccount) {
            this.serviceAccount = JsonField.ofNullable(serviceAccount);
            return this;
        }

        /**
         * How recent the decider's login must be for a decision, in seconds (<code>STEP_UP_REQUIRED
         * </code> otherwise). Absent when the platform asks nothing.
         *
         * @param stepUpMaxAgeSecs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stepUpMaxAgeSecs(Integer stepUpMaxAgeSecs) {
            this.stepUpMaxAgeSecs = JsonField.ofNullable(stepUpMaxAgeSecs);
            return this;
        }

        /**
         * The risk tags of the keys the requester does not hold yet, counted.
         *
         * @param tagCounts the value
         * @return this builder
         */
        public Builder tagCounts(Map<String, Integer> tagCounts) {
            this.tagCounts = Utils.mutableMap(tagCounts);
            return this;
        }

        /**
         * Puts an entry in {@code tag_counts}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putTagCountsItem(String key, Integer item) {
            if (this.tagCounts == null) {
                this.tagCounts = new LinkedHashMap<>();
            }
            this.tagCounts.put(key, item);
            return this;
        }

        /**
         * The {@code target_today} property.
         *
         * @param targetToday the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetToday(TargetSummary targetToday) {
            this.targetToday = JsonField.ofNullable(targetToday);
            return this;
        }

        /**
         * Empty once the request is no longer open.
         *
         * @param writes the value
         * @return this builder
         */
        public Builder writes(List<PlannedWrite> writes) {
            this.writes = Utils.mutableList(writes);
            return this;
        }

        /**
         * Adds an item to {@code writes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWritesItem(PlannedWrite item) {
            if (this.writes == null) {
                this.writes = new ArrayList<>();
            }
            this.writes.add(item);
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
         * The {@code AccessRequestImpact}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestImpact build() {
            Utils.checkRequired(impactHash, "impact_hash");
            Utils.checkRequired(keys, "keys");
            Utils.checkRequired(requesterHoldsRole, "requester_holds_role");
            Utils.checkRequired(roleGrewSinceAsked, "role_grew_since_asked");
            Utils.checkRequired(rolesAreLive, "roles_are_live");
            Utils.checkRequired(rule, "rule");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(tagCounts, "tag_counts");
            Utils.checkRequired(writes, "writes");
            return new AccessRequestImpact(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestImpact}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestImpact fromJson(String json) {
        return Utils.parse(json, AccessRequestImpact.class);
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
