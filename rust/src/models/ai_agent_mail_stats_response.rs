// this file is @generated
use serde::{Deserialize, Serialize};

/// Mail activity counters as reported by the agent runtime. In-memory on the
/// pod: they reset on restart (persistent activity is a later milestone).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentMailStatsResponse {
    /// Whether the runtime has the mail interface configured.
    pub enabled: bool,

    /// Messages that could not be handled: an error reply, or a reply given up on
    /// after its send failed repeatedly. NOT incremented while a reply is still
    /// being retried — see `undelivered` for that.
    pub errors: i64,

    /// Messages dropped by the sender allowlist.
    pub ignored_senders: i64,

    /// RFC3339 timestamp of the last successful reply.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_reply_at: Option<String>,

    /// Messages fetched and processed, whatever the outcome.
    pub received: i64,

    /// Answers emailed back.
    pub replied: i64,

    /// Replies generated but not yet delivered, waiting on a send that keeps
    /// failing. A gauge, not a counter: it returns to zero when they go out or are
    /// given up on (at which point `errors` counts one).
    ///
    /// `serde(default)` so a console talking to an agent from before this field
    /// existed — mid-rollout — reads zero instead of failing the whole response.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub undelivered: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentMailStatsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enabled: bool,
        errors: i64,
        ignored_senders: i64,
        received: i64,
        replied: i64,
    ) -> Self {
        Self {
            enabled,
            errors,
            ignored_senders,
            last_reply_at: None,
            received,
            replied,
            undelivered: None,
            extra: serde_json::Map::new(),
        }
    }
}
