// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    nextflow_crd_status_response::NextflowCrdStatusResponse,
    nextflow_egress_request::NextflowEgressRequest, nextflow_head_request::NextflowHeadRequest,
    nextflow_scm_request::NextflowScmRequest, nextflow_storage_request::NextflowStorageRequest,
    nextflow_task_quota_request::NextflowTaskQuotaRequest,
};

/// The live `Nextflow` CRD spec (source of truth in K8s) plus the
/// operator-owned `status`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct NextflowCrdResponse {
    pub buckets: Vec<String>,

    /// Nextflow config text applied to every run; empty = none set.
    pub config: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub egress: Option<NextflowEgressRequest>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub head: Option<NextflowHeadRequest>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub runtime_image: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scm: Option<NextflowScmRequest>,

    pub status: NextflowCrdStatusResponse,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage: Option<NextflowStorageRequest>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub task_quota: Option<NextflowTaskQuotaRequest>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowCrdResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        buckets: Vec<String>,
        config: impl Into<String>,
        status: NextflowCrdStatusResponse,
    ) -> Self {
        Self {
            buckets,
            config: config.into(),
            egress: None,
            head: None,
            runtime_image: None,
            scm: None,
            status,
            storage: None,
            task_quota: None,
            extra: serde_json::Map::new(),
        }
    }
}
