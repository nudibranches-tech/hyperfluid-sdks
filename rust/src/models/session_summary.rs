// this file is @generated
use serde::{Deserialize, Serialize};

use super::session_workspace::SessionWorkspace;

/// A session row for the chat session rail. `title` is whatever opencode
/// stored at create time — for our sessions that is the agent preset name
/// (e.g. "Code Helper"), so the rail reads as a list of named conversations
/// instead of opaque ids.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SessionSummary {
    /// ISO-8601 created timestamp from opencode's `time.created` (epoch ms).
    pub created_at: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub directory: Option<String>,

    /// Opencode session id (`ses_...`).
    pub id: String,

    /// Parent session id when this is a `task` sub-agent's child session
    /// (opencode's `parentID`). Lets the frontend scope prompts to a session's
    /// family and keep child sessions out of the rail.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parent_id: Option<String>,

    /// Human title set at create time; empty if opencode had none.
    pub title: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub workspace: Option<SessionWorkspace>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SessionSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: impl Into<String>,
        id: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            created_at: created_at.into(),
            directory: None,
            id: id.into(),
            parent_id: None,
            title: title.into(),
            workspace: None,
            extra: serde_json::Map::new(),
        }
    }
}
