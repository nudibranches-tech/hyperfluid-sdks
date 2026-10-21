// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    autoscaling_spec::AutoscalingSpec, bucket_ref_spec_response::BucketRefSpecResponse,
    container_app_metrics::ContainerAppMetrics,
    container_app_port_response::ContainerAppPortResponse,
    custom_domain_response::CustomDomainResponse, env_var_spec_response::EnvVarSpecResponse,
    file_mount_response::FileMountResponse, image_source::ImageSource,
    image_source_status::ImageSourceStatus, init_container_response::InitContainerResponse,
    persistence_response::PersistenceResponse, resource_mode::ResourceMode,
    resource_tier::ResourceTier, rightsizing_suggestion_response::RightsizingSuggestionResponse,
    secret_ref_spec_response::SecretRefSpecResponse,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppCrdSpecResponse {
    /// With `image_source`: whether the default "Git sync failed" alert rule
    /// is wanted.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub alert_on_sync_failure: Option<bool>,

    /// Main container arguments override. Empty = the image's CMD.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub args: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub autoscaling: Option<AutoscalingSpec>,

    /// The free burst above the sold envelope, in millicores
    /// (`cpu_limit millis - entitlement_cpu_millis`), read directly off the live
    /// `cpu_limit`/entitlement — not re-derived from `CaasTierConfig` ratios, which
    /// would be undefined for a `resource_tier: null` app. `None` when the spec
    /// renders no explicit CPU limit (nothing to compute a ceiling from) or failed
    /// to parse.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bonus_cpu_millis: Option<i64>,

    pub bucket_refs: Vec<BucketRefSpecResponse>,

    /// Main container entrypoint override. Empty = the image's ENTRYPOINT.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub command: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_request: Option<String>,

    pub custom_domains: Vec<CustomDomainResponse>,

    pub enabled: bool,

    /// What this app's live CRD spec sells, in millicores — `resources.entitlement.cpu`
    /// via `footprint_from_spec` (ADR-0012 `× replicas`), with the same pre-#3628
    /// fallback to `resources.requests.cpu` `footprint_from_spec` applies. Populated
    /// even when `resource_tier` is `None` (a legacy CRD or a custom entitlement that
    /// doesn't match any tier on the table exactly) — self-sufficient for the detail
    /// screen so it never has to invent a sold number from the catalog (#3631).
    /// `None` only when the live spec itself failed to parse.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub entitlement_cpu_millis: Option<i64>,

    pub env: Vec<EnvVarSpecResponse>,

    /// Whether internet-facing routes are enabled for this app. Reflects the live CRD
    /// value so the edit dialog can prefill the current state.
    pub expose_to_internet: bool,

    pub file_mounts: Vec<FileMountResponse>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub health_check_path: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub health_check_port: Option<i32>,

    /// Digest the main image is pinned to, when there is one.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_digest: Option<String>,

    pub image_pull_secrets: Vec<String>,

    pub image_repository: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_source: Option<ImageSource>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_source_status: Option<ImageSourceStatus>,

    pub image_tag: String,

    /// Init containers, run to completion (in order) before the main
    /// container starts. Defaults to empty so a newer hfctl (or any other
    /// generated client) talking to a server that predates this field does
    /// not fail to deserialize the response.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub init_containers: Option<Vec<InitContainerResponse>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_limit: Option<String>,

    /// `memory_limit` as exact bytes — the ceiling a replica is killed at.
    /// Equal to `memory_request_bytes` for every tier (RAM gets no burst
    /// headroom: it is incompressible, so headroom above the reservation
    /// would only make the pod evictable under pressure); reported separately
    /// so a spec where the two do differ is shown as it is. `None` when the
    /// spec declares no memory limit or the quantity failed to parse.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_limit_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_request: Option<String>,

    /// `memory_request` as exact bytes — what this replica is guaranteed, and
    /// (under the tier model, where memory `limit == request`) what was sold.
    /// Same rationale as `entitlement_cpu_millis`: the detail screen draws
    /// live working-set bytes against this figure, so it is handed over in
    /// the metric's own unit instead of as a `"256Mi"` string the frontend
    /// would have to parse. `None` when the spec declares no memory request
    /// or the quantity failed to parse.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_request_bytes: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub metrics: Option<ContainerAppMetrics>,

    pub persistence: Vec<PersistenceResponse>,

    /// **Deprecated — read `ports`.** The primary port, or the raw
    /// `network.port` for an app that predates `ports`. `null` once neither
    /// exists — a raw TCP/UDP app has no port to single out.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub port: Option<i32>,

    /// Every port the app publishes, with the deprecated single-`port` form
    /// already folded in — an app that has never been edited since `ports`
    /// landed still reports one entry here.
    pub ports: Vec<ContainerAppPortResponse>,

    pub replicas: i32,

    pub resource_mode: ResourceMode,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_tier: Option<ResourceTier>,

    /// Opaque concurrency token for this object's **spec**, to be round-tripped
    /// verbatim as `resource_version` in PATCH requests; the server returns 409
    /// Conflict when someone else has edited the spec in the meantime.
    ///
    /// It carries `metadata.generation`, not `metadata.resourceVersion`, and
    /// the difference is the whole point: the operator writes `.status` on
    /// every reconcile, which bumps `resourceVersion` without touching the
    /// spec. Keying the check on `resourceVersion` meant a busy app — a
    /// crashlooping one reconciles every few seconds — invalidated the token
    /// between the read and the user pressing Save, so the edit was rejected
    /// as a conflict with a change that had never happened. `generation`
    /// advances only when `.spec` does, which is exactly the thing two editors
    /// can race on. The field name is kept for wire compatibility; treat the
    /// value as opaque.
    pub resource_version: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rightsizing: Option<RightsizingSuggestionResponse>,

    pub secret_refs: Vec<SecretRefSpecResponse>,

    /// Whether `image_tag` is a floating tag (`latest`, or a bare major or
    /// major.minor tag like `15`/`15.0`) that the upstream image can re-push
    /// under the same name. A tag like that never really pins a build: later
    /// patches, security fixes included, can land under it silently.
    /// Computed on the server, so clients never need their own copy of this
    /// check.
    pub tag_is_floating: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_refs: Vec<BucketRefSpecResponse>,
        custom_domains: Vec<CustomDomainResponse>,
        enabled: bool,
        env: Vec<EnvVarSpecResponse>,
        expose_to_internet: bool,
        file_mounts: Vec<FileMountResponse>,
        image_pull_secrets: Vec<String>,
        image_repository: impl Into<String>,
        image_tag: impl Into<String>,
        persistence: Vec<PersistenceResponse>,
        ports: Vec<ContainerAppPortResponse>,
        replicas: i32,
        resource_mode: ResourceMode,
        resource_version: impl Into<String>,
        secret_refs: Vec<SecretRefSpecResponse>,
        tag_is_floating: bool,
    ) -> Self {
        Self {
            alert_on_sync_failure: None,
            args: None,
            autoscaling: None,
            bonus_cpu_millis: None,
            bucket_refs,
            command: None,
            cpu_limit: None,
            cpu_request: None,
            custom_domains,
            enabled,
            entitlement_cpu_millis: None,
            env,
            expose_to_internet,
            file_mounts,
            health_check_path: None,
            health_check_port: None,
            image_digest: None,
            image_pull_secrets,
            image_repository: image_repository.into(),
            image_source: None,
            image_source_status: None,
            image_tag: image_tag.into(),
            init_containers: None,
            memory_limit: None,
            memory_limit_bytes: None,
            memory_request: None,
            memory_request_bytes: None,
            metrics: None,
            persistence,
            port: None,
            ports,
            replicas,
            resource_mode,
            resource_tier: None,
            resource_version: resource_version.into(),
            rightsizing: None,
            secret_refs,
            tag_is_floating,
            extra: serde_json::Map::new(),
        }
    }
}
