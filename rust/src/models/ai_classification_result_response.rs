// this file is @generated
use serde::{Deserialize, Serialize};

use super::sensitivity_level::SensitivityLevel;

/// Response for AI classification result.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiClassificationResultResponse {
    pub compliance_tags: Vec<String>,

    pub confidence: f32,

    pub reasoning: String,

    pub sensitivity: SensitivityLevel,

    pub table_fqdn: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiClassificationResultResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        compliance_tags: Vec<String>,
        confidence: f32,
        reasoning: impl Into<String>,
        sensitivity: SensitivityLevel,
        table_fqdn: impl Into<String>,
    ) -> Self {
        Self {
            compliance_tags,
            confidence,
            reasoning: reasoning.into(),
            sensitivity,
            table_fqdn: table_fqdn.into(),
            extra: serde_json::Map::new(),
        }
    }
}
