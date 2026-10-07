// this file is @generated
use serde::{Deserialize, Serialize};

use super::sensitivity_level::SensitivityLevel;

/// Response for a table classification.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TableClassificationResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ai_confidence: Option<f32>,

    pub ai_generated: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub ai_reasoning: Option<String>,

    pub classified_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub classified_by: Option<uuid::Uuid>,

    pub compliance_tags: Vec<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_dock_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub sensitivity: SensitivityLevel,

    pub table_fqdn: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TableClassificationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ai_generated: bool,
        classified_at: chrono::DateTime<chrono::Utc>,
        compliance_tags: Vec<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        sensitivity: SensitivityLevel,
        table_fqdn: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            ai_confidence: None,
            ai_generated,
            ai_reasoning: None,
            classified_at,
            classified_by: None,
            compliance_tags,
            created_at,
            data_dock_id,
            id,
            organization_id,
            sensitivity,
            table_fqdn: table_fqdn.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
