// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SystemOneUsage {
    /// Hyperfluid: the number of answered questions, the billed unit.
    pub decisions: Option<i32>,

    pub input_tokens: i64,

    pub output_tokens: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SystemOneUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(input_tokens: i64, output_tokens: i64) -> Self {
        Self {
            decisions: None,
            input_tokens,
            output_tokens,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SystemOneUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("decisions")?;
        let field_1 = fields.required("input_tokens")?;
        let field_2 = fields.required("output_tokens")?;
        let rest = fields.rest()?;
        Ok(Self {
            decisions: field_0,
            input_tokens: field_1,
            output_tokens: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SystemOneUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "decisions", &self.decisions)?;
        out.put("input_tokens", &self.input_tokens)?;
        out.put("output_tokens", &self.output_tokens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SystemOneUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SystemOneUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
