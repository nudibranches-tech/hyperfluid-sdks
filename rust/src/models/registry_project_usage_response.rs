// this file is @generated
use serde::{Deserialize, Serialize};

/// Per-project usage rollup within the registry (counts + best-effort size).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RegistryProjectUsageResponse {
    /// Best-effort sum of manifest sizes (`config + layers`) across this
    /// project's tags, in bytes. **Approximate** — see
    /// [`byte_usage_pending`](RegistryUsageResponse::byte_usage_pending).
    pub approximate_size_bytes: i64,

    /// The `<project-name>` segment.
    pub project: String,

    /// Number of repositories under this project (the caller can pull from).
    pub repository_count: i64,

    /// Total number of tags across this project's repositories.
    pub tag_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryProjectUsageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approximate_size_bytes: i64,
        project: impl Into<String>,
        repository_count: i64,
        tag_count: i64,
    ) -> Self {
        Self {
            approximate_size_bytes,
            project: project.into(),
            repository_count,
            tag_count,
            extra: serde_json::Map::new(),
        }
    }
}
