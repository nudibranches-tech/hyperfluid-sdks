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
    @JsonProperty("applied_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> appliedAt = JsonField.missing();

    @JsonProperty("applied_effect")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AppliedEffect> appliedEffect = JsonField.missing();

    @JsonProperty("approvals")
    private List<ApprovalView> approvals;

    @JsonProperty("approvals_count")
    private Integer approvalsCount;

    @JsonProperty("approver_names")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<PersonRef>> approverNames = JsonField.missing();

    @JsonProperty("asked_payload")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RequestPayload> askedPayload = JsonField.missing();

    @JsonProperty("can_cancel")
    private Boolean canCancel;

    @JsonProperty("can_decide")
    private Boolean canDecide;

    @JsonProperty("can_narrow")
    private Boolean canNarrow;

    @JsonProperty("can_relinquish")
    private Boolean canRelinquish;

    @JsonProperty("can_remind")
    private Boolean canRemind;

    @JsonProperty("can_renew")
    private Boolean canRenew;

    @JsonProperty("channel")
    private RequestChannel channel;

    @JsonProperty("closure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RequestClosure> closure = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("decided_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> decidedAt = JsonField.missing();

    @JsonProperty("decided_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PersonRef> decidedBy = JsonField.missing();

    @JsonProperty("decided_by_platform")
    private Boolean decidedByPlatform;

    @JsonProperty("escalated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> escalatedAt = JsonField.missing();

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("folded")
    private Boolean folded;

    @JsonProperty("grant_expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> grantExpiresAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("invalidated_approvals")
    private List<InvalidatedApprovalView> invalidatedApprovals;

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

    @JsonProperty("origin_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> originPath = JsonField.missing();

    @JsonProperty("parent_request_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> parentRequestId = JsonField.missing();

    @JsonProperty("payload")
    private RequestPayload payload;

    @JsonProperty("platform_second_approver")
    private Boolean platformSecondApprover;

    @JsonProperty("read_only")
    private Boolean readOnly;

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

    @JsonProperty("self_endorsed")
    private Boolean selfEndorsed;

    @JsonProperty("state")
    private RequestState state;

    @JsonProperty("suggestion")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PermissionRequest> suggestion = JsonField.missing();

    @JsonProperty("superseded_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> supersededBy = JsonField.missing();

    @JsonProperty("untrusted_text")
    private UntrustedText untrustedText;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestResponse() {}

    private AccessRequestResponse(Builder builder) {
        this.appliedAt = builder.appliedAt;
        this.appliedEffect = builder.appliedEffect;
        this.approvals = Utils.copyList(builder.approvals);
        this.approvalsCount = builder.approvalsCount;
        this.approverNames = builder.approverNames.map(Utils::copyList);
        this.askedPayload = builder.askedPayload;
        this.canCancel = builder.canCancel;
        this.canDecide = builder.canDecide;
        this.canNarrow = builder.canNarrow;
        this.canRelinquish = builder.canRelinquish;
        this.canRemind = builder.canRemind;
        this.canRenew = builder.canRenew;
        this.channel = builder.channel;
        this.closure = builder.closure;
        this.createdAt = builder.createdAt;
        this.decidedAt = builder.decidedAt;
        this.decidedBy = builder.decidedBy;
        this.decidedByPlatform = builder.decidedByPlatform;
        this.escalatedAt = builder.escalatedAt;
        this.expiresAt = builder.expiresAt;
        this.folded = builder.folded;
        this.grantExpiresAt = builder.grantExpiresAt;
        this.id = builder.id;
        this.invalidatedApprovals = Utils.copyList(builder.invalidatedApprovals);
        this.justification = builder.justification;
        this.kind = builder.kind;
        this.lastError = builder.lastError;
        this.needsPlatform = builder.needsPlatform;
        this.organizationId = builder.organizationId;
        this.originPath = builder.originPath;
        this.parentRequestId = builder.parentRequestId;
        this.payload = builder.payload;
        this.platformSecondApprover = builder.platformSecondApprover;
        this.readOnly = builder.readOnly;
        this.rejectionReason = builder.rejectionReason;
        this.requester = builder.requester;
        this.requiredApprovals = builder.requiredApprovals;
        this.result = builder.result.map(Utils::copyMap);
        this.ruleKey = builder.ruleKey;
        this.selfEndorsed = builder.selfEndorsed;
        this.state = builder.state;
        this.suggestion = builder.suggestion;
        this.supersededBy = builder.supersededBy;
        this.untrustedText = builder.untrustedText;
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
        builder.appliedAt = appliedAt;
        builder.appliedEffect = appliedEffect;
        builder.approvals = Utils.mutableList(approvals);
        builder.approvalsCount = approvalsCount;
        builder.approverNames = approverNames.map(Utils::mutableList);
        builder.askedPayload = askedPayload;
        builder.canCancel = canCancel;
        builder.canDecide = canDecide;
        builder.canNarrow = canNarrow;
        builder.canRelinquish = canRelinquish;
        builder.canRemind = canRemind;
        builder.canRenew = canRenew;
        builder.channel = channel;
        builder.closure = closure;
        builder.createdAt = createdAt;
        builder.decidedAt = decidedAt;
        builder.decidedBy = decidedBy;
        builder.decidedByPlatform = decidedByPlatform;
        builder.escalatedAt = escalatedAt;
        builder.expiresAt = expiresAt;
        builder.folded = folded;
        builder.grantExpiresAt = grantExpiresAt;
        builder.id = id;
        builder.invalidatedApprovals = Utils.mutableList(invalidatedApprovals);
        builder.justification = justification;
        builder.kind = kind;
        builder.lastError = lastError;
        builder.needsPlatform = needsPlatform;
        builder.organizationId = organizationId;
        builder.originPath = originPath;
        builder.parentRequestId = parentRequestId;
        builder.payload = payload;
        builder.platformSecondApprover = platformSecondApprover;
        builder.readOnly = readOnly;
        builder.rejectionReason = rejectionReason;
        builder.requester = requester;
        builder.requiredApprovals = requiredApprovals;
        builder.result = result.map(Utils::mutableMap);
        builder.ruleKey = ruleKey;
        builder.selfEndorsed = selfEndorsed;
        builder.state = state;
        builder.suggestion = suggestion;
        builder.supersededBy = supersededBy;
        builder.untrustedText = untrustedText;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When it was applied.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> appliedAt() {
        return appliedAt.asOptional();
    }

    /**
     * The {@code applied_effect} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AppliedEffect> appliedEffect() {
        return appliedEffect.asOptional();
    }

    /**
     * Who approved, with their addresses. Empty when the caller is the requester: they get <code>
     * approvals_count</code>, and <code>approver_names</code> where the organization lets them see
     * names, never an address.
     *
     * @return the value, never null
     */
    public List<ApprovalView> approvals() {
        return Utils.required(approvals, "approvals");
    }

    /**
     * Approvals recorded so far, for every reader.
     *
     * @return the value, never null
     */
    public Integer approvalsCount() {
        return Utils.required(approvalsCount, "approvals_count");
    }

    /**
     * The approvers who approved, by name and without an address. Only for the requester, only for
     * ordinary access on an environment (or the whole organization) they can read, and only when
     * the organization lets requesters see names.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<PersonRef>> approverNames() {
        return approverNames.asOptional();
    }

    /**
     * The {@code asked_payload} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RequestPayload> askedPayload() {
        return askedPayload.asOptional();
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
     * The caller may approve it for less than was asked.
     *
     * @return the value, never null
     */
    public Boolean canNarrow() {
        return Utils.required(canNarrow, "can_narrow");
    }

    /**
     * The caller may give back the access this request, or a renewal chained to it, wrote and that
     * nobody extended since (<code>POST .../relinquish</code>).
     *
     * @return the value, never null
     */
    public Boolean canRelinquish() {
        return Utils.required(canRelinquish, "can_relinquish");
    }

    /**
     * The caller opened it, it still waits on the organization's approvers, and a reminder is due:
     * a day after it was opened, then a day after each reminder. The daily cap across requests is
     * checked when reminding.
     *
     * @return the value, never null
     */
    public Boolean canRemind() {
        return Utils.required(canRemind, "can_remind");
    }

    /**
     * The caller opened it, it was applied with an end, and a renewal may be asked: a new request
     * linked to this one (<code>POST .../renew</code>). The slot's extension cap is checked when
     * asking.
     *
     * @return the value, never null
     */
    public Boolean canRenew() {
        return Utils.required(canRenew, "can_renew");
    }

    /**
     * The {@code channel} property.
     *
     * @return the value, never null
     */
    public RequestChannel channel() {
        return Utils.required(channel, "channel");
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
     * The {@code decided_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PersonRef> decidedBy() {
        return decidedBy.asOptional();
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
     * When the grant the request wrote or lengthened ends, as stored when it was applied. Absent
     * for a grant with no end, for a request that wrote no grant, and for one applied before the
     * end was recorded.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> grantExpiresAt() {
        return grantExpiresAt.asOptional();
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
     * The approvals that stopped counting (a narrowing, a loss of access, a member who left), by
     * name. Empty for the requester.
     *
     * @return the value, never null
     */
    public List<InvalidatedApprovalView> invalidatedApprovals() {
        return Utils.required(invalidatedApprovals, "invalidated_approvals");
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
     * The console path it was asked from, harbor-relative.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> originPath() {
        return originPath.asOptional();
    }

    /**
     * The request this one extends (a renewal).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> parentRequestId() {
        return parentRequestId.asOptional();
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
     * The organization had fewer than two members who could approve it, so the platform team counts
     * as its second approver: the organization's approvals stop one short of <code>
     * required_approvals</code> and the platform team decides next.
     *
     * @return the value, never null
     */
    public Boolean platformSecondApprover() {
        return Utils.required(platformSecondApprover, "platform_second_approver");
    }

    /**
     * The caller reads it as an auditor (<code>request:audit</code>), not as a party: every <code>
     * can_*</code> is false and nothing in it can be acted on.
     *
     * @return the value, never null
     */
    public Boolean readOnly() {
        return Utils.required(readOnly, "read_only");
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
     * An approval on the request was given by the requester themselves.
     *
     * @return the value, never null
     */
    public Boolean selfEndorsed() {
        return Utils.required(selfEndorsed, "self_endorsed");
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
     * The {@code suggestion} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PermissionRequest> suggestion() {
        return suggestion.asOptional();
    }

    /**
     * The request that replaced this one: it closed <code>cancelled</code> when the requester asked
     * again with other terms.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> supersededBy() {
        return supersededBy.asOptional();
    }

    /**
     * The {@code untrusted_text} property.
     *
     * @return the value, never null
     */
    public UntrustedText untrustedText() {
        return Utils.required(untrustedText, "untrusted_text");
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
        return Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(appliedEffect, that.appliedEffect)
                && Objects.equals(approvals, that.approvals)
                && Objects.equals(approvalsCount, that.approvalsCount)
                && Objects.equals(approverNames, that.approverNames)
                && Objects.equals(askedPayload, that.askedPayload)
                && Objects.equals(canCancel, that.canCancel)
                && Objects.equals(canDecide, that.canDecide)
                && Objects.equals(canNarrow, that.canNarrow)
                && Objects.equals(canRelinquish, that.canRelinquish)
                && Objects.equals(canRemind, that.canRemind)
                && Objects.equals(canRenew, that.canRenew)
                && Objects.equals(channel, that.channel)
                && Objects.equals(closure, that.closure)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(decidedAt, that.decidedAt)
                && Objects.equals(decidedBy, that.decidedBy)
                && Objects.equals(decidedByPlatform, that.decidedByPlatform)
                && Objects.equals(escalatedAt, that.escalatedAt)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(folded, that.folded)
                && Objects.equals(grantExpiresAt, that.grantExpiresAt)
                && Objects.equals(id, that.id)
                && Objects.equals(invalidatedApprovals, that.invalidatedApprovals)
                && Objects.equals(justification, that.justification)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(needsPlatform, that.needsPlatform)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(originPath, that.originPath)
                && Objects.equals(parentRequestId, that.parentRequestId)
                && Objects.equals(payload, that.payload)
                && Objects.equals(platformSecondApprover, that.platformSecondApprover)
                && Objects.equals(readOnly, that.readOnly)
                && Objects.equals(rejectionReason, that.rejectionReason)
                && Objects.equals(requester, that.requester)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(result, that.result)
                && Objects.equals(ruleKey, that.ruleKey)
                && Objects.equals(selfEndorsed, that.selfEndorsed)
                && Objects.equals(state, that.state)
                && Objects.equals(suggestion, that.suggestion)
                && Objects.equals(supersededBy, that.supersededBy)
                && Objects.equals(untrustedText, that.untrustedText)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliedAt,
                appliedEffect,
                approvals,
                approvalsCount,
                approverNames,
                askedPayload,
                canCancel,
                canDecide,
                canNarrow,
                canRelinquish,
                canRemind,
                canRenew,
                channel,
                closure,
                createdAt,
                decidedAt,
                decidedBy,
                decidedByPlatform,
                escalatedAt,
                expiresAt,
                folded,
                grantExpiresAt,
                id,
                invalidatedApprovals,
                justification,
                kind,
                lastError,
                needsPlatform,
                organizationId,
                originPath,
                parentRequestId,
                payload,
                platformSecondApprover,
                readOnly,
                rejectionReason,
                requester,
                requiredApprovals,
                result,
                ruleKey,
                selfEndorsed,
                state,
                suggestion,
                supersededBy,
                untrustedText,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestResponse{"
                + "appliedAt="
                + appliedAt
                + ", appliedEffect="
                + appliedEffect
                + ", approvals="
                + approvals
                + ", approvalsCount="
                + approvalsCount
                + ", approverNames="
                + approverNames
                + ", askedPayload="
                + askedPayload
                + ", canCancel="
                + canCancel
                + ", canDecide="
                + canDecide
                + ", canNarrow="
                + canNarrow
                + ", canRelinquish="
                + canRelinquish
                + ", canRemind="
                + canRemind
                + ", canRenew="
                + canRenew
                + ", channel="
                + channel
                + ", closure="
                + closure
                + ", createdAt="
                + createdAt
                + ", decidedAt="
                + decidedAt
                + ", decidedBy="
                + decidedBy
                + ", decidedByPlatform="
                + decidedByPlatform
                + ", escalatedAt="
                + escalatedAt
                + ", expiresAt="
                + expiresAt
                + ", folded="
                + folded
                + ", grantExpiresAt="
                + grantExpiresAt
                + ", id="
                + id
                + ", invalidatedApprovals="
                + invalidatedApprovals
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
                + ", originPath="
                + originPath
                + ", parentRequestId="
                + parentRequestId
                + ", payload="
                + payload
                + ", platformSecondApprover="
                + platformSecondApprover
                + ", readOnly="
                + readOnly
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
                + ", selfEndorsed="
                + selfEndorsed
                + ", state="
                + state
                + ", suggestion="
                + suggestion
                + ", supersededBy="
                + supersededBy
                + ", untrustedText="
                + untrustedText
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestResponse}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> appliedAt = JsonField.missing();
        private JsonField<AppliedEffect> appliedEffect = JsonField.missing();
        private List<ApprovalView> approvals;
        private Integer approvalsCount;
        private JsonField<List<PersonRef>> approverNames = JsonField.missing();
        private JsonField<RequestPayload> askedPayload = JsonField.missing();
        private Boolean canCancel;
        private Boolean canDecide;
        private Boolean canNarrow;
        private Boolean canRelinquish;
        private Boolean canRemind;
        private Boolean canRenew;
        private RequestChannel channel;
        private JsonField<RequestClosure> closure = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<OffsetDateTime> decidedAt = JsonField.missing();
        private JsonField<PersonRef> decidedBy = JsonField.missing();
        private Boolean decidedByPlatform;
        private JsonField<OffsetDateTime> escalatedAt = JsonField.missing();
        private OffsetDateTime expiresAt;
        private Boolean folded;
        private JsonField<OffsetDateTime> grantExpiresAt = JsonField.missing();
        private UUID id;
        private List<InvalidatedApprovalView> invalidatedApprovals;
        private String justification;
        private RequestKind kind;
        private JsonField<String> lastError = JsonField.missing();
        private Boolean needsPlatform;
        private UUID organizationId;
        private JsonField<String> originPath = JsonField.missing();
        private JsonField<UUID> parentRequestId = JsonField.missing();
        private RequestPayload payload;
        private Boolean platformSecondApprover;
        private Boolean readOnly;
        private JsonField<String> rejectionReason = JsonField.missing();
        private PersonView requester;
        private Integer requiredApprovals;
        private JsonField<Map<String, Object>> result = JsonField.missing();
        private ApprovalRuleKey ruleKey;
        private Boolean selfEndorsed;
        private RequestState state;
        private JsonField<PermissionRequest> suggestion = JsonField.missing();
        private JsonField<UUID> supersededBy = JsonField.missing();
        private UntrustedText untrustedText;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When it was applied.
         *
         * @param appliedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appliedAt(OffsetDateTime appliedAt) {
            this.appliedAt = JsonField.ofNullable(appliedAt);
            return this;
        }

        /**
         * The {@code applied_effect} property.
         *
         * @param appliedEffect the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appliedEffect(AppliedEffect appliedEffect) {
            this.appliedEffect = JsonField.ofNullable(appliedEffect);
            return this;
        }

        /**
         * Who approved, with their addresses. Empty when the caller is the requester: they get
         * <code>approvals_count</code>, and <code>approver_names</code> where the organization lets
         * them see names, never an address.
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
         * Approvals recorded so far, for every reader.
         *
         * @param approvalsCount the value
         * @return this builder
         */
        public Builder approvalsCount(Integer approvalsCount) {
            this.approvalsCount = approvalsCount;
            return this;
        }

        /**
         * The approvers who approved, by name and without an address. Only for the requester, only
         * for ordinary access on an environment (or the whole organization) they can read, and only
         * when the organization lets requesters see names.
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
         * The {@code asked_payload} property.
         *
         * @param askedPayload the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder askedPayload(RequestPayload askedPayload) {
            this.askedPayload = JsonField.ofNullable(askedPayload);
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
         * The caller may approve it for less than was asked.
         *
         * @param canNarrow the value
         * @return this builder
         */
        public Builder canNarrow(Boolean canNarrow) {
            this.canNarrow = canNarrow;
            return this;
        }

        /**
         * The caller may give back the access this request, or a renewal chained to it, wrote and
         * that nobody extended since (<code>POST .../relinquish</code>).
         *
         * @param canRelinquish the value
         * @return this builder
         */
        public Builder canRelinquish(Boolean canRelinquish) {
            this.canRelinquish = canRelinquish;
            return this;
        }

        /**
         * The caller opened it, it still waits on the organization's approvers, and a reminder is
         * due: a day after it was opened, then a day after each reminder. The daily cap across
         * requests is checked when reminding.
         *
         * @param canRemind the value
         * @return this builder
         */
        public Builder canRemind(Boolean canRemind) {
            this.canRemind = canRemind;
            return this;
        }

        /**
         * The caller opened it, it was applied with an end, and a renewal may be asked: a new
         * request linked to this one (<code>POST .../renew</code>). The slot's extension cap is
         * checked when asking.
         *
         * @param canRenew the value
         * @return this builder
         */
        public Builder canRenew(Boolean canRenew) {
            this.canRenew = canRenew;
            return this;
        }

        /**
         * The {@code channel} property.
         *
         * @param channel the value
         * @return this builder
         */
        public Builder channel(RequestChannel channel) {
            this.channel = channel;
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
         * The {@code decided_by} property.
         *
         * @param decidedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decidedBy(PersonRef decidedBy) {
            this.decidedBy = JsonField.ofNullable(decidedBy);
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
         * When the grant the request wrote or lengthened ends, as stored when it was applied.
         * Absent for a grant with no end, for a request that wrote no grant, and for one applied
         * before the end was recorded.
         *
         * @param grantExpiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grantExpiresAt(OffsetDateTime grantExpiresAt) {
            this.grantExpiresAt = JsonField.ofNullable(grantExpiresAt);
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
         * The approvals that stopped counting (a narrowing, a loss of access, a member who left),
         * by name. Empty for the requester.
         *
         * @param invalidatedApprovals the value
         * @return this builder
         */
        public Builder invalidatedApprovals(List<InvalidatedApprovalView> invalidatedApprovals) {
            this.invalidatedApprovals = Utils.mutableList(invalidatedApprovals);
            return this;
        }

        /**
         * Adds an item to {@code invalidated_approvals}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInvalidatedApprovalsItem(InvalidatedApprovalView item) {
            if (this.invalidatedApprovals == null) {
                this.invalidatedApprovals = new ArrayList<>();
            }
            this.invalidatedApprovals.add(item);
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
         * The console path it was asked from, harbor-relative.
         *
         * @param originPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder originPath(String originPath) {
            this.originPath = JsonField.ofNullable(originPath);
            return this;
        }

        /**
         * The request this one extends (a renewal).
         *
         * @param parentRequestId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parentRequestId(UUID parentRequestId) {
            this.parentRequestId = JsonField.ofNullable(parentRequestId);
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
         * The organization had fewer than two members who could approve it, so the platform team
         * counts as its second approver: the organization's approvals stop one short of <code>
         * required_approvals</code> and the platform team decides next.
         *
         * @param platformSecondApprover the value
         * @return this builder
         */
        public Builder platformSecondApprover(Boolean platformSecondApprover) {
            this.platformSecondApprover = platformSecondApprover;
            return this;
        }

        /**
         * The caller reads it as an auditor (<code>request:audit</code>), not as a party: every
         * <code>can_*</code> is false and nothing in it can be acted on.
         *
         * @param readOnly the value
         * @return this builder
         */
        public Builder readOnly(Boolean readOnly) {
            this.readOnly = readOnly;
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
         * An approval on the request was given by the requester themselves.
         *
         * @param selfEndorsed the value
         * @return this builder
         */
        public Builder selfEndorsed(Boolean selfEndorsed) {
            this.selfEndorsed = selfEndorsed;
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
         * The {@code suggestion} property.
         *
         * @param suggestion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder suggestion(PermissionRequest suggestion) {
            this.suggestion = JsonField.ofNullable(suggestion);
            return this;
        }

        /**
         * The request that replaced this one: it closed <code>cancelled</code> when the requester
         * asked again with other terms.
         *
         * @param supersededBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder supersededBy(UUID supersededBy) {
            this.supersededBy = JsonField.ofNullable(supersededBy);
            return this;
        }

        /**
         * The {@code untrusted_text} property.
         *
         * @param untrustedText the value
         * @return this builder
         */
        public Builder untrustedText(UntrustedText untrustedText) {
            this.untrustedText = untrustedText;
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
            Utils.checkRequired(approvalsCount, "approvals_count");
            Utils.checkRequired(canCancel, "can_cancel");
            Utils.checkRequired(canDecide, "can_decide");
            Utils.checkRequired(canNarrow, "can_narrow");
            Utils.checkRequired(canRelinquish, "can_relinquish");
            Utils.checkRequired(canRemind, "can_remind");
            Utils.checkRequired(canRenew, "can_renew");
            Utils.checkRequired(channel, "channel");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(decidedByPlatform, "decided_by_platform");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(folded, "folded");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(invalidatedApprovals, "invalidated_approvals");
            Utils.checkRequired(justification, "justification");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(needsPlatform, "needs_platform");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(payload, "payload");
            Utils.checkRequired(platformSecondApprover, "platform_second_approver");
            Utils.checkRequired(readOnly, "read_only");
            Utils.checkRequired(requester, "requester");
            Utils.checkRequired(requiredApprovals, "required_approvals");
            Utils.checkRequired(ruleKey, "rule_key");
            Utils.checkRequired(selfEndorsed, "self_endorsed");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(untrustedText, "untrusted_text");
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
