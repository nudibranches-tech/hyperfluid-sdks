// this file is @generated
use serde::{Deserialize, Serialize};

use super::nextflow_scm_platform::NextflowScmPlatform;

/// Private Git provider the head pulls pipelines from (ADR-0050 §7).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct NextflowScmRequest {
    pub platform: NextflowScmPlatform,

    /// Base URL of a self-hosted server. `None` means the platform's public
    /// service.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub server: Option<String>,

    /// Name of a plaintext secret-manager entry holding the access token.
    pub token_secret: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub user: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowScmRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(platform: NextflowScmPlatform, token_secret: impl Into<String>) -> Self {
        Self {
            platform,
            server: None,
            token_secret: token_secret.into(),
            user: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `server`.
    #[must_use]
    pub fn server(mut self, server: impl Into<String>) -> Self {
        self.server = Some(server.into());
        self
    }

    /// Sets `user`.
    #[must_use]
    pub fn user(mut self, user: impl Into<String>) -> Self {
        self.user = Some(user.into());
        self
    }
}
