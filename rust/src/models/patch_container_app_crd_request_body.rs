// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    container_app_metrics::ContainerAppMetrics, container_app_port_input::ContainerAppPortInput,
    custom_domain_input::CustomDomainInput, custom_resource_input::CustomResourceInput,
    env_var_input::EnvVarInput, file_mount_input::FileMountInput,
    persistence_input::PersistenceInput, resource_mode::ResourceMode, resource_tier::ResourceTier,
    secret_ref_input::SecretRefInput,
};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchContainerAppCrdRequestBody {
    /// When `true`, removes any existing health check from the spec. Mutually
    /// exclusive with `health_check_path` / `health_check_port`: sending both
    /// returns a 400 Bad Request.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub clear_health_check: Option<Option<bool>>,

    /// When `true`, removes the metrics declaration. Mutually exclusive with
    /// `metrics`.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub clear_metrics: Option<Option<bool>>,

    /// Custom domains to expose the app on. PATCH semantics: `null` (omit)
    /// leaves existing entries alone; an empty array clears them; a non-empty
    /// array replaces the full list.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub custom_domains: Option<Option<Vec<CustomDomainInput>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub custom_resources: Option<Option<CustomResourceInput>>,

    /// Stop (`false`) or start (`true`) the application. `false` scales the
    /// workload to zero while keeping `replicas` in the spec; `true` runs that
    /// count again. Starting an app whose `replicas` is 0 (scaled down by hand)
    /// restores one replica unless `replicas` is set in the same call. Omit to
    /// leave the current value unchanged.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub enabled: Option<Option<bool>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub env: Option<Option<Vec<EnvVarInput>>>,

    /// When set, flips internet exposure on or off. `false` removes the platform
    /// host route and all custom-domain routes while keeping the ClusterIP Service.
    /// `true` restores them. Omit to leave the current value unchanged.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub expose_to_internet: Option<Option<bool>>,

    /// Files to mount into the container. PATCH semantics: `null` (omit) leaves
    /// existing entries alone; an empty array clears them; a non-empty array
    /// replaces the full list. Subject to the same per-file and total inline
    /// size caps as `POST`.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub file_mounts: Option<Option<Vec<FileMountInput>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub health_check_path: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub health_check_port: Option<Option<i32>>,

    /// Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub image_pull_secrets: Option<Option<Vec<String>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub image_repository: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub image_tag: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub metrics: Option<Option<ContainerAppMetrics>>,

    /// Persistent volumes attached to the container. PATCH semantics: `null`
    /// (omit) leaves existing entries alone; an empty array removes every
    /// entry from the spec; a non-empty array replaces the full list.
    ///
    /// Note: removing an entry does NOT delete the underlying PVC. The
    /// operator surfaces `PersistenceReady=False` (`OrphanPersistenceVolumes`)
    /// listing the now-unreferenced PVCs and leaves them intact so data is
    /// never lost by accident. The only way to release the volumes is to
    /// delete the `ContainerApp` itself, at which point owner-reference GC
    /// releases the underlying PVs per the StorageClass `reclaimPolicy`.
    ///
    /// `size` and `storageClass` are immutable per entry —
    /// the operator surfaces `PersistenceReady=False` (`ImmutablePersistenceChanged`)
    /// and refuses to apply the workload until the change is reverted. Adding
    /// or removing entries is allowed (subject to the orphan behavior above).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub persistence: Option<Option<Vec<PersistenceInput>>>,

    /// **Deprecated — use `ports`.** Ignored by the operator once the spec
    /// carries a non-empty `ports`.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub port: Option<Option<i32>>,

    /// Ports the container listens on. PATCH semantics: `null` (omit) leaves
    /// existing entries alone; an empty array clears them, falling back to the
    /// deprecated single `port`; a non-empty array replaces the full list.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub ports: Option<Option<Vec<ContainerAppPortInput>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub replicas: Option<Option<i32>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub resource_mode: Option<Option<ResourceMode>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub resource_tier: Option<Option<ResourceTier>>,

    /// If set, the patch will be rejected with 409 Conflict when the live object's
    /// resourceVersion differs. Recommended for any UI-driven edit to prevent
    /// silent last-write-wins on concurrent modifications.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub resource_version: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub secret_refs: Option<Option<Vec<SecretRefInput>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchContainerAppCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            clear_health_check: None,
            clear_metrics: None,
            custom_domains: None,
            custom_resources: None,
            enabled: None,
            env: None,
            expose_to_internet: None,
            file_mounts: None,
            health_check_path: None,
            health_check_port: None,
            image_pull_secrets: None,
            image_repository: None,
            image_tag: None,
            metrics: None,
            persistence: None,
            port: None,
            ports: None,
            replicas: None,
            resource_mode: None,
            resource_tier: None,
            resource_version: None,
            secret_refs: None,
            extra: serde_json::Map::new(),
        }
    }
}
