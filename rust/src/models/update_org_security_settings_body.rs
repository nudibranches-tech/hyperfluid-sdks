// this file is @generated
use serde::{Deserialize, Serialize};

/// Request to update organization security settings.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateOrgSecuritySettingsBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub office_hours_enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub office_hours_end_utc: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub office_hours_start_utc: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub zero_trust_mode: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateOrgSecuritySettingsBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            office_hours_enabled: None,
            office_hours_end_utc: None,
            office_hours_start_utc: None,
            zero_trust_mode: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `office_hours_enabled`.
    #[must_use]
    pub fn office_hours_enabled(mut self, office_hours_enabled: impl Into<bool>) -> Self {
        self.office_hours_enabled = Some(office_hours_enabled.into());
        self
    }

    /// Sets `office_hours_end_utc`.
    #[must_use]
    pub fn office_hours_end_utc(mut self, office_hours_end_utc: impl Into<String>) -> Self {
        self.office_hours_end_utc = Some(office_hours_end_utc.into());
        self
    }

    /// Sets `office_hours_start_utc`.
    #[must_use]
    pub fn office_hours_start_utc(mut self, office_hours_start_utc: impl Into<String>) -> Self {
        self.office_hours_start_utc = Some(office_hours_start_utc.into());
        self
    }

    /// Sets `zero_trust_mode`.
    #[must_use]
    pub fn zero_trust_mode(mut self, zero_trust_mode: impl Into<bool>) -> Self {
        self.zero_trust_mode = Some(zero_trust_mode.into());
        self
    }
}
