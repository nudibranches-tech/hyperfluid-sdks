// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_requirements_spec::ResourceRequirementsSpec;

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchHfKeyValueCacheCrdRequestBody {
    /// Optional description (DB-only, not in CRD).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    /// Valkey container image.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub image: Option<Option<String>>,

    /// Valkey maxmemory setting.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub maxmemory: Option<Option<String>>,

    /// Valkey eviction policy.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub maxmemory_policy: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub resources: Option<Option<ResourceRequirementsSpec>>,

    /// User-defined tags (DB-only, not in CRD).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tags: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchHfKeyValueCacheCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            image: None,
            maxmemory: None,
            maxmemory_policy: None,
            resources: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }
}
