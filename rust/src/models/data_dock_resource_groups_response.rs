// this file is @generated
use serde::{Deserialize, Serialize};

use super::trino_resource_groups::TrinoResourceGroups;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataDockResourceGroupsResponse {
    /// Name of the platform-owned group that catches every query no user
    /// selector matched.
    ///
    /// Surfaced so the console can render it as a fixed, non-removable last
    /// row. A query matching no selector is REFUSED by Trino, not left
    /// ungrouped, so a UI that hides this is a UI in which a user can build a
    /// configuration that rejects traffic without ever seeing why.
    pub catch_all_group: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_groups: Option<TrinoResourceGroups>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockResourceGroupsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catch_all_group: impl Into<String>) -> Self {
        Self {
            catch_all_group: catch_all_group.into(),
            resource_groups: None,
            extra: serde_json::Map::new(),
        }
    }
}
