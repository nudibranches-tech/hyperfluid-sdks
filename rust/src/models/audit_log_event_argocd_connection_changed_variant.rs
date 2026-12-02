// this file is @generated
use super::argocd_connection_changed_log::ArgocdConnectionChangedLog;

/// The organization's Argo CD connection was created, changed or removed (ADR-0081).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventArgocdConnectionChangedVariant {
    pub data: ArgocdConnectionChangedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventArgocdConnectionChangedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ArgocdConnectionChangedLog) -> Self {
        Self {
            data,
            r#type: "argocd_connection_changed".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventArgocdConnectionChangedVariant {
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

impl crate::models::codec::Encode for AuditLogEventArgocdConnectionChangedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventArgocdConnectionChangedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventArgocdConnectionChangedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
