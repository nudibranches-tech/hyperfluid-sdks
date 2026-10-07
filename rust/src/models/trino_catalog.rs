// this file is @generated
use serde::{Deserialize, Serialize};

use super::trino_schema::TrinoSchema;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TrinoCatalog {
    pub catalog_name: String,

    pub schemas: Vec<TrinoSchema>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoCatalog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catalog_name: impl Into<String>, schemas: Vec<TrinoSchema>) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            schemas,
            extra: serde_json::Map::new(),
        }
    }
}
