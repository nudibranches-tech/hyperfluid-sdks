// this file is @generated
use serde::{Deserialize, Serialize};

use super::persistence_access::PersistenceAccess;

/// One persistent volume attached to the container.
///
/// Lifecycle is coupled to the `ContainerApp` — deleting the app deletes the
/// PVC, which in turn releases the PV per its StorageClass `reclaimPolicy`.
/// `size`, `storageClass` and `access` are immutable after creation (volume
/// expansion is out of scope for v1).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct PersistenceInput {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub access: Option<PersistenceAccess>,

    /// Absolute filesystem path inside the container, e.g. `/data`.
    pub mount_path: String,

    /// Logical name within the `ContainerApp`. Must be a DNS-1123 label
    /// fragment (lowercase letters, digits, hyphens; 1-50 chars; cannot start
    /// or end with a hyphen).
    pub name: String,

    /// K8s storage quantity, e.g. `"10Gi"`, `"500Mi"`.
    pub size: String,

    /// StorageClass name. When omitted, the cluster default is used.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_class: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PersistenceInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        mount_path: impl Into<String>,
        name: impl Into<String>,
        size: impl Into<String>,
    ) -> Self {
        Self {
            access: None,
            mount_path: mount_path.into(),
            name: name.into(),
            size: size.into(),
            storage_class: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `access`.
    #[must_use]
    pub fn access(mut self, access: impl Into<PersistenceAccess>) -> Self {
        self.access = Some(access.into());
        self
    }

    /// Sets `storage_class`.
    #[must_use]
    pub fn storage_class(mut self, storage_class: impl Into<String>) -> Self {
        self.storage_class = Some(storage_class.into());
        self
    }
}
