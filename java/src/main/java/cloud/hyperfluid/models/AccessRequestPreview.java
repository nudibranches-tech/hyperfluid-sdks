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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * What opening a request would do, without opening it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestPreview {
    @JsonProperty("already_held")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> alreadyHeld = JsonField.missing();

    @JsonProperty("approver_group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ApproverGroup> approverGroup = JsonField.missing();

    @JsonProperty("approver_names")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<PersonRef>> approverNames = JsonField.missing();

    @JsonProperty("eligible_approvers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> eligibleApprovers = JsonField.missing();

    @JsonProperty("grant_ends_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> grantEndsAt = JsonField.missing();

    @JsonProperty("keys")
    private List<String> keys;

    @JsonProperty("open_request_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> openRequestId = JsonField.missing();

    @JsonProperty("outcome")
    private PreviewOutcome outcome;

    @JsonProperty("refusal_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> refusalCode = JsonField.missing();

    @JsonProperty("required_approvals")
    private Integer requiredApprovals;

    @JsonProperty("rule_key")
    private ApprovalRuleKey ruleKey;

    @JsonProperty("sensitive_reasons")
    private List<RiskTag> sensitiveReasons;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestPreview() {}

    private AccessRequestPreview(Builder builder) {
        this.alreadyHeld = builder.alreadyHeld.map(Utils::copyList);
        this.approverGroup = builder.approverGroup;
        this.approverNames = builder.approverNames.map(Utils::copyList);
        this.eligibleApprovers = builder.eligibleApprovers;
        this.grantEndsAt = builder.grantEndsAt;
        this.keys = Utils.copyList(builder.keys);
        this.openRequestId = builder.openRequestId;
        this.outcome = builder.outcome;
        this.refusalCode = builder.refusalCode;
        this.requiredApprovals = builder.requiredApprovals;
        this.ruleKey = builder.ruleKey;
        this.sensitiveReasons = Utils.copyList(builder.sensitiveReasons);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestPreview}.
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
        builder.alreadyHeld = alreadyHeld.map(Utils::mutableList);
        builder.approverGroup = approverGroup;
        builder.approverNames = approverNames.map(Utils::mutableList);
        builder.eligibleApprovers = eligibleApprovers;
        builder.grantEndsAt = grantEndsAt;
        builder.keys = Utils.mutableList(keys);
        builder.openRequestId = openRequestId;
        builder.outcome = outcome;
        builder.refusalCode = refusalCode;
        builder.requiredApprovals = requiredApprovals;
        builder.ruleKey = ruleKey;
        builder.sensitiveReasons = Utils.mutableList(sensitiveReasons);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The keys you already hold for the scope and the length asked. Absent on an environment you
     * cannot read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> alreadyHeld() {
        return alreadyHeld.asOptional();
    }

    /**
     * The {@code approver_group} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ApproverGroup> approverGroup() {
        return approverGroup.asOptional();
    }

    /**
     * Who would decide it, by name: only for ordinary access on an environment (or the whole
     * organization) you can read, when the organization lets it. Never an address.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<PersonRef>> approverNames() {
        return approverNames.asOptional();
    }

    /**
     * Members other than you who could approve it: 0, 1, 2, or 3 for "3 or more". Counted at the
     * chip duration (1, 8, 24, 168 or 720 hours) at or above the one asked. Absent on an
     * environment you cannot read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> eligibleApprovers() {
        return eligibleApprovers.asOptional();
    }

    /**
     * When the access would end, for a request with a duration. Absent on an environment you cannot
     * read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> grantEndsAt() {
        return grantEndsAt.asOptional();
    }

    /**
     * The permission keys the request would confer.
     *
     * @return the value, never null
     */
    public List<String> keys() {
        return Utils.required(keys, "keys");
    }

    /**
     * Your own open request that an <code>already_open</code> or <code>different_open</code>
     * outcome points at.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> openRequestId() {
        return openRequestId.asOptional();
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public PreviewOutcome outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The machine-readable reason, for <code>refused</code> and for the outcomes that stand for an
     * error of <code>create</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> refusalCode() {
        return refusalCode.asOptional();
    }

    /**
     * Approvers the request would need.
     *
     * @return the value, never null
     */
    public Integer requiredApprovals() {
        return Utils.required(requiredApprovals, "required_approvals");
    }

    /**
     * The {@code rule_key} property.
     *
     * @return the value, never null
     */
    public ApprovalRuleKey ruleKey() {
        return Utils.required(ruleKey, "rule_key");
    }

    /**
     * Why the request counts as sensitive: the risks of the keys it asks for.
     *
     * @return the value, never null
     */
    public List<RiskTag> sensitiveReasons() {
        return Utils.required(sensitiveReasons, "sensitive_reasons");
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
        AccessRequestPreview that = (AccessRequestPreview) o;
        return Objects.equals(alreadyHeld, that.alreadyHeld)
                && Objects.equals(approverGroup, that.approverGroup)
                && Objects.equals(approverNames, that.approverNames)
                && Objects.equals(eligibleApprovers, that.eligibleApprovers)
                && Objects.equals(grantEndsAt, that.grantEndsAt)
                && Objects.equals(keys, that.keys)
                && Objects.equals(openRequestId, that.openRequestId)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(refusalCode, that.refusalCode)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(ruleKey, that.ruleKey)
                && Objects.equals(sensitiveReasons, that.sensitiveReasons)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alreadyHeld,
                approverGroup,
                approverNames,
                eligibleApprovers,
                grantEndsAt,
                keys,
                openRequestId,
                outcome,
                refusalCode,
                requiredApprovals,
                ruleKey,
                sensitiveReasons,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestPreview{"
                + "alreadyHeld="
                + alreadyHeld
                + ", approverGroup="
                + approverGroup
                + ", approverNames="
                + approverNames
                + ", eligibleApprovers="
                + eligibleApprovers
                + ", grantEndsAt="
                + grantEndsAt
                + ", keys="
                + keys
                + ", openRequestId="
                + openRequestId
                + ", outcome="
                + outcome
                + ", refusalCode="
                + refusalCode
                + ", requiredApprovals="
                + requiredApprovals
                + ", ruleKey="
                + ruleKey
                + ", sensitiveReasons="
                + sensitiveReasons
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestPreview}. */
    public static final class Builder {
        private JsonField<List<String>> alreadyHeld = JsonField.missing();
        private JsonField<ApproverGroup> approverGroup = JsonField.missing();
        private JsonField<List<PersonRef>> approverNames = JsonField.missing();
        private JsonField<Integer> eligibleApprovers = JsonField.missing();
        private JsonField<OffsetDateTime> grantEndsAt = JsonField.missing();
        private List<String> keys;
        private JsonField<UUID> openRequestId = JsonField.missing();
        private PreviewOutcome outcome;
        private JsonField<String> refusalCode = JsonField.missing();
        private Integer requiredApprovals;
        private ApprovalRuleKey ruleKey;
        private List<RiskTag> sensitiveReasons;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The keys you already hold for the scope and the length asked. Absent on an environment
         * you cannot read.
         *
         * @param alreadyHeld the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder alreadyHeld(List<String> alreadyHeld) {
            this.alreadyHeld = JsonField.ofNullable(Utils.mutableList(alreadyHeld));
            return this;
        }

        /**
         * Adds an item to {@code already_held}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAlreadyHeldItem(String item) {
            List<String> items = this.alreadyHeld.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.alreadyHeld = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code approver_group} property.
         *
         * @param approverGroup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder approverGroup(ApproverGroup approverGroup) {
            this.approverGroup = JsonField.ofNullable(approverGroup);
            return this;
        }

        /**
         * Who would decide it, by name: only for ordinary access on an environment (or the whole
         * organization) you can read, when the organization lets it. Never an address.
         *
         * @param approverNames the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder approverNames(List<PersonRef> approverNames) {
            this.approverNames = JsonField.ofNullable(Utils.mutableList(approverNames));
            return this;
        }

        /**
         * Adds an item to {@code approver_names}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addApproverNamesItem(PersonRef item) {
            List<PersonRef> items = this.approverNames.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.approverNames = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Members other than you who could approve it: 0, 1, 2, or 3 for "3 or more". Counted at
         * the chip duration (1, 8, 24, 168 or 720 hours) at or above the one asked. Absent on an
         * environment you cannot read.
         *
         * @param eligibleApprovers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder eligibleApprovers(Integer eligibleApprovers) {
            this.eligibleApprovers = JsonField.ofNullable(eligibleApprovers);
            return this;
        }

        /**
         * When the access would end, for a request with a duration. Absent on an environment you
         * cannot read.
         *
         * @param grantEndsAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grantEndsAt(OffsetDateTime grantEndsAt) {
            this.grantEndsAt = JsonField.ofNullable(grantEndsAt);
            return this;
        }

        /**
         * The permission keys the request would confer.
         *
         * @param keys the value
         * @return this builder
         */
        public Builder keys(List<String> keys) {
            this.keys = Utils.mutableList(keys);
            return this;
        }

        /**
         * Adds an item to {@code keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeysItem(String item) {
            if (this.keys == null) {
                this.keys = new ArrayList<>();
            }
            this.keys.add(item);
            return this;
        }

        /**
         * Your own open request that an <code>already_open</code> or <code>different_open</code>
         * outcome points at.
         *
         * @param openRequestId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder openRequestId(UUID openRequestId) {
            this.openRequestId = JsonField.ofNullable(openRequestId);
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(PreviewOutcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The machine-readable reason, for <code>refused</code> and for the outcomes that stand for
         * an error of <code>create</code>.
         *
         * @param refusalCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refusalCode(String refusalCode) {
            this.refusalCode = JsonField.ofNullable(refusalCode);
            return this;
        }

        /**
         * Approvers the request would need.
         *
         * @param requiredApprovals the value
         * @return this builder
         */
        public Builder requiredApprovals(Integer requiredApprovals) {
            this.requiredApprovals = requiredApprovals;
            return this;
        }

        /**
         * The {@code rule_key} property.
         *
         * @param ruleKey the value
         * @return this builder
         */
        public Builder ruleKey(ApprovalRuleKey ruleKey) {
            this.ruleKey = ruleKey;
            return this;
        }

        /**
         * Why the request counts as sensitive: the risks of the keys it asks for.
         *
         * @param sensitiveReasons the value
         * @return this builder
         */
        public Builder sensitiveReasons(List<RiskTag> sensitiveReasons) {
            this.sensitiveReasons = Utils.mutableList(sensitiveReasons);
            return this;
        }

        /**
         * Adds an item to {@code sensitive_reasons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSensitiveReasonsItem(RiskTag item) {
            if (this.sensitiveReasons == null) {
                this.sensitiveReasons = new ArrayList<>();
            }
            this.sensitiveReasons.add(item);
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
         * The {@code AccessRequestPreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestPreview build() {
            Utils.checkRequired(keys, "keys");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(requiredApprovals, "required_approvals");
            Utils.checkRequired(ruleKey, "rule_key");
            Utils.checkRequired(sensitiveReasons, "sensitive_reasons");
            return new AccessRequestPreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestPreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestPreview fromJson(String json) {
        return Utils.parse(json, AccessRequestPreview.class);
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
