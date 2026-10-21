// this file is @generated
use serde::{Deserialize, Serialize};

use super::sensitivity_level::SensitivityLevel;

/// Request to update a table classification.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateTableClassificationBody {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub compliance_tags: Option<Option<Vec<String>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub sensitivity: Option<Option<SensitivityLevel>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateTableClassificationBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            compliance_tags: None,
            sensitivity: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `compliance_tags`.
    #[must_use]
    pub fn compliance_tags(mut self, compliance_tags: impl Into<Vec<String>>) -> Self {
        self.compliance_tags = Some(Some(compliance_tags.into()));
        self
    }

    /// Sends `compliance_tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_compliance_tags(mut self) -> Self {
        self.compliance_tags = Some(None);
        self
    }

    /// Sets `sensitivity`.
    #[must_use]
    pub fn sensitivity(mut self, sensitivity: impl Into<SensitivityLevel>) -> Self {
        self.sensitivity = Some(Some(sensitivity.into()));
        self
    }

    /// Sends `sensitivity` as `null`, clearing it.
    #[must_use]
    pub fn clear_sensitivity(mut self) -> Self {
        self.sensitivity = Some(None);
        self
    }
}
