// this file is @generated
use serde::{Deserialize, Serialize};

use super::resource_requirements_spec::ResourceRequirementsSpec;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateHfKeyValueCacheCrdRequestBody {
    /// Optional description (DB-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Valkey container image. Omit to track the platform default, which is
    /// resolved at reconcile time — do NOT materialise it here, or the value is
    /// persisted into the CRD spec and frozen (see CLAUDE.md).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image: Option<String>,

    /// Valkey maxmemory setting (e.g. "256mb").
    #[serde(skip_serializing_if = "Option::is_none")]
    pub maxmemory: Option<String>,

    /// Valkey eviction policy.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub maxmemory_policy: Option<String>,

    /// Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
    /// with a letter or digit, only letters/digits/hyphens in between.
    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resources: Option<ResourceRequirementsSpec>,

    /// User-defined tags (DB-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateHfKeyValueCacheCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            description: None,
            image: None,
            maxmemory: None,
            maxmemory_policy: None,
            name: name.into(),
            resources: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `image`.
    #[must_use]
    pub fn image(mut self, image: impl Into<String>) -> Self {
        self.image = Some(image.into());
        self
    }

    /// Sets `maxmemory`.
    #[must_use]
    pub fn maxmemory(mut self, maxmemory: impl Into<String>) -> Self {
        self.maxmemory = Some(maxmemory.into());
        self
    }

    /// Sets `maxmemory_policy`.
    #[must_use]
    pub fn maxmemory_policy(mut self, maxmemory_policy: impl Into<String>) -> Self {
        self.maxmemory_policy = Some(maxmemory_policy.into());
        self
    }

    /// Sets `resources`.
    #[must_use]
    pub fn resources(mut self, resources: impl Into<ResourceRequirementsSpec>) -> Self {
        self.resources = Some(resources.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}
