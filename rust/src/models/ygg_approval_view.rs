// this file is @generated

/// A rule approval given on a Change (slice S7): the rule at its version, on the version's subject.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct YggApprovalView {
    pub approved_at: chrono::DateTime<chrono::Utc>,

    pub approver_id: uuid::Uuid,

    pub approver_name: String,

    /// The rule is still at that version, the subject is the version's current one, and the
    /// approver is still who the rule names; otherwise the approval is void.
    pub counts: bool,

    /// Why the rule asks, while the Change still needs it.
    pub reason: Option<String>,

    pub rule_id: uuid::Uuid,

    pub rule_version: i32,

    pub subject_hash: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl YggApprovalView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approved_at: chrono::DateTime<chrono::Utc>,
        approver_id: uuid::Uuid,
        approver_name: impl Into<String>,
        counts: bool,
        rule_id: uuid::Uuid,
        rule_version: i32,
        subject_hash: impl Into<String>,
    ) -> Self {
        Self {
            approved_at,
            approver_id,
            approver_name: approver_name.into(),
            counts,
            reason: None,
            rule_id,
            rule_version,
            subject_hash: subject_hash.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for YggApprovalView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approved_at")?;
        let field_1 = fields.required("approver_id")?;
        let field_2 = fields.required("approver_name")?;
        let field_3 = fields.required("counts")?;
        let field_4 = fields.optional("reason")?;
        let field_5 = fields.required("rule_id")?;
        let field_6 = fields.required("rule_version")?;
        let field_7 = fields.required("subject_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            approved_at: field_0,
            approver_id: field_1,
            approver_name: field_2,
            counts: field_3,
            reason: field_4,
            rule_id: field_5,
            rule_version: field_6,
            subject_hash: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for YggApprovalView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approved_at", &self.approved_at)?;
        out.put("approver_id", &self.approver_id)?;
        out.put("approver_name", &self.approver_name)?;
        out.put("counts", &self.counts)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("rule_id", &self.rule_id)?;
        out.put("rule_version", &self.rule_version)?;
        out.put("subject_hash", &self.subject_hash)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for YggApprovalView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for YggApprovalView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
