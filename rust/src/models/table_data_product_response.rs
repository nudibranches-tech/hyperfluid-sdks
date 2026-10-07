// this file is @generated
use serde::{Deserialize, Serialize};

use super::table_column_response::TableColumnResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TableDataProductResponse {
    pub catalog_name: String,

    pub column_count: i32,

    pub columns: Vec<TableColumnResponse>,

    pub data_dock_host: String,

    pub data_dock_id: String,

    pub data_dock_name: String,

    pub data_dock_port: i32,

    pub data_dock_type: String,

    pub id: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_refreshed: Option<chrono::DateTime<chrono::Utc>>,

    pub schema_name: String,

    pub status: String,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TableDataProductResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog_name: impl Into<String>,
        column_count: i32,
        columns: Vec<TableColumnResponse>,
        data_dock_host: impl Into<String>,
        data_dock_id: impl Into<String>,
        data_dock_name: impl Into<String>,
        data_dock_port: i32,
        data_dock_type: impl Into<String>,
        id: impl Into<String>,
        schema_name: impl Into<String>,
        status: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            catalog_name: catalog_name.into(),
            column_count,
            columns,
            data_dock_host: data_dock_host.into(),
            data_dock_id: data_dock_id.into(),
            data_dock_name: data_dock_name.into(),
            data_dock_port,
            data_dock_type: data_dock_type.into(),
            id: id.into(),
            last_refreshed: None,
            schema_name: schema_name.into(),
            status: status.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
