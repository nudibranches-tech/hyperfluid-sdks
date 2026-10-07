// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineResponseData {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The harbor the pipeline belongs to; the pipeline runs in that harbor's
    /// namespace.
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub org_id: uuid::Uuid,

    /// `true` while the pipeline is scheduling runs — the inverse of
    /// [`Self::suspended`], kept as the field older clients read.
    pub status: bool,

    /// Whether the underlying CronJob is suspended (no new scheduled runs).
    /// Read from the pipeline CRD, so it reflects what the cluster will do
    /// rather than what the console last asked for.
    pub suspended: bool,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineResponseData {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        org_id: uuid::Uuid,
        status: bool,
        suspended: bool,
        r#type: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            harbor_id,
            id,
            name: name.into(),
            org_id,
            status,
            suspended,
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
