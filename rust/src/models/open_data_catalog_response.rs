// this file is @generated
use serde::{Deserialize, Serialize};

use super::open_data_dataset_response::OpenDataDatasetResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OpenDataCatalogResponse {
    pub datasets: Vec<OpenDataDatasetResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenDataCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(datasets: Vec<OpenDataDatasetResponse>) -> Self {
        Self {
            datasets,
            extra: serde_json::Map::new(),
        }
    }
}
