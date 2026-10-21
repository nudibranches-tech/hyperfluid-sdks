// this file is @generated
use serde::{Deserialize, Serialize};

/// The environment's shared work volume (ADR-0050 §2). Omitted fields resolve
/// to the platform defaults.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct NextflowStorageRequest {
    /// Requested size of the work volume, as a Kubernetes quantity (`500Gi`).
    /// May grow; a PATCH that would shrink it is refused with a 400.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub size: Option<String>,

    /// `ReadWriteMany` StorageClass. Immutable once bound: a PATCH that would
    /// change it away from an already-set value is refused with a 400.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_class_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowStorageRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            size: None,
            storage_class_name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `size`.
    #[must_use]
    pub fn size(mut self, size: impl Into<String>) -> Self {
        self.size = Some(size.into());
        self
    }

    /// Sets `storage_class_name`.
    #[must_use]
    pub fn storage_class_name(mut self, storage_class_name: impl Into<String>) -> Self {
        self.storage_class_name = Some(storage_class_name.into());
        self
    }
}
