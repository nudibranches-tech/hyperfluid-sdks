// this file is @generated
use serde::{Deserialize, Serialize};

use super::{runner_flavor_name::RunnerFlavorName, runner_resources_dto::RunnerResourcesDto};

/// One rung of the catalog.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RunnerFlavorCatalogEntry {
    pub flavor: RunnerFlavorName,

    pub resources: RunnerResourcesDto,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerFlavorCatalogEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(flavor: RunnerFlavorName, resources: RunnerResourcesDto) -> Self {
        Self {
            flavor,
            resources,
            extra: serde_json::Map::new(),
        }
    }
}
