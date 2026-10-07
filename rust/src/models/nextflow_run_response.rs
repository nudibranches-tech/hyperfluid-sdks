// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NextflowRunResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub exit_code: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub launched_by: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub name: String,

    pub nextflow_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub pipeline: String,

    pub profiles: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resume_from: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub revision: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub session_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub status: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowRunResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        nextflow_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        pipeline: impl Into<String>,
        profiles: Vec<String>,
        status: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            exit_code: None,
            finished_at: None,
            harbor_id,
            id,
            launched_by: None,
            message: None,
            name: name.into(),
            nextflow_id,
            organization_id,
            pipeline: pipeline.into(),
            profiles,
            resume_from: None,
            revision: None,
            session_id: None,
            started_at: None,
            status: status.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
