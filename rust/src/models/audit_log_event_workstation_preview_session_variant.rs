// this file is @generated
use super::workstation_preview_session_log::WorkstationPreviewSessionLog;

/// A preview session was opened into a workstation while the organization
/// was in audit mode with `PreviewPosture::Record`. Records that an
/// unrecorded interactive channel was available, and for how long, which
/// is the fact a reviewer needs even without its contents.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventWorkstationPreviewSessionVariant {
    pub data: WorkstationPreviewSessionLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventWorkstationPreviewSessionVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: WorkstationPreviewSessionLog) -> Self {
        Self {
            data,
            r#type: "workstation_preview_session".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventWorkstationPreviewSessionVariant {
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

impl crate::models::codec::Encode for AuditLogEventWorkstationPreviewSessionVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventWorkstationPreviewSessionVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventWorkstationPreviewSessionVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
