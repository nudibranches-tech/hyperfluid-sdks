// this file is @generated
use super::{
    approval_rule_key::ApprovalRuleKey, approver_group::ApproverGroup, person_ref::PersonRef,
    preview_outcome::PreviewOutcome, risk_tag::RiskTag,
};

/// What opening a request would do, without opening it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestPreview {
    /// The keys you already hold for the scope and the length asked. Absent on
    /// an environment you cannot read.
    pub already_held: Option<Vec<String>>,

    pub approver_group: Option<ApproverGroup>,

    /// Who would decide it, by name: only for ordinary access on an
    /// environment (or the whole organization) you can read, when the
    /// organization lets it. Never an address.
    pub approver_names: Option<Vec<PersonRef>>,

    /// Members other than you who could approve it: 0, 1, 2, or 3 for "3 or
    /// more". Counted at the chip duration (1, 8, 24, 168 or 720 hours) at or
    /// above the one asked. Absent on an environment you cannot read.
    pub eligible_approvers: Option<i32>,

    /// When the access would end, for a request with a duration. Absent on an
    /// environment you cannot read.
    pub grant_ends_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The permission keys the request would confer.
    pub keys: Vec<String>,

    /// Your own open request that an `already_open` or `different_open`
    /// outcome points at.
    pub open_request_id: Option<uuid::Uuid>,

    pub outcome: PreviewOutcome,

    /// The machine-readable reason, for `refused` and for the outcomes that
    /// stand for an error of `create`.
    pub refusal_code: Option<String>,

    /// Approvers the request would need.
    pub required_approvals: i32,

    pub rule_key: ApprovalRuleKey,

    /// Why the request counts as sensitive: the risks of the keys it asks for.
    pub sensitive_reasons: Vec<RiskTag>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestPreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        keys: Vec<String>,
        outcome: impl Into<PreviewOutcome>,
        required_approvals: i32,
        rule_key: impl Into<ApprovalRuleKey>,
        sensitive_reasons: Vec<RiskTag>,
    ) -> Self {
        Self {
            already_held: None,
            approver_group: None,
            approver_names: None,
            eligible_approvers: None,
            grant_ends_at: None,
            keys,
            open_request_id: None,
            outcome: outcome.into(),
            refusal_code: None,
            required_approvals,
            rule_key: rule_key.into(),
            sensitive_reasons,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestPreview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("already_held")?;
        let field_1 = fields.optional("approver_group")?;
        let field_2 = fields.optional("approver_names")?;
        let field_3 = fields.optional("eligible_approvers")?;
        let field_4 = fields.optional("grant_ends_at")?;
        let field_5 = fields.required("keys")?;
        let field_6 = fields.optional("open_request_id")?;
        let field_7 = fields.required("outcome")?;
        let field_8 = fields.optional("refusal_code")?;
        let field_9 = fields.required("required_approvals")?;
        let field_10 = fields.required("rule_key")?;
        let field_11 = fields.required("sensitive_reasons")?;
        let rest = fields.rest()?;
        Ok(Self {
            already_held: field_0,
            approver_group: field_1,
            approver_names: field_2,
            eligible_approvers: field_3,
            grant_ends_at: field_4,
            keys: field_5,
            open_request_id: field_6,
            outcome: field_7,
            refusal_code: field_8,
            required_approvals: field_9,
            rule_key: field_10,
            sensitive_reasons: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestPreview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "already_held", &self.already_held)?;
        crate::models::codec::put_some(out, "approver_group", &self.approver_group)?;
        crate::models::codec::put_some(out, "approver_names", &self.approver_names)?;
        crate::models::codec::put_some(out, "eligible_approvers", &self.eligible_approvers)?;
        crate::models::codec::put_some(out, "grant_ends_at", &self.grant_ends_at)?;
        out.put("keys", &self.keys)?;
        crate::models::codec::put_some(out, "open_request_id", &self.open_request_id)?;
        out.put("outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "refusal_code", &self.refusal_code)?;
        out.put("required_approvals", &self.required_approvals)?;
        out.put("rule_key", &self.rule_key)?;
        out.put("sensitive_reasons", &self.sensitive_reasons)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestPreview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestPreview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
