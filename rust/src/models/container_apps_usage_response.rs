// this file is @generated
use serde::{Deserialize, Serialize};

use super::container_app_usage_dto::ContainerAppUsageDto;

/// Usage of every container app of an environment over a range.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppsUsageResponse {
    /// One entry per app of the environment, in the order of the app list.
    /// An app with no sample in the range (stopped, never started, or
    /// metrics not collected yet) is present with empty series.
    pub apps: Vec<ContainerAppUsageDto>,

    pub harbor_id: uuid::Uuid,

    /// Wire form of the range (`"24h"`, …).
    pub range: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppsUsageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        apps: Vec<ContainerAppUsageDto>,
        harbor_id: uuid::Uuid,
        range: impl Into<String>,
    ) -> Self {
        Self {
            apps,
            harbor_id,
            range: range.into(),
            extra: serde_json::Map::new(),
        }
    }
}
