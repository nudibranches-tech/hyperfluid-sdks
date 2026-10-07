// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    finding::Finding, fixable_counts::FixableCounts, scan_state::ScanState,
    scan_status::ScanStatus, vulnerability_counts::VulnerabilityCounts, workload_ref::WorkloadRef,
    workload_scan_trigger::WorkloadScanTrigger,
};

/// One digest's detail, as embedded in a `WorkloadDetail` or returned
/// standalone from `GET /images/{digest}`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ImageScanDetail {
    pub counts: VulnerabilityCounts,

    pub digest: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub findings: Option<Vec<Finding>>,

    pub findings_truncated: bool,

    pub fixable: FixableCounts,

    pub image_ref: String,

    pub running_in: Vec<WorkloadRef>,

    pub scan_state: ScanState,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scanned_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scanner_version: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub severity_max: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub shared_from_registry_scan: Option<bool>,

    pub status: ScanStatus,

    pub trigger: WorkloadScanTrigger,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub vuln_db_updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageScanDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        counts: VulnerabilityCounts,
        digest: impl Into<String>,
        findings_truncated: bool,
        fixable: FixableCounts,
        image_ref: impl Into<String>,
        running_in: Vec<WorkloadRef>,
        scan_state: ScanState,
        status: ScanStatus,
        trigger: WorkloadScanTrigger,
    ) -> Self {
        Self {
            counts,
            digest: digest.into(),
            error: None,
            findings: None,
            findings_truncated,
            fixable,
            image_ref: image_ref.into(),
            running_in,
            scan_state,
            scanned_at: None,
            scanner_version: None,
            severity_max: None,
            shared_from_registry_scan: None,
            status,
            trigger,
            vuln_db_updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}
