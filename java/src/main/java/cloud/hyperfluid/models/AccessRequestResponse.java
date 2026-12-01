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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestResponse {
    @JsonProperty("approvals")
    private List<ApprovalView> approvals;

    @JsonProperty("can_cancel")
    private Boolean canCancel;

    @JsonProperty("can_decide")
    private Boolean canDecide;

    @JsonProperty("closure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RequestClosure> closure = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("decided_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> decidedAt = JsonField.missing();

    @JsonProperty("decided_by_platform")
    private Boolean decidedByPlatform;

    @JsonProperty("escalated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> escalatedAt = JsonField.missing();

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("folded")
    private Boolean folded;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("justification")
    private String justification;

    @JsonProperty("kind")
    private RequestKind kind;

    @JsonProperty("last_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastError = JsonField.missing();

    @JsonProperty("needs_platform")
    private Boolean needsPlatform;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("payload")
    private RequestPayload payload;

    @JsonProperty("rejection_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rejectionReason = JsonField.missing();

    @JsonProperty("requester")
    private PersonView requester;

    @JsonProperty("required_approvals")
    private Integer requiredApprovals;

    @JsonProperty("result")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> result = JsonField.missing();

    @JsonProperty("rule_key")
    private ApprovalRuleKey ruleKey;

    @JsonProperty("state")
    private RequestState state;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestResponse() {}

    private AccessRequestResponse(Builder builder) {
        this.approvals = Utils.copyList(builder.approvals);
        this.canCancel = builder.canCancel;
        this.canDecide = builder.canDecide;
        this.closure = builder.closure;
        this.createdAt = builder.createdAt;
        this.decidedAt = builder.decidedAt;
        this.decidedByPlatform = builder.decidedByPlatform;
        this.escalatedAt = builder.escalatedAt;
        this.expiresAt = builder.expiresAt;
        this.folded = builder.folded;
        this.id = builder.id;
        this.justification = builder.justification;
        this.kind = builder.kind;
        this.lastError = builder.lastError;
        this.needsPlatform = builder.needsPlatform;
        this.organizationId = builder.organizationId;
        this.payload = builder.payload;
        this.rejectionReason = builder.rejectionReason;
        this.requester = builder.requester;
        this.requiredApprovals = builder.requiredApprovals;
        this.result = builder.result.map(Utils::copyMap);
        this.ruleKey = builder.ruleKey;
        this.state = builder.state;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestResponse}.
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
        builder.approvals = Utils.mutableList(approvals);
        builder.canCancel = canCancel;
        builder.canDecide = canDecide;
        builder.closure = closure;
        builder.createdAt = createdAt;
        builder.decidedAt = decidedAt;
        builder.decidedByPlatform = decidedByPlatform;
        builder.escalatedAt = escalatedAt;
        builder.expiresAt = expiresAt;
        builder.folded = folded;
        builder.id = id;
        builder.justification = justification;
        builder.kind = kind;
        builder.lastError = lastError;
        builder.needsPlatform = needsPlatform;
        builder.organizationId = organizationId;
        builder.payload = payload;
        builder.rejectionReason = rejectionReason;
        builder.requester = requester;
        builder.requiredApprovals = requiredApprovals;
        builder.result = result.map(Utils::mutableMap);
        builder.ruleKey = ruleKey;
        builder.state = state;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approvals} property.
     *
     * @return the value, never null
     */
    public List<ApprovalView> approvals() {
        return Utils.required(approvals, "approvals");
    }

    /**
     * The caller opened it and it still awaits a decision.
     *
     * @return the value, never null
     */
    public Boolean canCancel() {
        return Utils.required(canCancel, "can_cancel");
    }

    /**
     * The caller may approve, reject or retry it.
     *
     * @return the value, never null
     */
    public Boolean canDecide() {
        return Utils.required(canDecide, "can_decide");
    }

    /**
     * The {@code closure} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RequestClosure> closure() {
        return closure.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code decided_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> decidedAt() {
        return decidedAt.asOptional();
    }

    /**
     * The platform team made the decision (approved or rejected it).
     *
     * @return the value, never null
     */
    public Boolean decidedByPlatform() {
        return Utils.required(decidedByPlatform, "decided_by_platform");
    }

    /**
     * The organization's endorsements are in and the platform team decides (or decided) next;
     * absent for a request that never went there.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> escalatedAt() {
        return escalatedAt.asOptional();
    }

    /**
     * When an open request expires (14 days after it was opened).
     *
     * @return the value, never null
     */
    public OffsetDateTime expiresAt() {
        return Utils.required(expiresAt, "expires_at");
    }

    /**
     * An equal request was already open: this is that one.
     *
     * @return the value, never null
     */
    public Boolean folded() {
        return Utils.required(folded, "folded");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code justification} property.
     *
     * @return the value, never null
     */
    public String justification() {
        return Utils.required(justification, "justification");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public RequestKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code last_error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastError() {
        return lastError.asOptional();
    }

    /**
     * The platform team decides it after the organization's endorsements: a product or a quota
     * always, an API key limit when it asks for more than the platform's own ceiling.
     *
     * @return the value, never null
     */
    public Boolean needsPlatform() {
        return Utils.required(needsPlatform, "needs_platform");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code payload} property.
     *
     * @return the value, never null
     */
    public RequestPayload payload() {
        return Utils.required(payload, "payload");
    }

    /**
     * The {@code rejection_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rejectionReason() {
        return rejectionReason.asOptional();
    }

    /**
     * The {@code requester} property.
     *
     * @return the value, never null
     */
    public PersonView requester() {
        return Utils.required(requester, "requester");
    }

    /**
     * Distinct approvers the request needs (the count taken at creation; a decision uses the
     * stricter of it and the rule today).
     *
     * @return the value, never null
     */
    public Integer requiredApprovals() {
        return Utils.required(requiredApprovals, "required_approvals");
    }

    /**
     * What applying it produced, e.g. <code>{"grant_id": ...}</code> or <code>
     * {"already_held": true}</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> result() {
        return result.asOptional();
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
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public RequestState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        AccessRequestResponse that = (AccessRequestResponse) o;
        return Objects.equals(approvals, that.approvals)
                && Objects.equals(canCancel, that.canCancel)
                && Objects.equals(canDecide, that.canDecide)
                && Objects.equals(closure, that.closure)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(decidedAt, that.decidedAt)
                && Objects.equals(decidedByPlatform, that.decidedByPlatform)
                && Objects.equals(escalatedAt, that.escalatedAt)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(folded, that.folded)
                && Objects.equals(id, that.id)
                && Objects.equals(justification, that.justification)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(needsPlatform, that.needsPlatform)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(payload, that.payload)
                && Objects.equals(rejectionReason, that.rejectionReason)
                && Objects.equals(requester, that.requester)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(result, that.result)
                && Objects.equals(ruleKey, that.ruleKey)
                && Objects.equals(state, that.state)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approvals,
                canCancel,
                canDecide,
                closure,
                createdAt,
                decidedAt,
                decidedByPlatform,
                escalatedAt,
                expiresAt,
                folded,
                id,
                justification,
                kind,
                lastError,
                needsPlatform,
                organizationId,
                payload,
                rejectionReason,
                requester,
                requiredApprovals,
                result,
                ruleKey,
                state,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestResponse{"
                + "approvals="
                + approvals
                + ", canCancel="
                + canCancel
                + ", canDecide="
                + canDecide
                + ", closure="
                + closure
                + ", createdAt="
                + createdAt
                + ", decidedAt="
                + decidedAt
                + ", decidedByPlatform="
                + decidedByPlatform
                + ", escalatedAt="
                + escalatedAt
                + ", expiresAt="
                + expiresAt
                + ", folded="
                + folded
                + ", id="
                + id
                + ", justification="
                + justification
                + ", kind="
                + kind
                + ", lastError="
                + lastError
                + ", needsPlatform="
                + needsPlatform
                + ", organizationId="
                + organizationId
                + ", payload="
                + payload
                + ", rejectionReason="
                + rejectionReason
                + ", requester="
                + requester
                + ", requiredApprovals="
                + requiredApprovals
                + ", result="
                + result
                + ", ruleKey="
                + ruleKey
                + ", state="
                + state
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestResponse}. */
    public static final class Builder {
        private List<ApprovalView> approvals;
        private Boolean canCancel;
        private Boolean canDecide;
        private JsonField<RequestClosure> closure = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<OffsetDateTime> decidedAt = JsonField.missing();
        private Boolean decidedByPlatform;
        private JsonField<OffsetDateTime> escalatedAt = JsonField.missing();
        private OffsetDateTime expiresAt;
        private Boolean folded;
        private UUID id;
        private String justification;
        private RequestKind kind;
        private JsonField<String> lastError = JsonField.missing();
        private Boolean needsPlatform;
        private UUID organizationId;
        private RequestPayload payload;
        private JsonField<String> rejectionReason = JsonField.missing();
        private PersonView requester;
        private Integer requiredApprovals;
        private JsonField<Map<String, Object>> result = JsonField.missing();
        private ApprovalRuleKey ruleKey;
        private RequestState state;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approvals} property.
         *
         * @param approvals the value
         * @return this builder
         */
        public Builder approvals(List<ApprovalView> approvals) {
            this.approvals = Utils.mutableList(approvals);
            return this;
        }

        /**
         * Adds an item to {@code approvals}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addApprovalsItem(ApprovalView item) {
            if (this.approvals == null) {
                this.approvals = new ArrayList<>();
            }
            this.approvals.add(item);
            return this;
        }

        /**
         * The caller opened it and it still awaits a decision.
         *
         * @param canCancel the value
         * @return this builder
         */
        public Builder canCancel(Boolean canCancel) {
            this.canCancel = canCancel;
            return this;
        }

        /**
         * The caller may approve, reject or retry it.
         *
         * @param canDecide the value
         * @return this builder
         */
        public Builder canDecide(Boolean canDecide) {
            this.canDecide = canDecide;
            return this;
        }

        /**
         * The {@code closure} property.
         *
         * @param closure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder closure(RequestClosure closure) {
            this.closure = JsonField.ofNullable(closure);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code decided_at} property.
         *
         * @param decidedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decidedAt(OffsetDateTime decidedAt) {
            this.decidedAt = JsonField.ofNullable(decidedAt);
            return this;
        }

        /**
         * The platform team made the decision (approved or rejected it).
         *
         * @param decidedByPlatform the value
         * @return this builder
         */
        public Builder decidedByPlatform(Boolean decidedByPlatform) {
            this.decidedByPlatform = decidedByPlatform;
            return this;
        }

        /**
         * The organization's endorsements are in and the platform team decides (or decided) next;
         * absent for a request that never went there.
         *
         * @param escalatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder escalatedAt(OffsetDateTime escalatedAt) {
            this.escalatedAt = JsonField.ofNullable(escalatedAt);
            return this;
        }

        /**
         * When an open request expires (14 days after it was opened).
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * An equal request was already open: this is that one.
         *
         * @param folded the value
         * @return this builder
         */
        public Builder folded(Boolean folded) {
            this.folded = folded;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code justification} property.
         *
         * @param justification the value
         * @return this builder
         */
        public Builder justification(String justification) {
            this.justification = justification;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(RequestKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code last_error} property.
         *
         * @param lastError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastError(String lastError) {
            this.lastError = JsonField.ofNullable(lastError);
            return this;
        }

        /**
         * The platform team decides it after the organization's endorsements: a product or a quota
         * always, an API key limit when it asks for more than the platform's own ceiling.
         *
         * @param needsPlatform the value
         * @return this builder
         */
        public Builder needsPlatform(Boolean needsPlatform) {
            this.needsPlatform = needsPlatform;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code payload} property.
         *
         * @param payload the value
         * @return this builder
         */
        public Builder payload(RequestPayload payload) {
            this.payload = payload;
            return this;
        }

        /**
         * The {@code rejection_reason} property.
         *
         * @param rejectionReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rejectionReason(String rejectionReason) {
            this.rejectionReason = JsonField.ofNullable(rejectionReason);
            return this;
        }

        /**
         * The {@code requester} property.
         *
         * @param requester the value
         * @return this builder
         */
        public Builder requester(PersonView requester) {
            this.requester = requester;
            return this;
        }

        /**
         * Distinct approvers the request needs (the count taken at creation; a decision uses the
         * stricter of it and the rule today).
         *
         * @param requiredApprovals the value
         * @return this builder
         */
        public Builder requiredApprovals(Integer requiredApprovals) {
            this.requiredApprovals = requiredApprovals;
            return this;
        }

        /**
         * What applying it produced, e.g. <code>{"grant_id": ...}</code> or <code>
         * {"already_held": true}</code>.
         *
         * @param result the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder result(Map<String, Object> result) {
            this.result = JsonField.ofNullable(Utils.mutableMap(result));
            return this;
        }

        /**
         * Puts an entry in {@code result}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putResultItem(String key, Object item) {
            Map<String, Object> items = this.result.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.result = JsonField.ofNullable(items);
            }
            items.put(key, item);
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
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(RequestState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code AccessRequestResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestResponse build() {
            Utils.checkRequired(approvals, "approvals");
            Utils.checkRequired(canCancel, "can_cancel");
            Utils.checkRequired(canDecide, "can_decide");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(decidedByPlatform, "decided_by_platform");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(folded, "folded");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(justification, "justification");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(needsPlatform, "needs_platform");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(payload, "payload");
            Utils.checkRequired(requester, "requester");
            Utils.checkRequired(requiredApprovals, "required_approvals");
            Utils.checkRequired(ruleKey, "rule_key");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(updatedAt, "updated_at");
            return new AccessRequestResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestResponse fromJson(String json) {
        return Utils.parse(json, AccessRequestResponse.class);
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
