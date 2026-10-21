// this file is @generated
use serde::{Deserialize, Serialize};

/// A repository to clone into a workstation. Used both at create time (for the
/// additional repositories) and by the add-a-repository endpoint.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct WorkstationRepositoryInput {
    /// SCM provider: `github`, `gitlab` or `forgejo`. Must match the
    /// workstation's primary provider — the in-pod git credential helper is
    /// host-blind, so a single token has to work for every repository. With
    /// `gitlab` that means the same instance too, self-managed or not.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub provider: Option<String>,

    /// Branch/tag to check out. Defaults to `main`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub repo_ref: Option<String>,

    /// http(s) clone URL.
    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationRepositoryInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(url: impl Into<String>) -> Self {
        Self {
            provider: None,
            repo_ref: None,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `provider`.
    #[must_use]
    pub fn provider(mut self, provider: impl Into<String>) -> Self {
        self.provider = Some(provider.into());
        self
    }

    /// Sets `repo_ref`.
    #[must_use]
    pub fn repo_ref(mut self, repo_ref: impl Into<String>) -> Self {
        self.repo_ref = Some(repo_ref.into());
        self
    }
}
