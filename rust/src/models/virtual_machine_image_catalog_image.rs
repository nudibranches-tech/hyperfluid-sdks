// this file is @generated
use serde::{Deserialize, Serialize};

use super::vm_image_kind::VmImageKind;

/// One image a tenant may boot.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct VirtualMachineImageCatalogImage {
    /// What the platform team wrote about the image.
    pub description: String,

    /// Object key. Sent back as `image_key` when creating the VM.
    pub key: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<VmImageKind>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineImageCatalogImage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(description: impl Into<String>, key: impl Into<String>) -> Self {
        Self {
            description: description.into(),
            key: key.into(),
            kind: None,
            extra: serde_json::Map::new(),
        }
    }
}
