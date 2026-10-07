// this file is @generated
use serde::{Deserialize, Serialize};

/// Per-org (or platform/unattributed bucket) aggregate posture tile.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrgPosture {
    pub best_risk_tier: i32,

    pub critical: i64,

    pub exposed_with_critical: i64,

    pub fixable: i64,

    pub high: i64,

    pub images: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    pub no_policy: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub organization_id: Option<uuid::Uuid>,

    /// `true` for the platform bucket, `false` for unattributed, `None` for a
    /// real organization.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub platform: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub slug: Option<String>,

    pub stale_scans: i64,

    pub workloads: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgPosture {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        best_risk_tier: i32,
        critical: i64,
        exposed_with_critical: i64,
        fixable: i64,
        high: i64,
        images: i64,
        no_policy: i64,
        stale_scans: i64,
        workloads: i64,
    ) -> Self {
        Self {
            best_risk_tier,
            critical,
            exposed_with_critical,
            fixable,
            high,
            images,
            name: None,
            no_policy,
            organization_id: None,
            platform: None,
            slug: None,
            stale_scans,
            workloads,
            extra: serde_json::Map::new(),
        }
    }
}
