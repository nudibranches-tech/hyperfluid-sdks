// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DecisionUsage {
    pub decisions: i32,

    pub prompt_tokens: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecisionUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(decisions: i32, prompt_tokens: i64) -> Self {
        Self {
            decisions,
            prompt_tokens,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DecisionUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("decisions")?;
        let field_1 = fields.required("prompt_tokens")?;
        let rest = fields.rest()?;
        Ok(Self {
            decisions: field_0,
            prompt_tokens: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecisionUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("decisions", &self.decisions)?;
        out.put("prompt_tokens", &self.prompt_tokens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecisionUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecisionUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
