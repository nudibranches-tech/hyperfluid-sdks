// this file is @generated
use serde::{Deserialize, Serialize};

/// A repository in the org's in-cluster Forgejo.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ForgejoRepoEntry {
    /// In-cluster git clone URL. Feed this directly to the workstation's
    /// `repository.url` — it routes to the forge over the cluster network with
    /// no external egress.
    ///
    /// Shape: `http://ca-{forge_container_app}.{forge_namespace}.svc.cluster.local:3000/{full_name}.git`
    pub clone_url: String,

    /// Default branch — pre-fills the branch picker as a sensible starting point.
    pub default_branch: String,

    /// Canonical `owner/name` identifier (e.g. `default/my-service`).
    pub full_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForgejoRepoEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clone_url: impl Into<String>,
        default_branch: impl Into<String>,
        full_name: impl Into<String>,
    ) -> Self {
        Self {
            clone_url: clone_url.into(),
            default_branch: default_branch.into(),
            full_name: full_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
