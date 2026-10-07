// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    scan_status::ScanStatus, scan_trigger::ScanTrigger, vulnerability_counts::VulnerabilityCounts,
};

/// A persisted image scan — one row per `(registry_id, digest)`. The `report`
/// is the full Trivy JSON; the read-views and the API surface only the summary
/// projection ([`ScanSummary`]).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ImageScan {
    pub counts: VulnerabilityCounts,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub digest: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    pub id: uuid::Uuid,

    pub registry_id: uuid::Uuid,

    /// Full Trivy JSON report; `None` until published / on failure.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub report: Option<serde_json::Value>,

    pub repository: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scanned_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scanner_version: Option<String>,

    /// Most severe non-empty bucket as the canonical UPPERCASE token
    /// (`CRITICAL`/`HIGH`/…); `None` when clean or not yet scanned.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub severity_max: Option<String>,

    pub status: ScanStatus,

    pub trigger: ScanTrigger,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageScan {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        counts: VulnerabilityCounts,
        created_at: chrono::DateTime<chrono::Utc>,
        digest: impl Into<String>,
        id: uuid::Uuid,
        registry_id: uuid::Uuid,
        repository: impl Into<String>,
        status: ScanStatus,
        trigger: ScanTrigger,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            counts,
            created_at,
            digest: digest.into(),
            error: None,
            id,
            registry_id,
            report: None,
            repository: repository.into(),
            scanned_at: None,
            scanner_version: None,
            severity_max: None,
            status,
            trigger,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
