// this file is @generated
use super::{
    approval_rule_key::ApprovalRuleKey, approval_view::ApprovalView, person_view::PersonView,
    request_closure::RequestClosure, request_kind::RequestKind, request_payload::RequestPayload,
    request_state::RequestState,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestResponse {
    pub approvals: Vec<ApprovalView>,

    /// The caller opened it and it still awaits a decision.
    pub can_cancel: bool,

    /// The caller may approve, reject or retry it.
    pub can_decide: bool,

    pub closure: Option<RequestClosure>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub decided_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The platform team made the decision (approved or rejected it).
    pub decided_by_platform: bool,

    /// The organization's endorsements are in and the platform team decides
    /// (or decided) next; absent for a request that never went there.
    pub escalated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// When an open request expires (14 days after it was opened).
    pub expires_at: chrono::DateTime<chrono::Utc>,

    /// An equal request was already open: this is that one.
    pub folded: bool,

    pub id: uuid::Uuid,

    pub justification: String,

    pub kind: RequestKind,

    pub last_error: Option<String>,

    /// The platform team decides it after the organization's endorsements: a
    /// product or a quota always, an API key limit when it asks for more than
    /// the platform's own ceiling.
    pub needs_platform: bool,

    pub organization_id: uuid::Uuid,

    pub payload: RequestPayload,

    pub rejection_reason: Option<String>,

    pub requester: PersonView,

    /// Distinct approvers the request needs (the count taken at creation; a
    /// decision uses the stricter of it and the rule today).
    pub required_approvals: i32,

    /// What applying it produced, e.g. `{"grant_id": ...}` or `{"already_held": true}`.
    pub result: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub rule_key: ApprovalRuleKey,

    pub state: RequestState,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approvals: Vec<ApprovalView>,
        can_cancel: bool,
        can_decide: bool,
        created_at: chrono::DateTime<chrono::Utc>,
        decided_by_platform: bool,
        expires_at: chrono::DateTime<chrono::Utc>,
        folded: bool,
        id: uuid::Uuid,
        justification: impl Into<String>,
        kind: impl Into<RequestKind>,
        needs_platform: bool,
        organization_id: uuid::Uuid,
        payload: impl Into<RequestPayload>,
        requester: PersonView,
        required_approvals: i32,
        rule_key: impl Into<ApprovalRuleKey>,
        state: impl Into<RequestState>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            approvals,
            can_cancel,
            can_decide,
            closure: None,
            created_at,
            decided_at: None,
            decided_by_platform,
            escalated_at: None,
            expires_at,
            folded,
            id,
            justification: justification.into(),
            kind: kind.into(),
            last_error: None,
            needs_platform,
            organization_id,
            payload: payload.into(),
            rejection_reason: None,
            requester,
            required_approvals,
            result: None,
            rule_key: rule_key.into(),
            state: state.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approvals")?;
        let field_1 = fields.required("can_cancel")?;
        let field_2 = fields.required("can_decide")?;
        let field_3 = fields.optional("closure")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.optional("decided_at")?;
        let field_6 = fields.required("decided_by_platform")?;
        let field_7 = fields.optional("escalated_at")?;
        let field_8 = fields.required("expires_at")?;
        let field_9 = fields.required("folded")?;
        let field_10 = fields.required("id")?;
        let field_11 = fields.required("justification")?;
        let field_12 = fields.required("kind")?;
        let field_13 = fields.optional("last_error")?;
        let field_14 = fields.required("needs_platform")?;
        let field_15 = fields.required("organization_id")?;
        let field_16 = fields.required("payload")?;
        let field_17 = fields.optional("rejection_reason")?;
        let field_18 = fields.required("requester")?;
        let field_19 = fields.required("required_approvals")?;
        let field_20 = fields.optional("result")?;
        let field_21 = fields.required("rule_key")?;
        let field_22 = fields.required("state")?;
        let field_23 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            approvals: field_0,
            can_cancel: field_1,
            can_decide: field_2,
            closure: field_3,
            created_at: field_4,
            decided_at: field_5,
            decided_by_platform: field_6,
            escalated_at: field_7,
            expires_at: field_8,
            folded: field_9,
            id: field_10,
            justification: field_11,
            kind: field_12,
            last_error: field_13,
            needs_platform: field_14,
            organization_id: field_15,
            payload: field_16,
            rejection_reason: field_17,
            requester: field_18,
            required_approvals: field_19,
            result: field_20,
            rule_key: field_21,
            state: field_22,
            updated_at: field_23,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approvals", &self.approvals)?;
        out.put("can_cancel", &self.can_cancel)?;
        out.put("can_decide", &self.can_decide)?;
        crate::models::codec::put_some(out, "closure", &self.closure)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "decided_at", &self.decided_at)?;
        out.put("decided_by_platform", &self.decided_by_platform)?;
        crate::models::codec::put_some(out, "escalated_at", &self.escalated_at)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("folded", &self.folded)?;
        out.put("id", &self.id)?;
        out.put("justification", &self.justification)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "last_error", &self.last_error)?;
        out.put("needs_platform", &self.needs_platform)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("payload", &self.payload)?;
        crate::models::codec::put_some(out, "rejection_reason", &self.rejection_reason)?;
        out.put("requester", &self.requester)?;
        out.put("required_approvals", &self.required_approvals)?;
        crate::models::codec::put_some(out, "result", &self.result)?;
        out.put("rule_key", &self.rule_key)?;
        out.put("state", &self.state)?;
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
