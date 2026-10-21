// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchVirtualMachineCrdRequestBody {
    /// Optional description (DB-only, not stored in CRD).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    /// Set to `true` to detach the installation media of a VM installed from
    /// an installer image. Takes effect at the next restart.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub remove_install_media: Option<Option<bool>>,

    /// Set to `true` to start the VM, `false` to stop it.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub running: Option<Option<bool>>,

    /// User-defined tags (DB-only, not stored in CRD).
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

impl PatchVirtualMachineCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            remove_install_media: None,
            running: None,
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

    /// Sets `remove_install_media`.
    #[must_use]
    pub fn remove_install_media(mut self, remove_install_media: impl Into<bool>) -> Self {
        self.remove_install_media = Some(Some(remove_install_media.into()));
        self
    }

    /// Sends `remove_install_media` as `null`, clearing it.
    #[must_use]
    pub fn clear_remove_install_media(mut self) -> Self {
        self.remove_install_media = Some(None);
        self
    }

    /// Sets `running`.
    #[must_use]
    pub fn running(mut self, running: impl Into<bool>) -> Self {
        self.running = Some(Some(running.into()));
        self
    }

    /// Sends `running` as `null`, clearing it.
    #[must_use]
    pub fn clear_running(mut self) -> Self {
        self.running = Some(None);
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
