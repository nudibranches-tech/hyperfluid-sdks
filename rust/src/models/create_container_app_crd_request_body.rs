// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    container_app_metrics::ContainerAppMetrics, container_app_port_input::ContainerAppPortInput,
    custom_domain_input::CustomDomainInput, custom_resource_input::CustomResourceInput,
    env_var_input::EnvVarInput, file_mount_input::FileMountInput,
    persistence_input::PersistenceInput, resource_mode::ResourceMode, resource_tier::ResourceTier,
    secret_ref_input::SecretRefInput,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateContainerAppCrdRequestBody {
    /// Bring-your-own custom domains. Each FQDN's apex must have a `Verified`
    /// `DomainVerification` for the operator to provision a route + cert; otherwise
    /// the per-domain status sits in `PendingVerification` until the user completes
    /// ownership verification.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub custom_domains: Option<Vec<CustomDomainInput>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub custom_resources: Option<CustomResourceInput>,

    pub enabled: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub env: Option<Vec<EnvVarInput>>,

    /// Whether to create internet-facing routes (platform host route and custom-domain
    /// routes) for this app. Defaults to `false` — new apps are private by default.
    /// When `false`, the operator keeps the ClusterIP Service so the app is still
    /// reachable in-cluster. Set to `true` to opt into a public endpoint explicitly.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expose_to_internet: Option<bool>,

    /// Files to mount into the container at startup. Each entry is either an
    /// inline literal or a reference to a platform secret. Inline content is
    /// hard-capped at 8 KiB per file and 32 KiB total across all entries —
    /// file mounts are for small configs, not data.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub file_mounts: Option<Vec<FileMountInput>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub health_check_path: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub health_check_port: Option<i32>,

    /// Names of secrets from the secret store to use as image pull secrets.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_pull_secrets: Option<Vec<String>>,

    pub image_repository: String,

    pub image_tag: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub metrics: Option<ContainerAppMetrics>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    pub name: String,

    /// Persistent volumes attached to the container. Each entry is reconciled
    /// into a `PersistentVolumeClaim` owned by the `ContainerApp`. Capped at 8
    /// entries. PVCs are always `ReadWriteOnce`; `size` and `storageClass` are
    /// immutable after creation in v1 — volume expansion is not yet supported.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub persistence: Option<Vec<PersistenceInput>>,

    /// **Deprecated — use `ports`.** Written to the CR only when supplied, so
    /// a request that omits it leaves the field off the spec entirely.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub port: Option<i32>,

    /// Ports the container listens on. When non-empty this replaces `port`.
    /// Only the primary port gets a public route; the others are reachable
    /// in-cluster through the app's Service.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ports: Option<Vec<ContainerAppPortInput>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub replicas: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_mode: Option<ResourceMode>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_tier: Option<ResourceTier>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub secret_refs: Option<Vec<SecretRefInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateContainerAppCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enabled: bool,
        image_repository: impl Into<String>,
        image_tag: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            custom_domains: None,
            custom_resources: None,
            enabled,
            env: None,
            expose_to_internet: None,
            file_mounts: None,
            health_check_path: None,
            health_check_port: None,
            image_pull_secrets: None,
            image_repository: image_repository.into(),
            image_tag: image_tag.into(),
            metrics: None,
            name: name.into(),
            persistence: None,
            port: None,
            ports: None,
            replicas: None,
            resource_mode: None,
            resource_tier: None,
            secret_refs: None,
            extra: serde_json::Map::new(),
        }
    }
}
