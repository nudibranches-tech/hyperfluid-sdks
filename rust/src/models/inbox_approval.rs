// this file is @generated
use super::{
    approver::Approver, gate_item::GateItem, version_changes::VersionChanges,
    ygg_rule_condition::YggRuleCondition,
};

/// The approval a row asks of the caller: one rule the catalog's rules fire on a version in
/// review (or on a release, for its Production pin), at the version of the rule and on the subject
/// the approval binds to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InboxApproval {
    pub approver: Approver,

    pub changes: Option<VersionChanges>,

    pub condition: YggRuleCondition,

    /// What the version brings that made the rule fire (the models, the resources...).
    pub items: Vec<String>,

    /// The other approvals the same version needs, given separately, met or not. On an
    /// `approve_version` row, the ones still missing only.
    pub others: Vec<GateItem>,

    /// Why the rule asks, as the organization wrote it.
    pub reason: String,

    pub rule_id: uuid::Uuid,

    pub rule_version: i32,

    /// What the approval binds to: send it back with the approval or the refusal.
    pub subject_hash: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InboxApproval {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approver: impl Into<Approver>,
        condition: impl Into<YggRuleCondition>,
        items: Vec<String>,
        others: Vec<GateItem>,
        reason: impl Into<String>,
        rule_id: uuid::Uuid,
        rule_version: i32,
        subject_hash: impl Into<String>,
    ) -> Self {
        Self {
            approver: approver.into(),
            changes: None,
            condition: condition.into(),
            items,
            others,
            reason: reason.into(),
            rule_id,
            rule_version,
            subject_hash: subject_hash.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InboxApproval {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approver")?;
        let field_1 = fields.optional("changes")?;
        let field_2 = fields.required("condition")?;
        let field_3 = fields.required("items")?;
        let field_4 = fields.required("others")?;
        let field_5 = fields.required("reason")?;
        let field_6 = fields.required("rule_id")?;
        let field_7 = fields.required("rule_version")?;
        let field_8 = fields.required("subject_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            approver: field_0,
            changes: field_1,
            condition: field_2,
            items: field_3,
            others: field_4,
            reason: field_5,
            rule_id: field_6,
            rule_version: field_7,
            subject_hash: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InboxApproval {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approver", &self.approver)?;
        crate::models::codec::put_some(out, "changes", &self.changes)?;
        out.put("condition", &self.condition)?;
        out.put("items", &self.items)?;
        out.put("others", &self.others)?;
        out.put("reason", &self.reason)?;
        out.put("rule_id", &self.rule_id)?;
        out.put("rule_version", &self.rule_version)?;
        out.put("subject_hash", &self.subject_hash)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InboxApproval {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InboxApproval {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
