// this file is @generated
use serde::{Deserialize, Serialize};

use super::org_feature::OrgFeature;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrgFeatureState {
    pub enabled: bool,

    pub feature: OrgFeature,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgFeatureState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(enabled: bool, feature: OrgFeature) -> Self {
        Self {
            enabled,
            feature,
            extra: serde_json::Map::new(),
        }
    }
}
