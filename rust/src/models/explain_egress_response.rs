// this file is @generated
use super::explain_verdict_dto::ExplainVerdictDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExplainEgressResponse {
    pub destination: String,

    pub verdict: ExplainVerdictDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExplainEgressResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(destination: impl Into<String>, verdict: impl Into<ExplainVerdictDto>) -> Self {
        Self {
            destination: destination.into(),
            verdict: verdict.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExplainEgressResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination")?;
        let field_1 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination: field_0,
            verdict: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExplainEgressResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination", &self.destination)?;
        out.put("verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExplainEgressResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExplainEgressResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
