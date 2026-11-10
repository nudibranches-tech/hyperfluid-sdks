// this file is @generated

/// What the agent may spend answering one question. Both unset means the
/// runtime derives them from the serving's advertised context window.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AiAgentBudgetsDto {
    /// Completion tokens per turn.
    pub max_completion_tokens: Option<i32>,

    /// Tool-call round-trips per question (runtime default 10).
    pub max_turns: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentBudgetsDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            max_completion_tokens: None,
            max_turns: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `max_completion_tokens`.
    #[must_use]
    pub fn max_completion_tokens(mut self, max_completion_tokens: impl Into<i32>) -> Self {
        self.max_completion_tokens = Some(max_completion_tokens.into());
        self
    }

    /// Sets `max_turns`.
    #[must_use]
    pub fn max_turns(mut self, max_turns: impl Into<i32>) -> Self {
        self.max_turns = Some(max_turns.into());
        self
    }
}

impl crate::models::codec::Decode for AiAgentBudgetsDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("max_completion_tokens")?;
        let field_1 = fields.optional("max_turns")?;
        let rest = fields.rest()?;
        Ok(Self {
            max_completion_tokens: field_0,
            max_turns: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentBudgetsDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "max_completion_tokens", &self.max_completion_tokens)?;
        crate::models::codec::put_some(out, "max_turns", &self.max_turns)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentBudgetsDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentBudgetsDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
