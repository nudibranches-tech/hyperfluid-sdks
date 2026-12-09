// this file is @generated

/// What a run read, wrote and cost.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunUsage {
    /// In millionths of a US dollar, at opencode's rates for the model; absent
    /// when the model's price is unknown.
    pub cost_micros: Option<i64>,

    pub model: Option<String>,

    /// Read from the prompt cache. A long run that reads none resends its whole context at full
    /// price every step: the cache is missing.
    pub tokens_cache_read: Option<i64>,

    /// Written to the prompt cache.
    pub tokens_cache_write: Option<i64>,

    /// What was read at full price: `tokens_in` less the cache. Absent for a run that did not
    /// record its cache usage.
    pub tokens_fresh: Option<i64>,

    /// Every token read: fresh input and prompt cache.
    pub tokens_in: i64,

    /// Written: output and reasoning.
    pub tokens_out: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(tokens_in: i64, tokens_out: i64) -> Self {
        Self {
            cost_micros: None,
            model: None,
            tokens_cache_read: None,
            tokens_cache_write: None,
            tokens_fresh: None,
            tokens_in,
            tokens_out,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cost_micros")?;
        let field_1 = fields.optional("model")?;
        let field_2 = fields.optional("tokens_cache_read")?;
        let field_3 = fields.optional("tokens_cache_write")?;
        let field_4 = fields.optional("tokens_fresh")?;
        let field_5 = fields.required("tokens_in")?;
        let field_6 = fields.required("tokens_out")?;
        let rest = fields.rest()?;
        Ok(Self {
            cost_micros: field_0,
            model: field_1,
            tokens_cache_read: field_2,
            tokens_cache_write: field_3,
            tokens_fresh: field_4,
            tokens_in: field_5,
            tokens_out: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cost_micros", &self.cost_micros)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "tokens_cache_read", &self.tokens_cache_read)?;
        crate::models::codec::put_some(out, "tokens_cache_write", &self.tokens_cache_write)?;
        crate::models::codec::put_some(out, "tokens_fresh", &self.tokens_fresh)?;
        out.put("tokens_in", &self.tokens_in)?;
        out.put("tokens_out", &self.tokens_out)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
