// this file is @generated
use serde::{Deserialize, Serialize};

/// Patch a harbor registry. Absent fields are untouched; an empty string clears
/// a nullable one. `name` is absent by design — it is immutable.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateSkillRegistryRequest {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub auto_attach: Option<Option<bool>>,

    /// Empty string clears it.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    /// Empty string clears it.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub display_name: Option<Option<String>>,

    /// Empty string clears it.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub root_doc: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateSkillRegistryRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            auto_attach: None,
            description: None,
            display_name: None,
            root_doc: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `auto_attach`.
    #[must_use]
    pub fn auto_attach(mut self, auto_attach: impl Into<bool>) -> Self {
        self.auto_attach = Some(Some(auto_attach.into()));
        self
    }

    /// Sends `auto_attach` as `null`, clearing it.
    #[must_use]
    pub fn clear_auto_attach(mut self) -> Self {
        self.auto_attach = Some(None);
        self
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

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(Some(display_name.into()));
        self
    }

    /// Sends `display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_display_name(mut self) -> Self {
        self.display_name = Some(None);
        self
    }

    /// Sets `root_doc`.
    #[must_use]
    pub fn root_doc(mut self, root_doc: impl Into<String>) -> Self {
        self.root_doc = Some(Some(root_doc.into()));
        self
    }

    /// Sends `root_doc` as `null`, clearing it.
    #[must_use]
    pub fn clear_root_doc(mut self) -> Self {
        self.root_doc = Some(None);
        self
    }
}
