// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    trino_resource_group::TrinoResourceGroup,
    trino_resource_group_selector::TrinoResourceGroupSelector,
};

/// Resource groups and the ordered selectors that assign queries to them.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct TrinoResourceGroups {
    /// Groups, addressed by dotted path. A group whose name contains a dot
    /// declares its parent: `global.batch` is a sub-group of `global`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub groups: Option<Vec<TrinoResourceGroup>>,

    /// Selectors, in evaluation order. Trino takes the first that matches, so
    /// this order is the configuration and must be preserved verbatim.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub selectors: Option<Vec<TrinoResourceGroupSelector>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoResourceGroups {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            groups: None,
            selectors: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `groups`.
    #[must_use]
    pub fn groups(mut self, groups: impl Into<Vec<TrinoResourceGroup>>) -> Self {
        self.groups = Some(groups.into());
        self
    }

    /// Sets `selectors`.
    #[must_use]
    pub fn selectors(mut self, selectors: impl Into<Vec<TrinoResourceGroupSelector>>) -> Self {
        self.selectors = Some(selectors.into());
        self
    }
}
