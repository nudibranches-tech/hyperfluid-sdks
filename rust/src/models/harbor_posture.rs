// this file is @generated
use serde::{Deserialize, Serialize};

/// Per-harbor posture rollup within one [`OrganizationWorkloadView`] — the
/// SAME field shape as [`OrgPosture`]'s scan-derived counts, scoped one level
/// narrower (harbor instead of org/platform/unattributed).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HarborPosture {
    pub critical: i64,

    pub exposed_with_critical: i64,

    pub fixable: i64,

    pub harbor_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_slug: Option<String>,

    pub high: i64,

    pub images: i64,

    pub no_policy: i64,

    pub stale_scans: i64,

    pub workloads: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborPosture {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        critical: i64,
        exposed_with_critical: i64,
        fixable: i64,
        harbor_id: uuid::Uuid,
        high: i64,
        images: i64,
        no_policy: i64,
        stale_scans: i64,
        workloads: i64,
    ) -> Self {
        Self {
            critical,
            exposed_with_critical,
            fixable,
            harbor_id,
            harbor_slug: None,
            high,
            images,
            no_policy,
            stale_scans,
            workloads,
            extra: serde_json::Map::new(),
        }
    }
}
