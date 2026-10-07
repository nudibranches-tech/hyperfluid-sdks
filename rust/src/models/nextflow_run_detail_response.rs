// this file is @generated
use serde::{Deserialize, Serialize};

/// A run's DB row plus the fields only the CR carries: the spec's
/// pipeline-execution parameters (never mirrored to the DB) and the status
/// fields the operator writes as the head progresses (read straight off the
/// CR here for the freshest value, ahead of the internal API's next call).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NextflowRunDetailResponse {
    /// Delete intermediate work files on success (CR-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cleanup: Option<bool>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub exit_code: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub harbor_id: uuid::Uuid,

    /// Head Job name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub head_job: Option<String>,

    pub id: uuid::Uuid,

    /// Root of the resume chain: the run whose launch directory this run uses.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub launch_root: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub launched_by: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    pub name: String,

    pub nextflow_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// Pipeline parameters as a JSON object (CR-only, not mirrored to the DB).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub params: Option<String>,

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

    /// Wall-clock ceiling of the head, in minutes (CR-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub timeout_minutes: Option<i32>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowRunDetailResponse {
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
            cleanup: None,
            created_at,
            exit_code: None,
            finished_at: None,
            harbor_id,
            head_job: None,
            id,
            launch_root: None,
            launched_by: None,
            message: None,
            name: name.into(),
            nextflow_id,
            organization_id,
            params: None,
            pipeline: pipeline.into(),
            profiles,
            resume_from: None,
            revision: None,
            session_id: None,
            started_at: None,
            status: status.into(),
            timeout_minutes: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
