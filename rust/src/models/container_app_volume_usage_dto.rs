// this file is @generated
use serde::{Deserialize, Serialize};

/// One persistent volume of a container app with its current fill.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppVolumeUsageDto {
    /// The filesystem's capacity in bytes — a little under `size`, the
    /// filesystem keeps its own overhead. `null` without a recent sample.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub capacity_bytes: Option<i64>,

    /// The `PersistentVolumeClaim` backing it (`<app>-<name>`).
    pub claim_name: String,

    /// Absolute mount path inside the container.
    pub mount_path: String,

    /// `spec.persistence[*].name` — the volume's logical name within the app.
    pub name: String,

    /// Requested size, the K8s quantity the app was created with (e.g. `10Gi`).
    pub size: String,

    /// StorageClass the claim was provisioned from; `null` when the cluster
    /// default applies.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_class: Option<String>,

    /// `used / capacity` in percent; `null` when either side is unknown.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub usage_percent: Option<f64>,

    /// Bytes in use on the volume's filesystem. `null` without a recent
    /// sample — the kubelet only reports a volume while a pod has it mounted.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub used_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppVolumeUsageDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        claim_name: impl Into<String>,
        mount_path: impl Into<String>,
        name: impl Into<String>,
        size: impl Into<String>,
    ) -> Self {
        Self {
            capacity_bytes: None,
            claim_name: claim_name.into(),
            mount_path: mount_path.into(),
            name: name.into(),
            size: size.into(),
            storage_class: None,
            usage_percent: None,
            used_bytes: None,
            extra: serde_json::Map::new(),
        }
    }
}
