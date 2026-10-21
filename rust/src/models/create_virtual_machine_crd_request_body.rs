// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateVirtualMachineCrdRequestBody {
    /// Number of vCPUs, e.g. "2".
    pub cpu: String,

    /// Optional description (DB-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Root disk size, e.g. "40Gi".
    pub disk: String,

    /// Object key of an enabled image of that source, from the image catalog.
    pub image_key: String,

    /// Name of the platform image source, from the image catalog.
    pub image_source_ref: String,

    /// Guest memory, e.g. "4Gi".
    pub memory: String,

    /// VM name, used as the CRD metadata.name. Must be a valid DNS label.
    pub name: String,

    /// Whether the VM should be running after creation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub running: Option<bool>,

    /// User-defined tags (DB-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// Name of a secret-manager entry holding cloud-init user-data. Consumed
    /// once at first boot, so it cannot be changed afterwards.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub user_data_secret_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateVirtualMachineCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu: impl Into<String>,
        disk: impl Into<String>,
        image_key: impl Into<String>,
        image_source_ref: impl Into<String>,
        memory: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            cpu: cpu.into(),
            description: None,
            disk: disk.into(),
            image_key: image_key.into(),
            image_source_ref: image_source_ref.into(),
            memory: memory.into(),
            name: name.into(),
            running: None,
            tags: None,
            user_data_secret_name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `running`.
    #[must_use]
    pub fn running(mut self, running: impl Into<bool>) -> Self {
        self.running = Some(running.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets `user_data_secret_name`.
    #[must_use]
    pub fn user_data_secret_name(mut self, user_data_secret_name: impl Into<String>) -> Self {
        self.user_data_secret_name = Some(user_data_secret_name.into());
        self
    }
}
