// this file is @generated
use serde::{Deserialize, Serialize};

/// Response for organization security settings.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrgSecuritySettingsResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub office_hours_enabled: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub office_hours_end_utc: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub office_hours_start_utc: Option<String>,

    pub organization_id: uuid::Uuid,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub zero_trust_mode: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgSecuritySettingsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        office_hours_enabled: bool,
        organization_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
        zero_trust_mode: bool,
    ) -> Self {
        Self {
            created_at,
            office_hours_enabled,
            office_hours_end_utc: None,
            office_hours_start_utc: None,
            organization_id,
            updated_at,
            zero_trust_mode,
            extra: serde_json::Map::new(),
        }
    }
}
