// this file is @generated
use serde::{Deserialize, Serialize};

use super::session_workspace::SessionWorkspace;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateSessionResponse {
    pub catalog_id: String,

    /// Opencode session id (forwarded verbatim from the upstream response).
    /// Named `id` so the frontend's `AgentSession` shape lines up with both
    /// this create response and the normalized session list.
    pub id: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub workspace: Option<SessionWorkspace>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSessionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalog_id: impl Into<String>, id: impl Into<String>) -> Self {
        Self {
            catalog_id: catalog_id.into(),
            id: id.into(),
            workspace: None,
            extra: serde_json::Map::new(),
        }
    }
}
