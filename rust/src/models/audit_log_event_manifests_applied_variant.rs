// this file is @generated
use super::manifests_applied_log::ManifestsAppliedLog;

/// A caller applied (or dry-ran) a set of manifests to an environment
/// (`manifests/apply`, ADR-0072). Counts only: never a document.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventManifestsAppliedVariant {
    pub data: ManifestsAppliedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventManifestsAppliedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ManifestsAppliedLog) -> Self {
        Self {
            data,
            r#type: "manifests_applied".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventManifestsAppliedVariant {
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

impl crate::models::codec::Encode for AuditLogEventManifestsAppliedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventManifestsAppliedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventManifestsAppliedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
