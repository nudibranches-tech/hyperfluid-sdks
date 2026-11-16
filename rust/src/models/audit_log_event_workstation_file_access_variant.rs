// this file is @generated
use super::workstation_file_access_log::WorkstationFileAccessLog;

/// An IDE file operation on a dev workstation (read, write, upload,
/// download, move, delete, search), recorded as metadata only because the
/// organization is in workstation audit mode (ADR-0058 D0.4, D10.6). Same
/// audience and same exclusion as [`Self::WorkstationAgentRequest`]: owner
/// transcript only, never a tenant `audit_log:read` listing.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventWorkstationFileAccessVariant {
    pub data: WorkstationFileAccessLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventWorkstationFileAccessVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: WorkstationFileAccessLog) -> Self {
        Self {
            data,
            r#type: "workstation_file_access".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventWorkstationFileAccessVariant {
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

impl crate::models::codec::Encode for AuditLogEventWorkstationFileAccessVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventWorkstationFileAccessVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventWorkstationFileAccessVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
