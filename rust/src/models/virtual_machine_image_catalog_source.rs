// this file is @generated
use serde::{Deserialize, Serialize};

use super::virtual_machine_image_catalog_image::VirtualMachineImageCatalogImage;

/// An image source and the images it offers.
///
/// Carries no endpoint, bucket or credential: where the platform keeps its
/// images is not a tenant's business.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VirtualMachineImageCatalogSource {
    pub images: Vec<VirtualMachineImageCatalogImage>,

    /// Sent back as `image_source_ref` when creating the VM.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineImageCatalogSource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(images: Vec<VirtualMachineImageCatalogImage>, name: impl Into<String>) -> Self {
        Self {
            images,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
