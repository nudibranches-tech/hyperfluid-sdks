// this file is @generated
use super::{approver::Approver, fact_held::FactHeld, resolved_approver::ResolvedApprover};

/// An approval a version needs: the rule that asks for it (at the version it was in), who, and why.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NeededApproval {
    pub approver: Approver,

    /// The oldest version of the rule an approval may have been given under and still count: the
    /// rule's condition and approver have not changed since.
    pub basis_version: Option<i32>,

    pub fact: FactHeld,

    pub reason: String,

    pub resolved: Option<ResolvedApprover>,

    pub rule_id: uuid::Uuid,

    pub rule_version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NeededApproval {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approver: impl Into<Approver>,
        fact: FactHeld,
        reason: impl Into<String>,
        rule_id: uuid::Uuid,
        rule_version: i32,
    ) -> Self {
        Self {
            approver: approver.into(),
            basis_version: None,
            fact,
            reason: reason.into(),
            resolved: None,
            rule_id,
            rule_version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NeededApproval {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approver")?;
        let field_1 = fields.optional("basis_version")?;
        let field_2 = fields.required("fact")?;
        let field_3 = fields.required("reason")?;
        let field_4 = fields.optional("resolved")?;
        let field_5 = fields.required("rule_id")?;
        let field_6 = fields.required("rule_version")?;
        let rest = fields.rest()?;
        Ok(Self {
            approver: field_0,
            basis_version: field_1,
            fact: field_2,
            reason: field_3,
            resolved: field_4,
            rule_id: field_5,
            rule_version: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NeededApproval {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approver", &self.approver)?;
        crate::models::codec::put_some(out, "basis_version", &self.basis_version)?;
        out.put("fact", &self.fact)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::put_some(out, "resolved", &self.resolved)?;
        out.put("rule_id", &self.rule_id)?;
        out.put("rule_version", &self.rule_version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NeededApproval {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NeededApproval {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
