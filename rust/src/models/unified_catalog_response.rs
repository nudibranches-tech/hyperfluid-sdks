// this file is @generated
use serde::{Deserialize, Serialize};

use super::table_data_product_response::TableDataProductResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct UnifiedCatalogResponse {
    pub by_catalog: std::collections::HashMap<String, Vec<String>>,

    pub by_data_dock: std::collections::HashMap<String, Vec<String>>,

    pub by_schema: std::collections::HashMap<String, Vec<String>>,

    pub data_dock_counts: std::collections::HashMap<String, i32>,

    pub last_updated: chrono::DateTime<chrono::Utc>,

    pub search_index: std::collections::HashMap<String, Vec<String>>,

    pub tables: std::collections::HashMap<String, TableDataProductResponse>,

    pub total_count: i32,

    /// Docks left out because their policy engine could not say what the caller may see.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub unavailable_data_docks: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UnifiedCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        by_catalog: std::collections::HashMap<String, Vec<String>>,
        by_data_dock: std::collections::HashMap<String, Vec<String>>,
        by_schema: std::collections::HashMap<String, Vec<String>>,
        data_dock_counts: std::collections::HashMap<String, i32>,
        last_updated: chrono::DateTime<chrono::Utc>,
        search_index: std::collections::HashMap<String, Vec<String>>,
        tables: std::collections::HashMap<String, TableDataProductResponse>,
        total_count: i32,
    ) -> Self {
        Self {
            by_catalog,
            by_data_dock,
            by_schema,
            data_dock_counts,
            last_updated,
            search_index,
            tables,
            total_count,
            unavailable_data_docks: None,
            extra: serde_json::Map::new(),
        }
    }
}
