// this file is @generated
use serde::{Deserialize, Serialize};

use super::runner_flavor_dto::RunnerFlavorDto;

/// Request body for creating a `ForgejoRunner` CR.
///
/// The forge coordinates (namespace, container-app label) are resolved
/// automatically from `harbor_id` via `resolve_forge`; the caller never
/// supplies them directly.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateForgejoRunnerRequest {
    /// Names of this harbor's egress allow-lists (the same lists Dev
    /// Workstations attach) whose FQDNs the runner may also reach.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub allowlists: Option<Vec<String>>,

    /// Extra FQDNs the runner's `CiliumNetworkPolicy` allows egress to,
    /// beyond the mandatory set (in-cluster forge + console token endpoint).
    /// Hostnames only (HTTPS/443), validated like a workstation's extra FQDNs.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub extra_egress_fqdns: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub flavor: Option<RunnerFlavorDto>,

    /// Forgejo runner labels assigned during registration
    /// (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:`
    /// tags the runner accepts.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub labels: Option<Vec<String>>,

    /// CR name — must be a valid DNS-1123 label:
    /// lowercase alphanumeric characters and hyphens only, 1–63 chars,
    /// cannot start or end with a hyphen.
    pub name: String,

    /// Number of runner pod replicas. Defaults to 1.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub replicas: Option<i32>,

    /// Runner container image. Defaults to the pinned Forgejo runner release
    /// (`DEFAULT_RUNNER_IMAGE`). Override to pin a different tag or use a
    /// custom image compatible with the Forgejo runner binary CLI.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub runner_image: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateForgejoRunnerRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            allowlists: None,
            extra_egress_fqdns: None,
            flavor: None,
            labels: None,
            name: name.into(),
            replicas: None,
            runner_image: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowlists`.
    #[must_use]
    pub fn allowlists(mut self, allowlists: impl Into<Vec<String>>) -> Self {
        self.allowlists = Some(allowlists.into());
        self
    }

    /// Sets `extra_egress_fqdns`.
    #[must_use]
    pub fn extra_egress_fqdns(mut self, extra_egress_fqdns: impl Into<Vec<String>>) -> Self {
        self.extra_egress_fqdns = Some(extra_egress_fqdns.into());
        self
    }

    /// Sets `flavor`.
    #[must_use]
    pub fn flavor(mut self, flavor: impl Into<RunnerFlavorDto>) -> Self {
        self.flavor = Some(flavor.into());
        self
    }

    /// Sets `labels`.
    #[must_use]
    pub fn labels(mut self, labels: impl Into<Vec<String>>) -> Self {
        self.labels = Some(labels.into());
        self
    }

    /// Sets `replicas`.
    #[must_use]
    pub fn replicas(mut self, replicas: impl Into<i32>) -> Self {
        self.replicas = Some(replicas.into());
        self
    }

    /// Sets `runner_image`.
    #[must_use]
    pub fn runner_image(mut self, runner_image: impl Into<String>) -> Self {
        self.runner_image = Some(runner_image.into());
        self
    }
}
