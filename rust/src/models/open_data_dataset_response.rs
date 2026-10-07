// this file is @generated
use serde::{Deserialize, Serialize};

use super::open_data_column_response::OpenDataColumnResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OpenDataDatasetResponse {
    pub columns: Vec<OpenDataColumnResponse>,

    pub csv_delimiter: String,

    pub description: String,

    pub estimated_size_mb: i32,

    pub id: String,

    pub license: String,

    pub name: String,

    pub provider: String,

    pub update_frequency: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenDataDatasetResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns: Vec<OpenDataColumnResponse>,
        csv_delimiter: impl Into<String>,
        description: impl Into<String>,
        estimated_size_mb: i32,
        id: impl Into<String>,
        license: impl Into<String>,
        name: impl Into<String>,
        provider: impl Into<String>,
        update_frequency: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            columns,
            csv_delimiter: csv_delimiter.into(),
            description: description.into(),
            estimated_size_mb,
            id: id.into(),
            license: license.into(),
            name: name.into(),
            provider: provider.into(),
            update_frequency: update_frequency.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
