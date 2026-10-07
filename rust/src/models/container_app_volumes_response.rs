// this file is @generated
use serde::{Deserialize, Serialize};

use super::container_app_volume_usage_dto::ContainerAppVolumeUsageDto;

/// The persistent volumes of a container app, one entry per
/// `spec.persistence` entry in spec order — an app without persistence gets
/// an empty list, not an error.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppVolumesResponse {
    pub resource_id: String,

    pub volumes: Vec<ContainerAppVolumeUsageDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppVolumesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(resource_id: impl Into<String>, volumes: Vec<ContainerAppVolumeUsageDto>) -> Self {
        Self {
            resource_id: resource_id.into(),
            volumes,
            extra: serde_json::Map::new(),
        }
    }
}
