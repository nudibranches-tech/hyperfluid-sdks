// this file is @generated

/// How much of the model's context the conversation uses, from the last
/// assistant message's tokens.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeContextUsage {
    pub cache_read: i64,

    pub cache_write: i64,

    /// Cost of the conversation so far, in USD, when reported.
    pub cost: Option<f64>,

    pub input: i64,

    /// The model's context window, when known.
    pub limit_tokens: Option<i64>,

    /// The model of the last assistant message, `<provider>/<model>`.
    pub model: Option<String>,

    pub output: i64,

    pub reasoning: i64,

    /// input + cache read + output + reasoning.
    pub used_tokens: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeContextUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cache_read: i64,
        cache_write: i64,
        input: i64,
        output: i64,
        reasoning: i64,
        used_tokens: i64,
    ) -> Self {
        Self {
            cache_read,
            cache_write,
            cost: None,
            input,
            limit_tokens: None,
            model: None,
            output,
            reasoning,
            used_tokens,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeContextUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cache_read")?;
        let field_1 = fields.required("cache_write")?;
        let field_2 = fields.optional("cost")?;
        let field_3 = fields.required("input")?;
        let field_4 = fields.optional("limit_tokens")?;
        let field_5 = fields.optional("model")?;
        let field_6 = fields.required("output")?;
        let field_7 = fields.required("reasoning")?;
        let field_8 = fields.required("used_tokens")?;
        let rest = fields.rest()?;
        Ok(Self {
            cache_read: field_0,
            cache_write: field_1,
            cost: field_2,
            input: field_3,
            limit_tokens: field_4,
            model: field_5,
            output: field_6,
            reasoning: field_7,
            used_tokens: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeContextUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cache_read", &self.cache_read)?;
        out.put("cache_write", &self.cache_write)?;
        crate::models::codec::put_some(out, "cost", &self.cost)?;
        out.put("input", &self.input)?;
        crate::models::codec::put_some(out, "limit_tokens", &self.limit_tokens)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("output", &self.output)?;
        out.put("reasoning", &self.reasoning)?;
        out.put("used_tokens", &self.used_tokens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeContextUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeContextUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
