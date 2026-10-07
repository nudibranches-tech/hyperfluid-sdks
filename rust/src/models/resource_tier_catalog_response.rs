// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_tier_catalog_entry::ResourceTierCatalogEntry;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResourceTierCatalogResponse {
    pub tiers: Vec<ResourceTierCatalogEntry>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceTierCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(tiers: Vec<ResourceTierCatalogEntry>) -> Self {
        Self {
            tiers,
            extra: serde_json::Map::new(),
        }
    }
}
