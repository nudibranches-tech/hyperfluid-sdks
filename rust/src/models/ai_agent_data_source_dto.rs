// this file is @generated
use serde::{Deserialize, Serialize};

/// A data dock the agent may read.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AiAgentDataSourceDto {
    pub data_dock_id: uuid::Uuid,

    pub slug: String,

    /// Fully-qualified tables (`catalog.schema.table`) the agent may read in
    /// this dock. Omitted or empty means the whole dock, which is what every
    /// agent created before this field gets.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tables: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentDataSourceDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid, slug: impl Into<String>) -> Self {
        Self {
            data_dock_id,
            slug: slug.into(),
            tables: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `tables`.
    #[must_use]
    pub fn tables(mut self, tables: impl Into<Vec<String>>) -> Self {
        self.tables = Some(tables.into());
        self
    }
}
