// this file is @generated
use serde::{Deserialize, Serialize};

/// A tool invocation: read / edit / write / bash / grep / glob / list / ...
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MessagePartToolVariant {
    /// opencode tool-call id (`call_...`, `part.callID`). Lets a pending
    /// interactive request (e.g. the `question` tool) be matched back to
    /// the message part it came from, so the UI can render the prompt
    /// inline in the thread.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub call_id: Option<String>,

    /// opencode part id (`prt_...`); see `Text::id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<String>,

    /// Tool input args, verbatim (e.g. `{ "filePath": "src/main.rs" }`).
    pub input: std::collections::HashMap<String, serde_json::Value>,

    pub kind: String,

    /// Tool output text, truncated to keep payloads sane.
    pub output: String,

    /// pending | running | completed | error
    pub status: String,

    /// Human title opencode renders (e.g. "Read README.md").
    pub title: String,

    /// Tool name (e.g. "read", "edit", "bash").
    pub tool: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartToolVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        input: std::collections::HashMap<String, serde_json::Value>,
        output: impl Into<String>,
        status: impl Into<String>,
        title: impl Into<String>,
        tool: impl Into<String>,
    ) -> Self {
        Self {
            call_id: None,
            id: None,
            input,
            kind: "tool".into(),
            output: output.into(),
            status: status.into(),
            title: title.into(),
            tool: tool.into(),
            extra: serde_json::Map::new(),
        }
    }
}
