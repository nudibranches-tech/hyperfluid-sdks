// this file is @generated
use serde::{Deserialize, Serialize};

use super::trino_resource_groups::TrinoResourceGroups;

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateDataDockResourceGroupsRequestBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_groups: Option<TrinoResourceGroups>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDataDockResourceGroupsRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            resource_groups: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `resource_groups`.
    #[must_use]
    pub fn resource_groups(mut self, resource_groups: impl Into<TrinoResourceGroups>) -> Self {
        self.resource_groups = Some(resource_groups.into());
        self
    }
}
