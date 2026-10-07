// this file is @generated
use serde::{Deserialize, Serialize};

use super::catalog_model::CatalogModel;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ModelCatalogResponse {
    pub models: Vec<CatalogModel>,

    pub total: i64,

    pub vendors: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(models: Vec<CatalogModel>, total: i64, vendors: Vec<String>) -> Self {
        Self {
            models,
            total,
            vendors,
            extra: serde_json::Map::new(),
        }
    }
}
