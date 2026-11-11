// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SystemOneAnswerChoiceVariant {
    /// The most probable choice name (the first one on a tie).
    pub choice: String,

    pub confidence: f64,

    /// Every choice of the question, keyed by name, summing to 1.
    pub probabilities: std::collections::HashMap<String, f64>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SystemOneAnswerChoiceVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        choice: impl Into<String>,
        confidence: f64,
        probabilities: std::collections::HashMap<String, f64>,
    ) -> Self {
        Self {
            choice: choice.into(),
            confidence,
            probabilities,
            r#type: "choice".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SystemOneAnswerChoiceVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("choice")?;
        let field_1 = fields.required("confidence")?;
        let field_2 = fields.required("probabilities")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            choice: field_0,
            confidence: field_1,
            probabilities: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SystemOneAnswerChoiceVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("choice", &self.choice)?;
        out.put("confidence", &self.confidence)?;
        out.put("probabilities", &self.probabilities)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SystemOneAnswerChoiceVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SystemOneAnswerChoiceVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
