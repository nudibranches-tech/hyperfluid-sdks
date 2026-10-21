// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    git_provider::GitProvider, git_ref::GitRef, secret_manager_ref::SecretManagerRef,
    sync_policy::SyncPolicy,
};

/// A repository file (`hyperfluid.toml`) that declares the app's image.
///
/// Every optional field is a platform default when absent, resolved at
/// reconcile and never written into the spec.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GitImageSource {
    /// API base URL of a self-hosted provider (GitHub Enterprise, self-managed
    /// GitLab, external Forgejo). Absent means the provider's public host, or
    /// the organization's own Forgejo.
    #[serde(rename = "baseUrl", skip_serializing_if = "Option::is_none")]
    pub base_url: Option<String>,

    /// Key of the `[containers.<key>]` entry this app reads. Absent means the
    /// ContainerApp's name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container: Option<String>,

    pub credential: SecretManagerRef,

    /// Seconds between two checks, at least 300. Absent means 300.
    #[serde(rename = "intervalSeconds", skip_serializing_if = "Option::is_none")]
    pub interval_seconds: Option<i32>,

    /// Path of the file in the repository. Absent means `hyperfluid.toml`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,

    pub provider: GitProvider,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub r#ref: Option<GitRef>,

    /// Repository path on the provider, e.g. `acme/orders-api` (GitLab: the
    /// full group path).
    pub repository: String,

    #[serde(rename = "syncPolicy", skip_serializing_if = "Option::is_none")]
    pub sync_policy: Option<SyncPolicy>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GitImageSource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        credential: SecretManagerRef,
        provider: GitProvider,
        repository: impl Into<String>,
    ) -> Self {
        Self {
            base_url: None,
            container: None,
            credential,
            interval_seconds: None,
            path: None,
            provider,
            r#ref: None,
            repository: repository.into(),
            sync_policy: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_url`.
    #[must_use]
    pub fn base_url(mut self, base_url: impl Into<String>) -> Self {
        self.base_url = Some(base_url.into());
        self
    }

    /// Sets `container`.
    #[must_use]
    pub fn container(mut self, container: impl Into<String>) -> Self {
        self.container = Some(container.into());
        self
    }

    /// Sets `interval_seconds`.
    #[must_use]
    pub fn interval_seconds(mut self, interval_seconds: impl Into<i32>) -> Self {
        self.interval_seconds = Some(interval_seconds.into());
        self
    }

    /// Sets `path`.
    #[must_use]
    pub fn path(mut self, path: impl Into<String>) -> Self {
        self.path = Some(path.into());
        self
    }

    /// Sets `ref`.
    #[must_use]
    pub fn r#ref(mut self, r#ref: impl Into<GitRef>) -> Self {
        self.r#ref = Some(r#ref.into());
        self
    }

    /// Sets `sync_policy`.
    #[must_use]
    pub fn sync_policy(mut self, sync_policy: impl Into<SyncPolicy>) -> Self {
        self.sync_policy = Some(sync_policy.into());
        self
    }
}
