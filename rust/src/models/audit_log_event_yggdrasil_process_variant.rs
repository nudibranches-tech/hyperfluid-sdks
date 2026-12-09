// this file is @generated
use super::yggdrasil_process_log::YggdrasilProcessLog;

/// A step of Yggdrasil's engineering process (ADR-0060 D13.6): an approval or its dismissal,
/// an apply queued, done or sent back, a release cut, a sign-off, a pin, a Return, a run of
/// the Builder started. The record of truth, which outlives the Change and the product; the
/// Change's activity is a display copy.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventYggdrasilProcessVariant {
    pub data: YggdrasilProcessLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventYggdrasilProcessVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: YggdrasilProcessLog) -> Self {
        Self {
            data,
            r#type: "yggdrasil_process".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventYggdrasilProcessVariant {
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

impl crate::models::codec::Encode for AuditLogEventYggdrasilProcessVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventYggdrasilProcessVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventYggdrasilProcessVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
