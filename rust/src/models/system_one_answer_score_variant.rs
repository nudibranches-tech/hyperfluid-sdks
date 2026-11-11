// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SystemOneAnswerScoreVariant {
    pub confidence: f64,

    /// Level index (`"0"`, `"1"`, …) → the requested level.
    pub legend: std::collections::HashMap<String, serde_json::Value>,

    /// Level index → probability, summing to 1.
    pub probabilities: std::collections::HashMap<String, f64>,

    /// Expected level: the probability-weighted average of the level indexes.
    pub score: f64,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SystemOneAnswerScoreVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        confidence: f64,
        legend: std::collections::HashMap<String, serde_json::Value>,
        probabilities: std::collections::HashMap<String, f64>,
        score: f64,
    ) -> Self {
        Self {
            confidence,
            legend,
            probabilities,
            score,
            r#type: "score".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SystemOneAnswerScoreVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("confidence")?;
        let field_1 = fields.required("legend")?;
        let field_2 = fields.required("probabilities")?;
        let field_3 = fields.required("score")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            confidence: field_0,
            legend: field_1,
            probabilities: field_2,
            score: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SystemOneAnswerScoreVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("confidence", &self.confidence)?;
        out.put("legend", &self.legend)?;
        out.put("probabilities", &self.probabilities)?;
        out.put("score", &self.score)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SystemOneAnswerScoreVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SystemOneAnswerScoreVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
