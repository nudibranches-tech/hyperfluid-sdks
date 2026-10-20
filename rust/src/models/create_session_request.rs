// this file is @generated
use serde::{Deserialize, Serialize};

use super::session_workspace_request::SessionWorkspaceRequest;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateSessionRequest {
    /// Id of a `CatalogItem` returned from the catalog endpoint.
    pub catalog_id: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub workspace: Option<SessionWorkspaceRequest>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSessionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalog_id: impl Into<String>) -> Self {
        Self {
            catalog_id: catalog_id.into(),
            workspace: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `workspace`.
    #[must_use]
    pub fn workspace(mut self, workspace: impl Into<SessionWorkspaceRequest>) -> Self {
        self.workspace = Some(workspace.into());
        self
    }
}
