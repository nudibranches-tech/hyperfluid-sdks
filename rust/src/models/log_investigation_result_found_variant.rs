// this file is @generated
use super::{
    evidence::Evidence, investigation_confidence::InvestigationConfidence,
    suggested_fix::SuggestedFix,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationResultFoundVariant {
    /// At most 1200 characters, plain text.
    pub cause: String,

    pub confidence: InvestigationConfidence,

    /// 1 to 8 entries.
    pub evidence: Vec<Evidence>,

    /// 0 to 4 entries.
    pub fixes: Vec<SuggestedFix>,

    pub outcome: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationResultFoundVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cause: impl Into<String>,
        confidence: impl Into<InvestigationConfidence>,
        evidence: Vec<Evidence>,
        fixes: Vec<SuggestedFix>,
    ) -> Self {
        Self {
            cause: cause.into(),
            confidence: confidence.into(),
            evidence,
            fixes,
            outcome: "found".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationResultFoundVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cause")?;
        let field_1 = fields.required("confidence")?;
        let field_2 = fields.required("evidence")?;
        let field_3 = fields.required("fixes")?;
        let field_4 = fields.required("outcome")?;
        let rest = fields.rest()?;
        Ok(Self {
            cause: field_0,
            confidence: field_1,
            evidence: field_2,
            fixes: field_3,
            outcome: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationResultFoundVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cause", &self.cause)?;
        out.put("confidence", &self.confidence)?;
        out.put("evidence", &self.evidence)?;
        out.put("fixes", &self.fixes)?;
        out.put("outcome", &self.outcome)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationResultFoundVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationResultFoundVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
