// this file is @generated
use serde::{Deserialize, Serialize};

use super::workstation_repository_response::WorkstationRepositoryResponse;

/// Result of adding a repository to a workstation.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AddWorkstationRepositoryResponse {
    /// Whether the repository was cloned into the running pod straight away.
    /// `false` means the workstation was not running (or the clone failed, e.g.
    /// egress down) — the declared state is saved either way and the entrypoint
    /// clones it on the pod's next start.
    pub cloned: bool,

    /// Clone failure detail when `cloned` is false and the pod was reachable.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub repository: WorkstationRepositoryResponse,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AddWorkstationRepositoryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cloned: bool, repository: WorkstationRepositoryResponse) -> Self {
        Self {
            cloned,
            message: None,
            repository,
            extra: serde_json::Map::new(),
        }
    }
}
