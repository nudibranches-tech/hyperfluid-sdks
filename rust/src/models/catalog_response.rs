// this file is @generated
use serde::{Deserialize, Serialize};

use super::catalog_repository_response::CatalogRepositoryResponse;

/// The filtered catalog: repositories the caller may pull from.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CatalogResponse {
    pub repositories: Vec<CatalogRepositoryResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(repositories: Vec<CatalogRepositoryResponse>) -> Self {
        Self {
            repositories,
            extra: serde_json::Map::new(),
        }
    }
}
