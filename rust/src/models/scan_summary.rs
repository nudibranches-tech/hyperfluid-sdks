// this file is @generated
use serde::{Deserialize, Serialize};

use super::{scan_status::ScanStatus, vulnerability_counts::VulnerabilityCounts};

/// Lightweight projection for read-views (catalog/tag badges) and list endpoints
/// — never carries the full `report` blob.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ScanSummary {
    pub counts: VulnerabilityCounts,

    pub digest: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scanned_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub severity_max: Option<String>,

    pub status: ScanStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScanSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(counts: VulnerabilityCounts, digest: impl Into<String>, status: ScanStatus) -> Self {
        Self {
            counts,
            digest: digest.into(),
            scanned_at: None,
            severity_max: None,
            status,
            extra: serde_json::Map::new(),
        }
    }
}
