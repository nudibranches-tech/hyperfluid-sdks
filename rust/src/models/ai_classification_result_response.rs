// this file is @generated
use super::sensitivity_level::SensitivityLevel;

/// Response for AI classification result.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiClassificationResultResponse {
    pub compliance_tags: Vec<String>,

    pub confidence: f32,

    pub reasoning: String,

    pub sensitivity: SensitivityLevel,

    pub table_fqdn: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiClassificationResultResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        compliance_tags: Vec<String>,
        confidence: f32,
        reasoning: impl Into<String>,
        sensitivity: impl Into<SensitivityLevel>,
        table_fqdn: impl Into<String>,
    ) -> Self {
        Self {
            compliance_tags,
            confidence,
            reasoning: reasoning.into(),
            sensitivity: sensitivity.into(),
            table_fqdn: table_fqdn.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiClassificationResultResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("compliance_tags")?;
        let field_1 = fields.required("confidence")?;
        let field_2 = fields.required("reasoning")?;
        let field_3 = fields.required("sensitivity")?;
        let field_4 = fields.required("table_fqdn")?;
        let rest = fields.rest()?;
        Ok(Self {
            compliance_tags: field_0,
            confidence: field_1,
            reasoning: field_2,
            sensitivity: field_3,
            table_fqdn: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiClassificationResultResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("compliance_tags", &self.compliance_tags)?;
        out.put("confidence", &self.confidence)?;
        out.put("reasoning", &self.reasoning)?;
        out.put("sensitivity", &self.sensitivity)?;
        out.put("table_fqdn", &self.table_fqdn)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiClassificationResultResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiClassificationResultResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
