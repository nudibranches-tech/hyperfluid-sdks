// this file is @generated
use serde::{Deserialize, Serialize};

use super::nextflow_run_counts_response::NextflowRunCountsResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NextflowResponse {
    /// Whether the environment may currently accept a new run: not in
    /// `Error` phase, and (when known - the CR is only read on the
    /// single-item paths, never per row on the list) not being deleted.
    pub accepts_runs: bool,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolved_runtime_image: Option<String>,

    pub run_counts: NextflowRunCountsResponse,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub runtime_image: Option<String>,

    pub slug: String,

    pub status: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_size: Option<String>,

    pub tags: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub task_namespace: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub work_volume_capacity: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        accepts_runs: bool,
        created_at: chrono::DateTime<chrono::Utc>,
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        run_counts: NextflowRunCountsResponse,
        slug: impl Into<String>,
        status: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            accepts_runs,
            created_at,
            description: description.into(),
            harbor_id,
            id,
            name: name.into(),
            organization_id,
            resolved_runtime_image: None,
            run_counts,
            runtime_image: None,
            slug: slug.into(),
            status: status.into(),
            storage_size: None,
            tags,
            task_namespace: None,
            updated_at,
            work_volume_capacity: None,
            extra: serde_json::Map::new(),
        }
    }
}
