// this file is @generated
use super::{verdict_evidence::VerdictEvidence, verdict_rule::VerdictRule};

/// A data-access verdict on an AI agent's service account. While `active`, the
/// account reads nothing on any data dock.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AgentVerdictDto {
    pub active: bool,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub evidence: VerdictEvidence,

    pub id: uuid::Uuid,

    pub lift_reason: Option<String>,

    pub lifted_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The Keycloak subject of the human who lifted it.
    pub lifted_by: Option<String>,

    /// The name of the human who lifted it, when it can be resolved.
    pub lifted_by_name: Option<String>,

    pub organization_id: uuid::Uuid,

    pub rule: VerdictRule,

    pub service_account_id: uuid::Uuid,

    /// The account's name, when it can be resolved.
    pub service_account_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AgentVerdictDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        active: bool,
        created_at: chrono::DateTime<chrono::Utc>,
        evidence: impl Into<VerdictEvidence>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        rule: impl Into<VerdictRule>,
        service_account_id: uuid::Uuid,
    ) -> Self {
        Self {
            active,
            created_at,
            evidence: evidence.into(),
            id,
            lift_reason: None,
            lifted_at: None,
            lifted_by: None,
            lifted_by_name: None,
            organization_id,
            rule: rule.into(),
            service_account_id,
            service_account_name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AgentVerdictDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("active")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("evidence")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.optional("lift_reason")?;
        let field_5 = fields.optional("lifted_at")?;
        let field_6 = fields.optional("lifted_by")?;
        let field_7 = fields.optional("lifted_by_name")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.required("rule")?;
        let field_10 = fields.required("service_account_id")?;
        let field_11 = fields.optional("service_account_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            active: field_0,
            created_at: field_1,
            evidence: field_2,
            id: field_3,
            lift_reason: field_4,
            lifted_at: field_5,
            lifted_by: field_6,
            lifted_by_name: field_7,
            organization_id: field_8,
            rule: field_9,
            service_account_id: field_10,
            service_account_name: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AgentVerdictDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("active", &self.active)?;
        out.put("created_at", &self.created_at)?;
        out.put("evidence", &self.evidence)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "lift_reason", &self.lift_reason)?;
        crate::models::codec::put_some(out, "lifted_at", &self.lifted_at)?;
        crate::models::codec::put_some(out, "lifted_by", &self.lifted_by)?;
        crate::models::codec::put_some(out, "lifted_by_name", &self.lifted_by_name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("rule", &self.rule)?;
        out.put("service_account_id", &self.service_account_id)?;
        crate::models::codec::put_some(out, "service_account_name", &self.service_account_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AgentVerdictDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AgentVerdictDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
