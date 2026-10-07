// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_requirements_spec::ResourceRequirementsSpec;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HfKeyValueCacheCrdSpecResponse {
    pub image: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub maxmemory: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub maxmemory_policy: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resources: Option<ResourceRequirementsSpec>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfKeyValueCacheCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(image: impl Into<String>) -> Self {
        Self {
            image: image.into(),
            maxmemory: None,
            maxmemory_policy: None,
            resources: None,
            extra: serde_json::Map::new(),
        }
    }
}
