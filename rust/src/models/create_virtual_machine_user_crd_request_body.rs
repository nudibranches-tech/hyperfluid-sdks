// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateVirtualMachineUserCrdRequestBody {
    /// Generate a password for the account and store it in the secret manager.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub generate_password: Option<bool>,

    /// Name of a plaintext secret holding the SSH public key to authorize on
    /// the account.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ssh_public_key_secret_name: Option<String>,

    /// User-defined tags (DB-only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// Guest OS account name. Lowercase letters, digits, hyphens, underscores.
    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateVirtualMachineUserCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(username: impl Into<String>) -> Self {
        Self {
            generate_password: None,
            ssh_public_key_secret_name: None,
            tags: None,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `generate_password`.
    #[must_use]
    pub fn generate_password(mut self, generate_password: impl Into<bool>) -> Self {
        self.generate_password = Some(generate_password.into());
        self
    }

    /// Sets `ssh_public_key_secret_name`.
    #[must_use]
    pub fn ssh_public_key_secret_name(
        mut self,
        ssh_public_key_secret_name: impl Into<String>,
    ) -> Self {
        self.ssh_public_key_secret_name = Some(ssh_public_key_secret_name.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}
