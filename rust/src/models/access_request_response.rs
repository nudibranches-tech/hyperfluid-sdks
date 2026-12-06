// this file is @generated
use super::{
    applied_effect::AppliedEffect, approval_rule_key::ApprovalRuleKey, approval_view::ApprovalView,
    invalidated_approval_view::InvalidatedApprovalView, permission_request::PermissionRequest,
    person_ref::PersonRef, person_view::PersonView, request_channel::RequestChannel,
    request_closure::RequestClosure, request_kind::RequestKind, request_payload::RequestPayload,
    request_state::RequestState, untrusted_text::UntrustedText,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestResponse {
    /// When it was applied.
    pub applied_at: Option<chrono::DateTime<chrono::Utc>>,

    pub applied_effect: Option<AppliedEffect>,

    /// Who approved, with their addresses. Empty when the caller is the
    /// requester: they get `approvals_count`, and `approver_names` where the
    /// organization lets them see names, never an address.
    pub approvals: Vec<ApprovalView>,

    /// Approvals recorded so far, for every reader.
    pub approvals_count: i32,

    /// The approvers who approved, by name and without an address. Only for the
    /// requester, only for ordinary access on an environment (or the whole
    /// organization) they can read, and only when the organization lets
    /// requesters see names.
    pub approver_names: Option<Vec<PersonRef>>,

    pub asked_payload: Option<RequestPayload>,

    /// The caller opened it and it still awaits a decision.
    pub can_cancel: bool,

    /// The caller may approve, reject or retry it.
    pub can_decide: bool,

    /// The caller may approve it for less than was asked.
    pub can_narrow: bool,

    /// The caller may give back the access this request, or a renewal chained
    /// to it, wrote and that nobody extended since (`POST .../relinquish`).
    pub can_relinquish: bool,

    /// The caller opened it, it still waits on the organization's approvers,
    /// and a reminder is due: a day after it was opened, then a day after each
    /// reminder. The daily cap across requests is checked when reminding.
    pub can_remind: bool,

    /// The caller opened it, it was applied with an end, and a renewal may be
    /// asked: a new request linked to this one (`POST .../renew`). The slot's
    /// extension cap is checked when asking.
    pub can_renew: bool,

    pub channel: RequestChannel,

    pub closure: Option<RequestClosure>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub decided_at: Option<chrono::DateTime<chrono::Utc>>,

    pub decided_by: Option<PersonRef>,

    /// The platform team made the decision (approved or rejected it).
    pub decided_by_platform: bool,

    /// The organization's endorsements are in and the platform team decides
    /// (or decided) next; absent for a request that never went there.
    pub escalated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// When an open request expires (14 days after it was opened).
    pub expires_at: chrono::DateTime<chrono::Utc>,

    /// An equal request was already open: this is that one.
    pub folded: bool,

    /// When the grant the request wrote or lengthened ends, as stored when it
    /// was applied. Absent for a grant with no end, for a request that wrote
    /// no grant, and for one applied before the end was recorded.
    pub grant_expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    /// The approvals that stopped counting (a narrowing, a loss of access, a
    /// member who left), by name. Empty for the requester.
    pub invalidated_approvals: Vec<InvalidatedApprovalView>,

    pub justification: String,

    pub kind: RequestKind,

    pub last_error: Option<String>,

    /// The platform team decides it after the organization's endorsements: a
    /// product or a quota always, an API key limit when it asks for more than
    /// the platform's own ceiling.
    pub needs_platform: bool,

    pub organization_id: uuid::Uuid,

    /// The console path it was asked from, harbor-relative.
    pub origin_path: Option<String>,

    /// The request this one extends (a renewal).
    pub parent_request_id: Option<uuid::Uuid>,

    pub payload: RequestPayload,

    /// The organization had fewer than two members who could approve it, so
    /// the platform team counts as its second approver: the organization's
    /// approvals stop one short of `required_approvals` and the platform team
    /// decides next.
    pub platform_second_approver: bool,

    /// The caller reads it as an auditor (`request:audit`), not as a party:
    /// every `can_*` is false and nothing in it can be acted on.
    pub read_only: bool,

    pub rejection_reason: Option<String>,

    pub requester: PersonView,

    /// Distinct approvers the request needs (the count taken at creation; a
    /// decision uses the stricter of it and the rule today).
    pub required_approvals: i32,

    /// What applying it produced, e.g. `{"grant_id": ...}` or `{"already_held": true}`.
    pub result: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub rule_key: ApprovalRuleKey,

    /// An approval on the request was given by the requester themselves.
    pub self_endorsed: bool,

    pub state: RequestState,

    pub suggestion: Option<PermissionRequest>,

    /// The request that replaced this one: it closed `cancelled` when the
    /// requester asked again with other terms.
    pub superseded_by: Option<uuid::Uuid>,

    pub untrusted_text: UntrustedText,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approvals: Vec<ApprovalView>,
        approvals_count: i32,
        can_cancel: bool,
        can_decide: bool,
        can_narrow: bool,
        can_relinquish: bool,
        can_remind: bool,
        can_renew: bool,
        channel: impl Into<RequestChannel>,
        created_at: chrono::DateTime<chrono::Utc>,
        decided_by_platform: bool,
        expires_at: chrono::DateTime<chrono::Utc>,
        folded: bool,
        id: uuid::Uuid,
        invalidated_approvals: Vec<InvalidatedApprovalView>,
        justification: impl Into<String>,
        kind: impl Into<RequestKind>,
        needs_platform: bool,
        organization_id: uuid::Uuid,
        payload: impl Into<RequestPayload>,
        platform_second_approver: bool,
        read_only: bool,
        requester: PersonView,
        required_approvals: i32,
        rule_key: impl Into<ApprovalRuleKey>,
        self_endorsed: bool,
        state: impl Into<RequestState>,
        untrusted_text: UntrustedText,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            applied_at: None,
            applied_effect: None,
            approvals,
            approvals_count,
            approver_names: None,
            asked_payload: None,
            can_cancel,
            can_decide,
            can_narrow,
            can_relinquish,
            can_remind,
            can_renew,
            channel: channel.into(),
            closure: None,
            created_at,
            decided_at: None,
            decided_by: None,
            decided_by_platform,
            escalated_at: None,
            expires_at,
            folded,
            grant_expires_at: None,
            id,
            invalidated_approvals,
            justification: justification.into(),
            kind: kind.into(),
            last_error: None,
            needs_platform,
            organization_id,
            origin_path: None,
            parent_request_id: None,
            payload: payload.into(),
            platform_second_approver,
            read_only,
            rejection_reason: None,
            requester,
            required_approvals,
            result: None,
            rule_key: rule_key.into(),
            self_endorsed,
            state: state.into(),
            suggestion: None,
            superseded_by: None,
            untrusted_text,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("applied_at")?;
        let field_1 = fields.optional("applied_effect")?;
        let field_2 = fields.required("approvals")?;
        let field_3 = fields.required("approvals_count")?;
        let field_4 = fields.optional("approver_names")?;
        let field_5 = fields.optional("asked_payload")?;
        let field_6 = fields.required("can_cancel")?;
        let field_7 = fields.required("can_decide")?;
        let field_8 = fields.required("can_narrow")?;
        let field_9 = fields.required("can_relinquish")?;
        let field_10 = fields.required("can_remind")?;
        let field_11 = fields.required("can_renew")?;
        let field_12 = fields.required("channel")?;
        let field_13 = fields.optional("closure")?;
        let field_14 = fields.required("created_at")?;
        let field_15 = fields.optional("decided_at")?;
        let field_16 = fields.optional("decided_by")?;
        let field_17 = fields.required("decided_by_platform")?;
        let field_18 = fields.optional("escalated_at")?;
        let field_19 = fields.required("expires_at")?;
        let field_20 = fields.required("folded")?;
        let field_21 = fields.optional("grant_expires_at")?;
        let field_22 = fields.required("id")?;
        let field_23 = fields.required("invalidated_approvals")?;
        let field_24 = fields.required("justification")?;
        let field_25 = fields.required("kind")?;
        let field_26 = fields.optional("last_error")?;
        let field_27 = fields.required("needs_platform")?;
        let field_28 = fields.required("organization_id")?;
        let field_29 = fields.optional("origin_path")?;
        let field_30 = fields.optional("parent_request_id")?;
        let field_31 = fields.required("payload")?;
        let field_32 = fields.required("platform_second_approver")?;
        let field_33 = fields.required("read_only")?;
        let field_34 = fields.optional("rejection_reason")?;
        let field_35 = fields.required("requester")?;
        let field_36 = fields.required("required_approvals")?;
        let field_37 = fields.optional("result")?;
        let field_38 = fields.required("rule_key")?;
        let field_39 = fields.required("self_endorsed")?;
        let field_40 = fields.required("state")?;
        let field_41 = fields.optional("suggestion")?;
        let field_42 = fields.optional("superseded_by")?;
        let field_43 = fields.required("untrusted_text")?;
        let field_44 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied_at: field_0,
            applied_effect: field_1,
            approvals: field_2,
            approvals_count: field_3,
            approver_names: field_4,
            asked_payload: field_5,
            can_cancel: field_6,
            can_decide: field_7,
            can_narrow: field_8,
            can_relinquish: field_9,
            can_remind: field_10,
            can_renew: field_11,
            channel: field_12,
            closure: field_13,
            created_at: field_14,
            decided_at: field_15,
            decided_by: field_16,
            decided_by_platform: field_17,
            escalated_at: field_18,
            expires_at: field_19,
            folded: field_20,
            grant_expires_at: field_21,
            id: field_22,
            invalidated_approvals: field_23,
            justification: field_24,
            kind: field_25,
            last_error: field_26,
            needs_platform: field_27,
            organization_id: field_28,
            origin_path: field_29,
            parent_request_id: field_30,
            payload: field_31,
            platform_second_approver: field_32,
            read_only: field_33,
            rejection_reason: field_34,
            requester: field_35,
            required_approvals: field_36,
            result: field_37,
            rule_key: field_38,
            self_endorsed: field_39,
            state: field_40,
            suggestion: field_41,
            superseded_by: field_42,
            untrusted_text: field_43,
            updated_at: field_44,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "applied_at", &self.applied_at)?;
        crate::models::codec::put_some(out, "applied_effect", &self.applied_effect)?;
        out.put("approvals", &self.approvals)?;
        out.put("approvals_count", &self.approvals_count)?;
        crate::models::codec::put_some(out, "approver_names", &self.approver_names)?;
        crate::models::codec::put_some(out, "asked_payload", &self.asked_payload)?;
        out.put("can_cancel", &self.can_cancel)?;
        out.put("can_decide", &self.can_decide)?;
        out.put("can_narrow", &self.can_narrow)?;
        out.put("can_relinquish", &self.can_relinquish)?;
        out.put("can_remind", &self.can_remind)?;
        out.put("can_renew", &self.can_renew)?;
        out.put("channel", &self.channel)?;
        crate::models::codec::put_some(out, "closure", &self.closure)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "decided_at", &self.decided_at)?;
        crate::models::codec::put_some(out, "decided_by", &self.decided_by)?;
        out.put("decided_by_platform", &self.decided_by_platform)?;
        crate::models::codec::put_some(out, "escalated_at", &self.escalated_at)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("folded", &self.folded)?;
        crate::models::codec::put_some(out, "grant_expires_at", &self.grant_expires_at)?;
        out.put("id", &self.id)?;
        out.put("invalidated_approvals", &self.invalidated_approvals)?;
        out.put("justification", &self.justification)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "last_error", &self.last_error)?;
        out.put("needs_platform", &self.needs_platform)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "origin_path", &self.origin_path)?;
        crate::models::codec::put_some(out, "parent_request_id", &self.parent_request_id)?;
        out.put("payload", &self.payload)?;
        out.put("platform_second_approver", &self.platform_second_approver)?;
        out.put("read_only", &self.read_only)?;
        crate::models::codec::put_some(out, "rejection_reason", &self.rejection_reason)?;
        out.put("requester", &self.requester)?;
        out.put("required_approvals", &self.required_approvals)?;
        crate::models::codec::put_some(out, "result", &self.result)?;
        out.put("rule_key", &self.rule_key)?;
        out.put("self_endorsed", &self.self_endorsed)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "suggestion", &self.suggestion)?;
        crate::models::codec::put_some(out, "superseded_by", &self.superseded_by)?;
        out.put("untrusted_text", &self.untrusted_text)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
