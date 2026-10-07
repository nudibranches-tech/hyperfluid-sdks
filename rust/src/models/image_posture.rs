// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    fixable_counts::FixableCounts, org_ref::OrgRef, scan_state::ScanState,
    vulnerability_counts::VulnerabilityCounts,
};

/// One digest's cross-workload posture, the `top_images`/`stale` row shape.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ImagePosture {
    pub counts: VulnerabilityCounts,

    pub digest: String,

    pub fixable: FixableCounts,

    pub image_ref: String,

    pub organizations: Vec<OrgRef>,

    pub scan_state: ScanState,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scanned_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub severity_max: Option<String>,

    pub workloads: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImagePosture {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        counts: VulnerabilityCounts,
        digest: impl Into<String>,
        fixable: FixableCounts,
        image_ref: impl Into<String>,
        organizations: Vec<OrgRef>,
        scan_state: ScanState,
        workloads: i64,
    ) -> Self {
        Self {
            counts,
            digest: digest.into(),
            fixable,
            image_ref: image_ref.into(),
            organizations,
            scan_state,
            scanned_at: None,
            severity_max: None,
            workloads,
            extra: serde_json::Map::new(),
        }
    }
}
