// this file is @generated
use serde::{Deserialize, Serialize};

/// One opencode permission request that is CURRENTLY pending (awaiting a user
/// decision), normalized into the same `{ id, sessionId, action, resources }`
/// shape the frontend already derives from the live `permission.asked` event
/// stream. The list endpoint returns ALL pending requests across ALL sessions
/// of the workstation (parent + `task` sub-agents) so the browser can reconcile
/// prompts it never saw on the socket (reconnect, connection gap) and so a
/// prompt is never lost.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PendingPermission {
    /// The permission being requested (e.g. `bash`, `external_directory`).
    pub action: String,

    /// Opencode permission request id (`per_...`); reply via the existing
    /// `.../permissions/{rid}/reply` route.
    pub id: String,

    /// Human-readable subjects of the request: the request's `patterns` when
    /// present, else the single command / filepath from `metadata`, else empty.
    pub resources: Vec<String>,

    /// Opencode session id (`ses_...`) the request belongs to — parent or a
    /// `task` sub-agent's child session.
    pub session_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PendingPermission {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        id: impl Into<String>,
        resources: Vec<String>,
        session_id: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            id: id.into(),
            resources,
            session_id: session_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
