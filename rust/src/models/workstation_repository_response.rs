// this file is @generated
use serde::{Deserialize, Serialize};

/// One repository of a workstation, as the console shows it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkstationRepositoryResponse {
    /// Directory the repo is cloned into, relative to `/workspace`. This is the
    /// value to pass as the `repo` parameter on the git and file endpoints.
    pub dir: String,

    /// `null` for the primary repository: it has no row of its own and cannot be
    /// removed (it is the workstation's identity, fixed at create time).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub id: Option<uuid::Uuid>,

    pub is_primary: bool,

    pub provider: String,

    pub repo_ref: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationRepositoryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        dir: impl Into<String>,
        is_primary: bool,
        provider: impl Into<String>,
        repo_ref: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            dir: dir.into(),
            id: None,
            is_primary,
            provider: provider.into(),
            repo_ref: repo_ref.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
