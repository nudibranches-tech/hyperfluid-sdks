// this file is @generated
use super::warning_severity::WarningSeverity;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeleteWarning {
    pub message: String,

    pub severity: WarningSeverity,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeleteWarning {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, severity: impl Into<WarningSeverity>) -> Self {
        Self {
            message: message.into(),
            severity: severity.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeleteWarning {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("message")?;
        let field_1 = fields.required("severity")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            severity: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeleteWarning {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("message", &self.message)?;
        out.put("severity", &self.severity)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeleteWarning {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeleteWarning {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
