// this file is @generated
use serde::{Deserialize, Serialize};

use super::sensitivity_level::SensitivityLevel;

/// Request to create a table classification.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateTableClassificationBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub compliance_tags: Option<Vec<String>>,

    pub data_dock_id: uuid::Uuid,

    pub sensitivity: SensitivityLevel,

    /// Fully qualified table name: "catalog.schema.table"
    pub table_fqdn: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateTableClassificationBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data_dock_id: uuid::Uuid,
        sensitivity: SensitivityLevel,
        table_fqdn: impl Into<String>,
    ) -> Self {
        Self {
            compliance_tags: None,
            data_dock_id,
            sensitivity,
            table_fqdn: table_fqdn.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `compliance_tags`.
    #[must_use]
    pub fn compliance_tags(mut self, compliance_tags: impl Into<Vec<String>>) -> Self {
        self.compliance_tags = Some(compliance_tags.into());
        self
    }
}
