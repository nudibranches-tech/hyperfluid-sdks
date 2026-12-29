// this file is @generated

/// What a call used, and how that is known.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PeerCallUsage {
    pub cached_tokens: Option<i64>,

    pub completion_tokens: Option<i64>,

    /// `reported` by the engine, `estimated`, `interrupted`, `abandoned`,
    /// `not_metered` or `unanswered`.
    pub counted: String,

    pub prompt_tokens: Option<i64>,

    pub quantity: Option<i64>,

    /// `documents`, `characters`, `images` or `audio_seconds`, for a call that
    /// is not counted in tokens.
    pub unit: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PeerCallUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(counted: impl Into<String>) -> Self {
        Self {
            cached_tokens: None,
            completion_tokens: None,
            counted: counted.into(),
            prompt_tokens: None,
            quantity: None,
            unit: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PeerCallUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cached_tokens")?;
        let field_1 = fields.optional("completion_tokens")?;
        let field_2 = fields.required("counted")?;
        let field_3 = fields.optional("prompt_tokens")?;
        let field_4 = fields.optional("quantity")?;
        let field_5 = fields.optional("unit")?;
        let rest = fields.rest()?;
        Ok(Self {
            cached_tokens: field_0,
            completion_tokens: field_1,
            counted: field_2,
            prompt_tokens: field_3,
            quantity: field_4,
            unit: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PeerCallUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cached_tokens", &self.cached_tokens)?;
        crate::models::codec::put_some(out, "completion_tokens", &self.completion_tokens)?;
        out.put("counted", &self.counted)?;
        crate::models::codec::put_some(out, "prompt_tokens", &self.prompt_tokens)?;
        crate::models::codec::put_some(out, "quantity", &self.quantity)?;
        crate::models::codec::put_some(out, "unit", &self.unit)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PeerCallUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PeerCallUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
