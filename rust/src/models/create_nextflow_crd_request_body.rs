// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    nextflow_egress_request::NextflowEgressRequest, nextflow_head_request::NextflowHeadRequest,
    nextflow_scm_request::NextflowScmRequest, nextflow_storage_request::NextflowStorageRequest,
    nextflow_task_quota_request::NextflowTaskQuotaRequest,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateNextflowCrdRequestBody {
    /// Harbor buckets the head may read and write (ADR-0050 §6).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub buckets: Option<Vec<String>>,

    /// Nextflow configuration applied to every run of the environment.
    /// Capped at `validation::MAX_CONFIG_BYTES`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub config: Option<String>,

    /// Optional description (DB-only, not stored in the CRD).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub egress: Option<NextflowEgressRequest>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub head: Option<NextflowHeadRequest>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only;
    /// cannot start or end with a hyphen. Also the environment's CR name, so
    /// it must compose into a task namespace under 63 characters.
    pub name: String,

    /// Override the platform Nextflow runtime image. When omitted, the
    /// operator-default image is used. Replaces the platform image wholesale,
    /// including its launch wrapper and plugin allowlist.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub runtime_image: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scm: Option<NextflowScmRequest>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage: Option<NextflowStorageRequest>,

    /// User-defined tags (DB-only, not stored in the CRD). At most 20, each
    /// at most 64 characters.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub task_quota: Option<NextflowTaskQuotaRequest>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateNextflowCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            buckets: None,
            config: None,
            description: None,
            egress: None,
            head: None,
            name: name.into(),
            runtime_image: None,
            scm: None,
            storage: None,
            tags: None,
            task_quota: None,
            extra: serde_json::Map::new(),
        }
    }
}
