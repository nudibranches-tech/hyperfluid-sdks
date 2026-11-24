// this file is @generated
use super::red_team_finding_triaged_log::RedTeamFindingTriagedLog;

/// A member changed a Red Team finding's triage state, or recorded their
/// validation of a `needs_validation` lead. Ids and states only: the
/// reason stays in the module's triage trail.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventRedTeamFindingTriagedVariant {
    pub data: RedTeamFindingTriagedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventRedTeamFindingTriagedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: RedTeamFindingTriagedLog) -> Self {
        Self {
            data,
            r#type: "red_team_finding_triaged".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventRedTeamFindingTriagedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditLogEventRedTeamFindingTriagedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventRedTeamFindingTriagedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventRedTeamFindingTriagedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
