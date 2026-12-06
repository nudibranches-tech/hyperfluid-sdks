// this file is @generated
use super::log_investigation_result::LogInvestigationResult;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationEventResultVariant {
    pub kind: String,

    pub result: LogInvestigationResult,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationEventResultVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(result: impl Into<LogInvestigationResult>) -> Self {
        Self {
            kind: "result".into(),
            result: result.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationEventResultVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("result")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            result: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationEventResultVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("result", &self.result)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationEventResultVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationEventResultVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
