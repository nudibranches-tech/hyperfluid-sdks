// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    custom_flavor_bounds_dto::CustomFlavorBoundsDto,
    runner_flavor_catalog_entry::RunnerFlavorCatalogEntry, runner_flavor_name::RunnerFlavorName,
};

/// The platform's runner sizing catalog.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RunnerFlavorCatalogResponse {
    pub custom_bounds: CustomFlavorBoundsDto,

    pub default_flavor: RunnerFlavorName,

    pub flavors: Vec<RunnerFlavorCatalogEntry>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorCatalogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        custom_bounds: CustomFlavorBoundsDto,
        default_flavor: RunnerFlavorName,
        flavors: Vec<RunnerFlavorCatalogEntry>,
    ) -> Self {
        Self {
            custom_bounds,
            default_flavor,
            flavors,
            extra: serde_json::Map::new(),
        }
    }
}
