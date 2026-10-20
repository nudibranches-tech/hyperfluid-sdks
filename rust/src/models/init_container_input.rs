// this file is @generated
use serde::{Deserialize, Serialize};

/// One init container: runs to completion before the app's main container
/// starts.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct InitContainerInput {
    /// Arguments passed to the entrypoint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub args: Option<Vec<String>>,

    /// Entrypoint. Overrides the image ENTRYPOINT when non-empty.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub command: Option<Vec<String>>,

    /// Image repository. Omit along with `image_tag` to run the app's own
    /// image, the common case for a setup step that reuses the app's own
    /// binary/CLI.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_repository: Option<String>,

    /// Image tag. Must be set together with `image_repository`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_tag: Option<String>,

    /// Inherit the app's resolved environment (plain + secret-backed).
    /// Defaults to true.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub inherit_env: Option<bool>,

    /// Mount the app's persistent volumes at their declared paths. Defaults
    /// to true.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mount_persistence: Option<bool>,

    /// Name: DNS-1123 label, unique within the app, and distinct from the
    /// app's own container name.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InitContainerInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            args: None,
            command: None,
            image_repository: None,
            image_tag: None,
            inherit_env: None,
            mount_persistence: None,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `args`.
    #[must_use]
    pub fn args(mut self, args: impl Into<Vec<String>>) -> Self {
        self.args = Some(args.into());
        self
    }

    /// Sets `command`.
    #[must_use]
    pub fn command(mut self, command: impl Into<Vec<String>>) -> Self {
        self.command = Some(command.into());
        self
    }

    /// Sets `image_repository`.
    #[must_use]
    pub fn image_repository(mut self, image_repository: impl Into<String>) -> Self {
        self.image_repository = Some(image_repository.into());
        self
    }

    /// Sets `image_tag`.
    #[must_use]
    pub fn image_tag(mut self, image_tag: impl Into<String>) -> Self {
        self.image_tag = Some(image_tag.into());
        self
    }

    /// Sets `inherit_env`.
    #[must_use]
    pub fn inherit_env(mut self, inherit_env: impl Into<bool>) -> Self {
        self.inherit_env = Some(inherit_env.into());
        self
    }

    /// Sets `mount_persistence`.
    #[must_use]
    pub fn mount_persistence(mut self, mount_persistence: impl Into<bool>) -> Self {
        self.mount_persistence = Some(mount_persistence.into());
        self
    }
}
