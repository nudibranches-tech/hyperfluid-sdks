// this file is @generated
use serde::{Deserialize, Serialize};

use super::ai_agent_session_turn::AiAgentSessionTurn;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentSessionTurnsResponse {
    pub turns: Vec<AiAgentSessionTurn>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentSessionTurnsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(turns: Vec<AiAgentSessionTurn>) -> Self {
        Self {
            turns,
            extra: serde_json::Map::new(),
        }
    }
}
