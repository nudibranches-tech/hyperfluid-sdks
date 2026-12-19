// this file is @generated
use super::{
    auth_spec::AuthSpec, autoscaling_spec::AutoscalingSpec,
    bucket_ref_spec_response::BucketRefSpecResponse,
    container_app_auth_status::ContainerAppAuthStatus, container_app_metrics::ContainerAppMetrics,
    container_app_port_response::ContainerAppPortResponse, cron_job_response::CronJobResponse,
    custom_domain_response::CustomDomainResponse, env_var_spec_response::EnvVarSpecResponse,
    external_network_attachment::ExternalNetworkAttachment,
    external_network_attachment_status::ExternalNetworkAttachmentStatus,
    file_mount_response::FileMountResponse, image_source::ImageSource,
    image_source_status::ImageSourceStatus, init_container_response::InitContainerResponse,
    persistence_response::PersistenceResponse, resource_mode::ResourceMode,
    resource_tier::ResourceTier, rightsizing_suggestion_response::RightsizingSuggestionResponse,
    secret_ref_spec_response::SecretRefSpecResponse,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppCrdSpecResponse {
    /// With `image_source`: whether the default "Git sync failed" alert rule
    /// is wanted.
    pub alert_on_sync_failure: Option<bool>,

    /// Main container arguments override. Empty = the image's CMD.
    pub args: Option<Vec<String>>,

    pub auth: Option<AuthSpec>,

    pub auth_status: Option<ContainerAppAuthStatus>,

    pub autoscaling: Option<AutoscalingSpec>,

    /// The free burst above the sold envelope, in millicores
    /// (`cpu_limit millis - entitlement_cpu_millis`), read directly off the live
    /// `cpu_limit`/entitlement — not re-derived from `CaasTierConfig` ratios, which
    /// would be undefined for a `resource_tier: null` app. `None` when the spec
    /// renders no explicit CPU limit (nothing to compute a ceiling from) or failed
    /// to parse.
    pub bonus_cpu_millis: Option<i64>,

    pub bucket_refs: Vec<BucketRefSpecResponse>,

    /// Main container entrypoint override. Empty = the image's ENTRYPOINT.
    pub command: Option<Vec<String>>,

    pub cpu_limit: Option<String>,

    pub cpu_request: Option<String>,

    pub cron_job: Option<CronJobResponse>,

    pub custom_domains: Vec<CustomDomainResponse>,

    pub enabled: bool,

    /// What this app's live CRD spec sells, in millicores — `resources.entitlement.cpu`
    /// via `footprint_from_spec` (ADR-0012 `× replicas`), with the same pre-#3628
    /// fallback to `resources.requests.cpu` `footprint_from_spec` applies. Populated
    /// even when `resource_tier` is `None` (a legacy CRD or a custom entitlement that
    /// doesn't match any tier on the table exactly) — self-sufficient for the detail
    /// screen so it never has to invent a sold number from the catalog (#3631).
    /// `None` only when the live spec itself failed to parse.
    pub entitlement_cpu_millis: Option<i64>,

    pub env: Vec<EnvVarSpecResponse>,

    /// Whether internet-facing routes are enabled for this app. Reflects the live CRD
    /// value so the edit dialog can prefill the current state.
    pub expose_to_internet: bool,

    /// The external networks (ADR-0093) the app is attached to, as written in
    /// `spec.network.externalNetworks`. Absent when none.
    pub external_networks: Option<Vec<ExternalNetworkAttachment>>,

    /// What the operator observes of each attachment
    /// (`status.externalNetworks`): the range carved, the pods' addresses, the
    /// rules digest and the `Attached` condition. Absent until it reports.
    pub external_networks_status: Option<Vec<ExternalNetworkAttachmentStatus>>,

    pub file_mounts: Vec<FileMountResponse>,

    pub health_check_path: Option<String>,

    pub health_check_port: Option<i32>,

    /// Digest the main image is pinned to, when there is one.
    pub image_digest: Option<String>,

    pub image_pull_secrets: Vec<String>,

    pub image_repository: String,

    pub image_source: Option<ImageSource>,

    pub image_source_status: Option<ImageSourceStatus>,

    pub image_tag: String,

    /// Init containers, run to completion (in order) before the main
    /// container starts. Defaults to empty so a newer hfctl (or any other
    /// generated client) talking to a server that predates this field does
    /// not fail to deserialize the response.
    pub init_containers: Option<Vec<InitContainerResponse>>,

    pub memory_limit: Option<String>,

    /// `memory_limit` as exact bytes — the ceiling a replica is killed at.
    /// Equal to `memory_request_bytes` for every tier (RAM gets no burst
    /// headroom: it is incompressible, so headroom above the reservation
    /// would only make the pod evictable under pressure); reported separately
    /// so a spec where the two do differ is shown as it is. `None` when the
    /// spec declares no memory limit or the quantity failed to parse.
    pub memory_limit_bytes: Option<i64>,

    pub memory_request: Option<String>,

    /// `memory_request` as exact bytes — what this replica is guaranteed, and
    /// (under the tier model, where memory `limit == request`) what was sold.
    /// Same rationale as `entitlement_cpu_millis`: the detail screen draws
    /// live working-set bytes against this figure, so it is handed over in
    /// the metric's own unit instead of as a `"256Mi"` string the frontend
    /// would have to parse. `None` when the spec declares no memory request
    /// or the quantity failed to parse.
    pub memory_request_bytes: Option<i64>,

    pub metrics: Option<ContainerAppMetrics>,

    pub persistence: Vec<PersistenceResponse>,

    /// The placement group the owner chose (ADR-0070 D5), `spec.placementGroup`.
    /// `None`: the app takes the defaults (where it runs is in the app's
    /// `placement`).
    pub placement_group: Option<String>,

    /// **Deprecated — read `ports`.** The primary port, or the raw
    /// `network.port` for an app that predates `ports`. `null` once neither
    /// exists — a raw TCP/UDP app has no port to single out.
    pub port: Option<i32>,

    /// Whether port forwarding (`spec.portForward`, ADR-0062) is on for this
    /// app: principals holding `container_app:port_forward` on it can open
    /// tunnels to its TCP ports. Tunnels open only while the platform's rules
    /// allow them too (`port_forward_allowed`). Absent (an older console)
    /// reads as off.
    pub port_forward: Option<bool>,

    /// Whether the platform allows port forwarding for this app's
    /// organization: the effective `container_apps_port_forward` security
    /// rule, which folds in the platform-wide `port_forward` rule and the
    /// availability. Off means a platform administrator must allow it before
    /// the owner's flag (`port_forward`) can take effect. Read-only, never
    /// accepted as input. An older console does not send it.
    pub port_forward_allowed: Option<bool>,

    /// Every port the app publishes, with the deprecated single-`port` form
    /// already folded in — an app that has never been edited since `ports`
    /// landed still reports one entry here.
    pub ports: Vec<ContainerAppPortResponse>,

    /// Replicas of a Deployment app; 0 for a CronJob app, which keeps none
    /// running between its runs.
    pub replicas: i32,

    pub resource_mode: ResourceMode,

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

    pub rightsizing: Option<RightsizingSuggestionResponse>,

    pub secret_refs: Vec<SecretRefSpecResponse>,

    /// Whether `image_tag` is a floating tag (`latest`, or a bare major or
    /// major.minor tag like `15`/`15.0`) that the upstream image can re-push
    /// under the same name. A tag like that never really pins a build: later
    /// patches, security fixes included, can land under it silently.
    /// Computed on the server, so clients never need their own copy of this
    /// check.
    pub tag_is_floating: bool,

    /// Whether the app's volumes are backed up (ADR-0063 D2): its `volumeBackup` choice, or
    /// always for the source-control forge.
    pub volume_backup_enabled: Option<bool>,

    /// The backup target (its name) the app's volume points go to, `null` for the platform's
    /// placement. Never set for the source-control forge.
    pub volume_backup_target: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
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
        resource_mode: impl Into<ResourceMode>,
        resource_version: impl Into<String>,
        secret_refs: Vec<SecretRefSpecResponse>,
        tag_is_floating: bool,
    ) -> Self {
        Self {
            alert_on_sync_failure: None,
            args: None,
            auth: None,
            auth_status: None,
            autoscaling: None,
            bonus_cpu_millis: None,
            bucket_refs,
            command: None,
            cpu_limit: None,
            cpu_request: None,
            cron_job: None,
            custom_domains,
            enabled,
            entitlement_cpu_millis: None,
            env,
            expose_to_internet,
            external_networks: None,
            external_networks_status: None,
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
            placement_group: None,
            port: None,
            port_forward: None,
            port_forward_allowed: None,
            ports,
            replicas,
            resource_mode: resource_mode.into(),
            resource_tier: None,
            resource_version: resource_version.into(),
            rightsizing: None,
            secret_refs,
            tag_is_floating,
            volume_backup_enabled: None,
            volume_backup_target: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppCrdSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("alert_on_sync_failure")?;
        let field_1 = fields.optional("args")?;
        let field_2 = fields.optional("auth")?;
        let field_3 = fields.optional("auth_status")?;
        let field_4 = fields.optional("autoscaling")?;
        let field_5 = fields.optional("bonus_cpu_millis")?;
        let field_6 = fields.required("bucket_refs")?;
        let field_7 = fields.optional("command")?;
        let field_8 = fields.optional("cpu_limit")?;
        let field_9 = fields.optional("cpu_request")?;
        let field_10 = fields.optional("cron_job")?;
        let field_11 = fields.required("custom_domains")?;
        let field_12 = fields.required("enabled")?;
        let field_13 = fields.optional("entitlement_cpu_millis")?;
        let field_14 = fields.required("env")?;
        let field_15 = fields.required("expose_to_internet")?;
        let field_16 = fields.optional("external_networks")?;
        let field_17 = fields.optional("external_networks_status")?;
        let field_18 = fields.required("file_mounts")?;
        let field_19 = fields.optional("health_check_path")?;
        let field_20 = fields.optional("health_check_port")?;
        let field_21 = fields.optional("image_digest")?;
        let field_22 = fields.required("image_pull_secrets")?;
        let field_23 = fields.required("image_repository")?;
        let field_24 = fields.optional("image_source")?;
        let field_25 = fields.optional("image_source_status")?;
        let field_26 = fields.required("image_tag")?;
        let field_27 = fields.optional("init_containers")?;
        let field_28 = fields.optional("memory_limit")?;
        let field_29 = fields.optional("memory_limit_bytes")?;
        let field_30 = fields.optional("memory_request")?;
        let field_31 = fields.optional("memory_request_bytes")?;
        let field_32 = fields.optional("metrics")?;
        let field_33 = fields.required("persistence")?;
        let field_34 = fields.optional("placement_group")?;
        let field_35 = fields.optional("port")?;
        let field_36 = fields.optional("port_forward")?;
        let field_37 = fields.optional("port_forward_allowed")?;
        let field_38 = fields.required("ports")?;
        let field_39 = fields.required("replicas")?;
        let field_40 = fields.required("resource_mode")?;
        let field_41 = fields.optional("resource_tier")?;
        let field_42 = fields.required("resource_version")?;
        let field_43 = fields.optional("rightsizing")?;
        let field_44 = fields.required("secret_refs")?;
        let field_45 = fields.required("tag_is_floating")?;
        let field_46 = fields.optional("volume_backup_enabled")?;
        let field_47 = fields.optional("volume_backup_target")?;
        let rest = fields.rest()?;
        Ok(Self {
            alert_on_sync_failure: field_0,
            args: field_1,
            auth: field_2,
            auth_status: field_3,
            autoscaling: field_4,
            bonus_cpu_millis: field_5,
            bucket_refs: field_6,
            command: field_7,
            cpu_limit: field_8,
            cpu_request: field_9,
            cron_job: field_10,
            custom_domains: field_11,
            enabled: field_12,
            entitlement_cpu_millis: field_13,
            env: field_14,
            expose_to_internet: field_15,
            external_networks: field_16,
            external_networks_status: field_17,
            file_mounts: field_18,
            health_check_path: field_19,
            health_check_port: field_20,
            image_digest: field_21,
            image_pull_secrets: field_22,
            image_repository: field_23,
            image_source: field_24,
            image_source_status: field_25,
            image_tag: field_26,
            init_containers: field_27,
            memory_limit: field_28,
            memory_limit_bytes: field_29,
            memory_request: field_30,
            memory_request_bytes: field_31,
            metrics: field_32,
            persistence: field_33,
            placement_group: field_34,
            port: field_35,
            port_forward: field_36,
            port_forward_allowed: field_37,
            ports: field_38,
            replicas: field_39,
            resource_mode: field_40,
            resource_tier: field_41,
            resource_version: field_42,
            rightsizing: field_43,
            secret_refs: field_44,
            tag_is_floating: field_45,
            volume_backup_enabled: field_46,
            volume_backup_target: field_47,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppCrdSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "alert_on_sync_failure", &self.alert_on_sync_failure)?;
        crate::models::codec::put_some(out, "args", &self.args)?;
        crate::models::codec::put_some(out, "auth", &self.auth)?;
        crate::models::codec::put_some(out, "auth_status", &self.auth_status)?;
        crate::models::codec::put_some(out, "autoscaling", &self.autoscaling)?;
        crate::models::codec::put_some(out, "bonus_cpu_millis", &self.bonus_cpu_millis)?;
        out.put("bucket_refs", &self.bucket_refs)?;
        crate::models::codec::put_some(out, "command", &self.command)?;
        crate::models::codec::put_some(out, "cpu_limit", &self.cpu_limit)?;
        crate::models::codec::put_some(out, "cpu_request", &self.cpu_request)?;
        crate::models::codec::put_some(out, "cron_job", &self.cron_job)?;
        out.put("custom_domains", &self.custom_domains)?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::put_some(
            out,
            "entitlement_cpu_millis",
            &self.entitlement_cpu_millis,
        )?;
        out.put("env", &self.env)?;
        out.put("expose_to_internet", &self.expose_to_internet)?;
        crate::models::codec::put_some(out, "external_networks", &self.external_networks)?;
        crate::models::codec::put_some(
            out,
            "external_networks_status",
            &self.external_networks_status,
        )?;
        out.put("file_mounts", &self.file_mounts)?;
        crate::models::codec::put_some(out, "health_check_path", &self.health_check_path)?;
        crate::models::codec::put_some(out, "health_check_port", &self.health_check_port)?;
        crate::models::codec::put_some(out, "image_digest", &self.image_digest)?;
        out.put("image_pull_secrets", &self.image_pull_secrets)?;
        out.put("image_repository", &self.image_repository)?;
        crate::models::codec::put_some(out, "image_source", &self.image_source)?;
        crate::models::codec::put_some(out, "image_source_status", &self.image_source_status)?;
        out.put("image_tag", &self.image_tag)?;
        crate::models::codec::put_some(out, "init_containers", &self.init_containers)?;
        crate::models::codec::put_some(out, "memory_limit", &self.memory_limit)?;
        crate::models::codec::put_some(out, "memory_limit_bytes", &self.memory_limit_bytes)?;
        crate::models::codec::put_some(out, "memory_request", &self.memory_request)?;
        crate::models::codec::put_some(out, "memory_request_bytes", &self.memory_request_bytes)?;
        crate::models::codec::put_some(out, "metrics", &self.metrics)?;
        out.put("persistence", &self.persistence)?;
        crate::models::codec::put_some(out, "placement_group", &self.placement_group)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "port_forward_allowed", &self.port_forward_allowed)?;
        out.put("ports", &self.ports)?;
        out.put("replicas", &self.replicas)?;
        out.put("resource_mode", &self.resource_mode)?;
        crate::models::codec::put_some(out, "resource_tier", &self.resource_tier)?;
        out.put("resource_version", &self.resource_version)?;
        crate::models::codec::put_some(out, "rightsizing", &self.rightsizing)?;
        out.put("secret_refs", &self.secret_refs)?;
        out.put("tag_is_floating", &self.tag_is_floating)?;
        crate::models::codec::put_some(out, "volume_backup_enabled", &self.volume_backup_enabled)?;
        crate::models::codec::put_some(out, "volume_backup_target", &self.volume_backup_target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppCrdSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppCrdSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
