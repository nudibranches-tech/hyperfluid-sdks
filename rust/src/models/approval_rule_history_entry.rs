// this file is @generated
use super::{approval_rule_key::ApprovalRuleKey, person_name::PersonName};

/// One applied change of an approval rule.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApprovalRuleHistoryEntry {
    pub applied_at: chrono::DateTime<chrono::Utc>,

    /// Approvals the change carried.
    pub approvals: i32,

    /// Who approved; same rule.
    pub approvers: Option<Vec<PersonName>>,

    /// The count before; absent when it was not recorded.
    pub from: Option<i32>,

    pub requester: Option<PersonName>,

    pub rule_key: ApprovalRuleKey,

    pub to: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApprovalRuleHistoryEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        applied_at: chrono::DateTime<chrono::Utc>,
        approvals: i32,
        rule_key: impl Into<ApprovalRuleKey>,
        to: i32,
    ) -> Self {
        Self {
            applied_at,
            approvals,
            approvers: None,
            from: None,
            requester: None,
            rule_key: rule_key.into(),
            to,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApprovalRuleHistoryEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("applied_at")?;
        let field_1 = fields.required("approvals")?;
        let field_2 = fields.optional("approvers")?;
        let field_3 = fields.optional("from")?;
        let field_4 = fields.optional("requester")?;
        let field_5 = fields.required("rule_key")?;
        let field_6 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied_at: field_0,
            approvals: field_1,
            approvers: field_2,
            from: field_3,
            requester: field_4,
            rule_key: field_5,
            to: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApprovalRuleHistoryEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("applied_at", &self.applied_at)?;
        out.put("approvals", &self.approvals)?;
        crate::models::codec::put_some(out, "approvers", &self.approvers)?;
        crate::models::codec::put_some(out, "from", &self.from)?;
        crate::models::codec::put_some(out, "requester", &self.requester)?;
        out.put("rule_key", &self.rule_key)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApprovalRuleHistoryEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApprovalRuleHistoryEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
