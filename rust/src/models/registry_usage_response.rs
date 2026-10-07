// this file is @generated
use serde::{Deserialize, Serialize};

use super::registry_project_usage_response::RegistryProjectUsageResponse;

/// The per-harbor registry usage / quota read model (ADR-0014 #2303).
///
/// Returns the **exact per-harbor quota limit** (from the Registry CR
/// `spec.storage_quota_gb`; `null` ⇒ inherits the org `OrgStorage` quota), plus
/// repository / tag **counts** and a **best-effort** size sum derived from the
/// manifests the caller can pull. **Byte-level per-project usage accounting is
/// DEFERRED to #2300** (push-time blob accounting in the broker); until then
/// `byte_usage_pending = true` flags every size field as approximate and not
/// authoritative — the UI (#2307) must label it as such.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RegistryUsageResponse {
    /// Best-effort total size in bytes (`Σ config + layers` over visible tags).
    /// **Approximate** — see `byte_usage_pending`.
    pub approximate_size_bytes: i64,

    /// `true` in v1: byte-level usage is best-effort (summed from manifests the
    /// caller can see, blobs double-counted across projects à la Harbor) and
    /// **authoritative per-project byte accounting is pending #2300**. The UI
    /// must surface size as approximate while this is `true`.
    pub byte_usage_pending: bool,

    /// Per-project rollup.
    pub projects: Vec<RegistryProjectUsageResponse>,

    /// Per-org storage quota in GB (exact, via the Ceph tenant `max_size`).
    /// `null` means the registry inherits the org's `OrgStorage` quota (the
    /// effective limit is resolved by the operator and not on the CR spec).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub quota_limit_gb: Option<i32>,

    /// Total repositories the caller can see (all projects, gated by org role).
    pub repository_count: i64,

    /// Total tags across those repositories.
    pub tag_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryUsageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approximate_size_bytes: i64,
        byte_usage_pending: bool,
        projects: Vec<RegistryProjectUsageResponse>,
        repository_count: i64,
        tag_count: i64,
    ) -> Self {
        Self {
            approximate_size_bytes,
            byte_usage_pending,
            projects,
            quota_limit_gb: None,
            repository_count,
            tag_count,
            extra: serde_json::Map::new(),
        }
    }
}
