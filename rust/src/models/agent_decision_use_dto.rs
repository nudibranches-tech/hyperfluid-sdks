// this file is @generated

/// One use of a decision model.
#[derive(Clone, Debug, PartialEq)]
pub struct AgentDecisionUseDto {
    /// Shared decision model or flavor name, e.g. `decide-s`.
    pub model: String,

    /// Probability to reach, strictly between 0 and 1. Absent = runtime default.
    pub threshold: Option<f64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AgentDecisionUseDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(model: impl Into<String>) -> Self {
        Self {
            model: model.into(),
            threshold: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `threshold`.
    #[must_use]
    pub fn threshold(mut self, threshold: impl Into<f64>) -> Self {
        self.threshold = Some(threshold.into());
        self
    }
}

impl crate::models::codec::Decode for AgentDecisionUseDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("model")?;
        let field_1 = fields.optional("threshold")?;
        let rest = fields.rest()?;
        Ok(Self {
            model: field_0,
            threshold: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AgentDecisionUseDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("model", &self.model)?;
        crate::models::codec::put_some(out, "threshold", &self.threshold)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AgentDecisionUseDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AgentDecisionUseDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
