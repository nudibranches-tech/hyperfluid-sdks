// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrgWorkloadScanSettingsResponse {
    pub effective_hours: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub org_override_hours: Option<i32>,

    pub platform_effective_hours: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgWorkloadScanSettingsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(effective_hours: i32, platform_effective_hours: i32) -> Self {
        Self {
            effective_hours,
            org_override_hours: None,
            platform_effective_hours,
            extra: serde_json::Map::new(),
        }
    }
}
