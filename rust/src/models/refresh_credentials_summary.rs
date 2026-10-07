// this file is @generated
use serde::{Deserialize, Serialize};

/// Summary returned by `PipelineCrdPublisher::refresh_pipeline_credentials`.
/// Lists which backing source (`legacy` per-DataDock Vault, `shared_rgw` per-Org
/// RGW) supplied creds for each S3 connection that was rewritten.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RefreshCredentialsSummary {
    pub pipeline_id: uuid::Uuid,

    pub refreshed_at: chrono::DateTime<chrono::Utc>,

    /// Backing source per refreshed S3 connection. Values are `"legacy"` or
    /// `"shared_rgw"`. Duplicates are kept so callers can see one entry per
    /// connection that was patched.
    pub sources: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RefreshCredentialsSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        pipeline_id: uuid::Uuid,
        refreshed_at: chrono::DateTime<chrono::Utc>,
        sources: Vec<String>,
    ) -> Self {
        Self {
            pipeline_id,
            refreshed_at,
            sources,
            extra: serde_json::Map::new(),
        }
    }
}
