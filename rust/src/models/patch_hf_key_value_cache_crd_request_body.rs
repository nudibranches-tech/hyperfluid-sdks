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

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `image`.
    #[must_use]
    pub fn image(mut self, image: impl Into<String>) -> Self {
        self.image = Some(Some(image.into()));
        self
    }

    /// Sends `image` as `null`, clearing it.
    #[must_use]
    pub fn clear_image(mut self) -> Self {
        self.image = Some(None);
        self
    }

    /// Sets `maxmemory`.
    #[must_use]
    pub fn maxmemory(mut self, maxmemory: impl Into<String>) -> Self {
        self.maxmemory = Some(Some(maxmemory.into()));
        self
    }

    /// Sends `maxmemory` as `null`, clearing it.
    #[must_use]
    pub fn clear_maxmemory(mut self) -> Self {
        self.maxmemory = Some(None);
        self
    }

    /// Sets `maxmemory_policy`.
    #[must_use]
    pub fn maxmemory_policy(mut self, maxmemory_policy: impl Into<String>) -> Self {
        self.maxmemory_policy = Some(Some(maxmemory_policy.into()));
        self
    }

    /// Sends `maxmemory_policy` as `null`, clearing it.
    #[must_use]
    pub fn clear_maxmemory_policy(mut self) -> Self {
        self.maxmemory_policy = Some(None);
        self
    }

    /// Sets `resources`.
    #[must_use]
    pub fn resources(mut self, resources: impl Into<ResourceRequirementsSpec>) -> Self {
        self.resources = Some(Some(resources.into()));
        self
    }

    /// Sends `resources` as `null`, clearing it.
    #[must_use]
    pub fn clear_resources(mut self) -> Self {
        self.resources = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }
}
