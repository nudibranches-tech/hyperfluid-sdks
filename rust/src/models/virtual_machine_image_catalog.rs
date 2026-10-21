// this file is @generated
use serde::{Deserialize, Serialize};

use super::virtual_machine_image_catalog_source::VirtualMachineImageCatalogSource;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VirtualMachineImageCatalog {
    /// Only sources with at least one enabled image.
    pub sources: Vec<VirtualMachineImageCatalogSource>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineImageCatalog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(sources: Vec<VirtualMachineImageCatalogSource>) -> Self {
        Self {
            sources,
            extra: serde_json::Map::new(),
        }
    }
}
