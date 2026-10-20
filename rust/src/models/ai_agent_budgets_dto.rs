// this file is @generated
use serde::{Deserialize, Serialize};

/// What the agent may spend answering one question. Both unset means the
/// runtime derives them from the serving's advertised context window.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct AiAgentBudgetsDto {
    /// Completion tokens per turn.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_completion_tokens: Option<i32>,

    /// Tool-call round-trips per question (runtime default 10).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_turns: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
