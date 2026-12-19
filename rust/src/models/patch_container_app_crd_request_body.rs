// this file is @generated
use super::{
    auth_spec::AuthSpec, autoscaling_spec::AutoscalingSpec, bucket_ref_input::BucketRefInput,
    container_app_metrics::ContainerAppMetrics,
    container_app_network_input::ContainerAppNetworkInput,
    container_app_port_input::ContainerAppPortInput, cron_job_input::CronJobInput,
    custom_domain_input::CustomDomainInput, custom_resource_input::CustomResourceInput,
    env_var_input::EnvVarInput, file_mount_input::FileMountInput, image_source::ImageSource,
    init_container_input::InitContainerInput, persistence_input::PersistenceInput,
    placement_edit_dto::PlacementEditDto, resource_mode::ResourceMode, resource_tier::ResourceTier,
    secret_ref_input::SecretRefInput, volume_backup_input::VolumeBackupInput,
};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchContainerAppCrdRequestBody {
    /// Enable or disable the default "Git sync failed" alert rule of an app
    /// with a Git source. Omit to leave it unchanged.
    pub alert_on_sync_failure: Option<Option<bool>>,

    /// Main container arguments. PATCH semantics: `null` (omit) leaves the
    /// current value alone; an empty array clears it back to the image's CMD;
    /// a non-empty array replaces it.
    pub args: Option<Option<Vec<String>>>,

    pub auth: Option<Option<AuthSpec>>,

    pub autoscaling: Option<Option<AutoscalingSpec>>,

    /// Env vars resolved from a bucket of the organization. PATCH semantics:
    /// `null` (omit) leaves the bucket-sourced entries alone; an array (empty
    /// included) replaces them all. Admitted like the create's `bucket_refs`.
    pub bucket_refs: Option<Option<Vec<BucketRefInput>>>,

    /// When `true`, turns sign-in off. Mutually exclusive with `auth`.
    pub clear_auth: Option<Option<bool>>,

    /// When `true`, removes the autoscaling: the app runs `replicas` again.
    /// Mutually exclusive with `autoscaling`.
    pub clear_autoscaling: Option<Option<bool>>,

    /// When `true`, turns a CronJob app back into a Deployment of one replica
    /// (the same body may set `replicas` and `autoscaling`), on the resources
    /// it had. Mutually exclusive with `cron_job`; 400 for an app that is not a
    /// CronJob.
    pub clear_cron_job: Option<Option<bool>>,

    /// When `true`, removes any existing health check from the spec. Mutually
    /// exclusive with `health_check_path` / `health_check_port`: sending both
    /// returns a 400 Bad Request.
    pub clear_health_check: Option<Option<bool>>,

    /// When `true`, removes the metrics declaration. Mutually exclusive with
    /// `metrics`.
    pub clear_metrics: Option<Option<bool>>,

    /// Main container entrypoint. PATCH semantics: `null` (omit) leaves the
    /// current value alone; an empty array clears it back to the image's
    /// ENTRYPOINT; a non-empty array replaces it.
    pub command: Option<Option<Vec<String>>>,

    /// Must be `true` to lower the replica reservation (`replicas`, or
    /// `autoscaling.maxReplicas` for an autoscaled app) of an app with a
    /// `perReplica` volume: the volumes of the replicas above the new
    /// reservation are deleted once those replicas are gone, with their data.
    /// Without it such a patch is refused with 400. Stopping the app
    /// (`enabled: false`) keeps every volume and needs no confirmation.
    pub confirm_volume_deletion: Option<Option<bool>>,

    pub cron_job: Option<Option<CronJobInput>>,

    /// Custom domains to expose the app on. PATCH semantics: `null` (omit)
    /// leaves existing entries alone; an empty array clears them; a non-empty
    /// array replaces the full list.
    pub custom_domains: Option<Option<Vec<CustomDomainInput>>>,

    pub custom_resources: Option<Option<CustomResourceInput>>,

    /// Stop (`false`) or start (`true`) the application. `false` scales the
    /// workload to zero while keeping `replicas` in the spec; `true` runs that
    /// count again. Starting an app whose `replicas` is 0 (scaled down by hand)
    /// restores one replica unless `replicas` is set in the same call. Omit to
    /// leave the current value unchanged.
    pub enabled: Option<Option<bool>>,

    pub env: Option<Option<Vec<EnvVarInput>>>,

    /// When set, flips internet exposure on or off. `false` removes the platform
    /// host route and all custom-domain routes while keeping the ClusterIP Service.
    /// `true` restores them. Omit to leave the current value unchanged.
    pub expose_to_internet: Option<Option<bool>>,

    /// Files to mount into the container. PATCH semantics: `null` (omit) leaves
    /// existing entries alone; an empty array clears them; a non-empty array
    /// replaces the full list. Subject to the same per-file and total inline
    /// size caps as `POST`.
    pub file_mounts: Option<Option<Vec<FileMountInput>>>,

    pub health_check_path: Option<Option<String>>,

    pub health_check_port: Option<Option<i32>>,

    /// Pins the literal image to this content digest (`sha256:<64 lowercase
    /// hex>`): the pod runs `repository:tag@digest`. Sent with a new
    /// `image_repository` or `image_tag`, it pins the new image; a new image
    /// sent without it drops the old pin. Omit to leave the digest as the rest
    /// of the patch leaves it. Refused with 409 while a Git source is attached.
    pub image_digest: Option<Option<String>>,

    /// Names of secrets from the secret store to use as image pull secrets. Replaces existing pull secrets when set.
    pub image_pull_secrets: Option<Option<Vec<String>>>,

    /// Refused with 409 while a Git source is attached: Git owns the image.
    pub image_repository: Option<Option<String>>,

    pub image_source: Option<Option<ImageSource>>,

    /// Refused with 409 while a Git source is attached: Git owns the image.
    pub image_tag: Option<Option<String>>,

    /// Init containers. PATCH semantics: `null` (omit) leaves existing entries
    /// alone, which is what protects a template-provisioned init container
    /// (e.g. Forgejo's `bootstrap-oidc`) from an unrelated edit; an empty
    /// array clears every entry; a non-empty array replaces the full list.
    pub init_containers: Option<Option<Vec<InitContainerInput>>>,

    pub metrics: Option<Option<ContainerAppMetrics>>,

    pub network: Option<Option<ContainerAppNetworkInput>>,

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
    pub persistence: Option<Option<Vec<PersistenceInput>>>,

    pub placement: Option<Option<PlacementEditDto>>,

    /// **Deprecated — use `ports`.** On an app without `ports` it becomes the
    /// app's single `http` port; once the app has `ports` it is ignored. It is
    /// never written to the CR itself.
    pub port: Option<Option<i32>>,

    /// Turn port forwarding (ADR-0062) on (`true`) or off (`false`) for this
    /// app: while on, principals holding `container_app:port_forward` on it can
    /// open tunnels to its TCP ports with `hfctl port-forward app/<slug> <port>`.
    /// Omit to leave it unchanged. `true` is refused with 403
    /// `PORT_FORWARD_DISABLED` while the platform keeps the
    /// `container_apps_port_forward` rule off, and with 400 for an app that
    /// backs a dev workstation; `false` is always accepted.
    pub port_forward: Option<Option<bool>>,

    /// Ports the container listens on. PATCH semantics: `null` (omit) leaves
    /// existing entries alone; an array replaces the full list and drops the
    /// deprecated `port`, an empty one leaving the app listening on no port,
    /// which no other application or internet visitor can reach.
    pub ports: Option<Option<Vec<ContainerAppPortInput>>>,

    pub replicas: Option<Option<i32>>,

    pub resource_mode: Option<Option<ResourceMode>>,

    pub resource_tier: Option<Option<ResourceTier>>,

    /// If set, the patch will be rejected with 409 Conflict when the live object's
    /// resourceVersion differs. Recommended for any UI-driven edit to prevent
    /// silent last-write-wins on concurrent modifications.
    pub resource_version: Option<Option<String>>,

    pub secret_refs: Option<Option<Vec<SecretRefInput>>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchContainerAppCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            alert_on_sync_failure: None,
            args: None,
            auth: None,
            autoscaling: None,
            bucket_refs: None,
            clear_auth: None,
            clear_autoscaling: None,
            clear_cron_job: None,
            clear_health_check: None,
            clear_metrics: None,
            command: None,
            confirm_volume_deletion: None,
            cron_job: None,
            custom_domains: None,
            custom_resources: None,
            enabled: None,
            env: None,
            expose_to_internet: None,
            file_mounts: None,
            health_check_path: None,
            health_check_port: None,
            image_digest: None,
            image_pull_secrets: None,
            image_repository: None,
            image_source: None,
            image_tag: None,
            init_containers: None,
            metrics: None,
            network: None,
            persistence: None,
            placement: None,
            port: None,
            port_forward: None,
            ports: None,
            replicas: None,
            resource_mode: None,
            resource_tier: None,
            resource_version: None,
            secret_refs: None,
            volume_backup: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `alert_on_sync_failure`.
    #[must_use]
    pub fn alert_on_sync_failure(mut self, alert_on_sync_failure: impl Into<bool>) -> Self {
        self.alert_on_sync_failure = Some(Some(alert_on_sync_failure.into()));
        self
    }

    /// Sends `alert_on_sync_failure` as `null`, clearing it.
    #[must_use]
    pub fn clear_alert_on_sync_failure(mut self) -> Self {
        self.alert_on_sync_failure = Some(None);
        self
    }

    /// Sets `args`.
    #[must_use]
    pub fn args(mut self, args: impl Into<Vec<String>>) -> Self {
        self.args = Some(Some(args.into()));
        self
    }

    /// Sends `args` as `null`, clearing it.
    #[must_use]
    pub fn clear_args(mut self) -> Self {
        self.args = Some(None);
        self
    }

    /// Sets `auth`.
    #[must_use]
    pub fn auth(mut self, auth: impl Into<AuthSpec>) -> Self {
        self.auth = Some(Some(auth.into()));
        self
    }

    /// Sets `autoscaling`.
    #[must_use]
    pub fn autoscaling(mut self, autoscaling: impl Into<AutoscalingSpec>) -> Self {
        self.autoscaling = Some(Some(autoscaling.into()));
        self
    }

    /// Sets `bucket_refs`.
    #[must_use]
    pub fn bucket_refs(mut self, bucket_refs: impl Into<Vec<BucketRefInput>>) -> Self {
        self.bucket_refs = Some(Some(bucket_refs.into()));
        self
    }

    /// Sends `bucket_refs` as `null`, clearing it.
    #[must_use]
    pub fn clear_bucket_refs(mut self) -> Self {
        self.bucket_refs = Some(None);
        self
    }

    /// Sets `clear_auth`.
    #[must_use]
    pub fn clear_auth(mut self, clear_auth: impl Into<bool>) -> Self {
        self.clear_auth = Some(Some(clear_auth.into()));
        self
    }

    /// Sends `clear_auth` as `null`, clearing it.
    #[must_use]
    pub fn clear_clear_auth(mut self) -> Self {
        self.clear_auth = Some(None);
        self
    }

    /// Sets `clear_autoscaling`.
    #[must_use]
    pub fn clear_autoscaling(mut self, clear_autoscaling: impl Into<bool>) -> Self {
        self.clear_autoscaling = Some(Some(clear_autoscaling.into()));
        self
    }

    /// Sends `clear_autoscaling` as `null`, clearing it.
    #[must_use]
    pub fn clear_clear_autoscaling(mut self) -> Self {
        self.clear_autoscaling = Some(None);
        self
    }

    /// Sets `clear_cron_job`.
    #[must_use]
    pub fn clear_cron_job(mut self, clear_cron_job: impl Into<bool>) -> Self {
        self.clear_cron_job = Some(Some(clear_cron_job.into()));
        self
    }

    /// Sends `clear_cron_job` as `null`, clearing it.
    #[must_use]
    pub fn clear_clear_cron_job(mut self) -> Self {
        self.clear_cron_job = Some(None);
        self
    }

    /// Sets `clear_health_check`.
    #[must_use]
    pub fn clear_health_check(mut self, clear_health_check: impl Into<bool>) -> Self {
        self.clear_health_check = Some(Some(clear_health_check.into()));
        self
    }

    /// Sends `clear_health_check` as `null`, clearing it.
    #[must_use]
    pub fn clear_clear_health_check(mut self) -> Self {
        self.clear_health_check = Some(None);
        self
    }

    /// Sets `clear_metrics`.
    #[must_use]
    pub fn clear_metrics(mut self, clear_metrics: impl Into<bool>) -> Self {
        self.clear_metrics = Some(Some(clear_metrics.into()));
        self
    }

    /// Sends `clear_metrics` as `null`, clearing it.
    #[must_use]
    pub fn clear_clear_metrics(mut self) -> Self {
        self.clear_metrics = Some(None);
        self
    }

    /// Sets `command`.
    #[must_use]
    pub fn command(mut self, command: impl Into<Vec<String>>) -> Self {
        self.command = Some(Some(command.into()));
        self
    }

    /// Sends `command` as `null`, clearing it.
    #[must_use]
    pub fn clear_command(mut self) -> Self {
        self.command = Some(None);
        self
    }

    /// Sets `confirm_volume_deletion`.
    #[must_use]
    pub fn confirm_volume_deletion(mut self, confirm_volume_deletion: impl Into<bool>) -> Self {
        self.confirm_volume_deletion = Some(Some(confirm_volume_deletion.into()));
        self
    }

    /// Sends `confirm_volume_deletion` as `null`, clearing it.
    #[must_use]
    pub fn clear_confirm_volume_deletion(mut self) -> Self {
        self.confirm_volume_deletion = Some(None);
        self
    }

    /// Sets `cron_job`.
    #[must_use]
    pub fn cron_job(mut self, cron_job: impl Into<CronJobInput>) -> Self {
        self.cron_job = Some(Some(cron_job.into()));
        self
    }

    /// Sets `custom_domains`.
    #[must_use]
    pub fn custom_domains(mut self, custom_domains: impl Into<Vec<CustomDomainInput>>) -> Self {
        self.custom_domains = Some(Some(custom_domains.into()));
        self
    }

    /// Sends `custom_domains` as `null`, clearing it.
    #[must_use]
    pub fn clear_custom_domains(mut self) -> Self {
        self.custom_domains = Some(None);
        self
    }

    /// Sets `custom_resources`.
    #[must_use]
    pub fn custom_resources(mut self, custom_resources: impl Into<CustomResourceInput>) -> Self {
        self.custom_resources = Some(Some(custom_resources.into()));
        self
    }

    /// Sends `custom_resources` as `null`, clearing it.
    #[must_use]
    pub fn clear_custom_resources(mut self) -> Self {
        self.custom_resources = Some(None);
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(Some(enabled.into()));
        self
    }

    /// Sends `enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_enabled(mut self) -> Self {
        self.enabled = Some(None);
        self
    }

    /// Sets `env`.
    #[must_use]
    pub fn env(mut self, env: impl Into<Vec<EnvVarInput>>) -> Self {
        self.env = Some(Some(env.into()));
        self
    }

    /// Sends `env` as `null`, clearing it.
    #[must_use]
    pub fn clear_env(mut self) -> Self {
        self.env = Some(None);
        self
    }

    /// Sets `expose_to_internet`.
    #[must_use]
    pub fn expose_to_internet(mut self, expose_to_internet: impl Into<bool>) -> Self {
        self.expose_to_internet = Some(Some(expose_to_internet.into()));
        self
    }

    /// Sends `expose_to_internet` as `null`, clearing it.
    #[must_use]
    pub fn clear_expose_to_internet(mut self) -> Self {
        self.expose_to_internet = Some(None);
        self
    }

    /// Sets `file_mounts`.
    #[must_use]
    pub fn file_mounts(mut self, file_mounts: impl Into<Vec<FileMountInput>>) -> Self {
        self.file_mounts = Some(Some(file_mounts.into()));
        self
    }

    /// Sends `file_mounts` as `null`, clearing it.
    #[must_use]
    pub fn clear_file_mounts(mut self) -> Self {
        self.file_mounts = Some(None);
        self
    }

    /// Sets `health_check_path`.
    #[must_use]
    pub fn health_check_path(mut self, health_check_path: impl Into<String>) -> Self {
        self.health_check_path = Some(Some(health_check_path.into()));
        self
    }

    /// Sends `health_check_path` as `null`, clearing it.
    #[must_use]
    pub fn clear_health_check_path(mut self) -> Self {
        self.health_check_path = Some(None);
        self
    }

    /// Sets `health_check_port`.
    #[must_use]
    pub fn health_check_port(mut self, health_check_port: impl Into<i32>) -> Self {
        self.health_check_port = Some(Some(health_check_port.into()));
        self
    }

    /// Sends `health_check_port` as `null`, clearing it.
    #[must_use]
    pub fn clear_health_check_port(mut self) -> Self {
        self.health_check_port = Some(None);
        self
    }

    /// Sets `image_digest`.
    #[must_use]
    pub fn image_digest(mut self, image_digest: impl Into<String>) -> Self {
        self.image_digest = Some(Some(image_digest.into()));
        self
    }

    /// Sends `image_digest` as `null`, clearing it.
    #[must_use]
    pub fn clear_image_digest(mut self) -> Self {
        self.image_digest = Some(None);
        self
    }

    /// Sets `image_pull_secrets`.
    #[must_use]
    pub fn image_pull_secrets(mut self, image_pull_secrets: impl Into<Vec<String>>) -> Self {
        self.image_pull_secrets = Some(Some(image_pull_secrets.into()));
        self
    }

    /// Sends `image_pull_secrets` as `null`, clearing it.
    #[must_use]
    pub fn clear_image_pull_secrets(mut self) -> Self {
        self.image_pull_secrets = Some(None);
        self
    }

    /// Sets `image_repository`.
    #[must_use]
    pub fn image_repository(mut self, image_repository: impl Into<String>) -> Self {
        self.image_repository = Some(Some(image_repository.into()));
        self
    }

    /// Sends `image_repository` as `null`, clearing it.
    #[must_use]
    pub fn clear_image_repository(mut self) -> Self {
        self.image_repository = Some(None);
        self
    }

    /// Sets `image_source`.
    #[must_use]
    pub fn image_source(mut self, image_source: impl Into<ImageSource>) -> Self {
        self.image_source = Some(Some(image_source.into()));
        self
    }

    /// Sends `image_source` as `null`, clearing it.
    #[must_use]
    pub fn clear_image_source(mut self) -> Self {
        self.image_source = Some(None);
        self
    }

    /// Sets `image_tag`.
    #[must_use]
    pub fn image_tag(mut self, image_tag: impl Into<String>) -> Self {
        self.image_tag = Some(Some(image_tag.into()));
        self
    }

    /// Sends `image_tag` as `null`, clearing it.
    #[must_use]
    pub fn clear_image_tag(mut self) -> Self {
        self.image_tag = Some(None);
        self
    }

    /// Sets `init_containers`.
    #[must_use]
    pub fn init_containers(mut self, init_containers: impl Into<Vec<InitContainerInput>>) -> Self {
        self.init_containers = Some(Some(init_containers.into()));
        self
    }

    /// Sends `init_containers` as `null`, clearing it.
    #[must_use]
    pub fn clear_init_containers(mut self) -> Self {
        self.init_containers = Some(None);
        self
    }

    /// Sets `metrics`.
    #[must_use]
    pub fn metrics(mut self, metrics: impl Into<ContainerAppMetrics>) -> Self {
        self.metrics = Some(Some(metrics.into()));
        self
    }

    /// Sets `network`.
    #[must_use]
    pub fn network(mut self, network: impl Into<ContainerAppNetworkInput>) -> Self {
        self.network = Some(Some(network.into()));
        self
    }

    /// Sends `network` as `null`, clearing it.
    #[must_use]
    pub fn clear_network(mut self) -> Self {
        self.network = Some(None);
        self
    }

    /// Sets `persistence`.
    #[must_use]
    pub fn persistence(mut self, persistence: impl Into<Vec<PersistenceInput>>) -> Self {
        self.persistence = Some(Some(persistence.into()));
        self
    }

    /// Sends `persistence` as `null`, clearing it.
    #[must_use]
    pub fn clear_persistence(mut self) -> Self {
        self.persistence = Some(None);
        self
    }

    /// Sets `placement`.
    #[must_use]
    pub fn placement(mut self, placement: impl Into<PlacementEditDto>) -> Self {
        self.placement = Some(Some(placement.into()));
        self
    }

    /// Sends `placement` as `null`, clearing it.
    #[must_use]
    pub fn clear_placement(mut self) -> Self {
        self.placement = Some(None);
        self
    }

    /// Sets `port`.
    #[must_use]
    pub fn port(mut self, port: impl Into<i32>) -> Self {
        self.port = Some(Some(port.into()));
        self
    }

    /// Sends `port` as `null`, clearing it.
    #[must_use]
    pub fn clear_port(mut self) -> Self {
        self.port = Some(None);
        self
    }

    /// Sets `port_forward`.
    #[must_use]
    pub fn port_forward(mut self, port_forward: impl Into<bool>) -> Self {
        self.port_forward = Some(Some(port_forward.into()));
        self
    }

    /// Sends `port_forward` as `null`, clearing it.
    #[must_use]
    pub fn clear_port_forward(mut self) -> Self {
        self.port_forward = Some(None);
        self
    }

    /// Sets `ports`.
    #[must_use]
    pub fn ports(mut self, ports: impl Into<Vec<ContainerAppPortInput>>) -> Self {
        self.ports = Some(Some(ports.into()));
        self
    }

    /// Sends `ports` as `null`, clearing it.
    #[must_use]
    pub fn clear_ports(mut self) -> Self {
        self.ports = Some(None);
        self
    }

    /// Sets `replicas`.
    #[must_use]
    pub fn replicas(mut self, replicas: impl Into<i32>) -> Self {
        self.replicas = Some(Some(replicas.into()));
        self
    }

    /// Sends `replicas` as `null`, clearing it.
    #[must_use]
    pub fn clear_replicas(mut self) -> Self {
        self.replicas = Some(None);
        self
    }

    /// Sets `resource_mode`.
    #[must_use]
    pub fn resource_mode(mut self, resource_mode: impl Into<ResourceMode>) -> Self {
        self.resource_mode = Some(Some(resource_mode.into()));
        self
    }

    /// Sends `resource_mode` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_mode(mut self) -> Self {
        self.resource_mode = Some(None);
        self
    }

    /// Sets `resource_tier`.
    #[must_use]
    pub fn resource_tier(mut self, resource_tier: impl Into<ResourceTier>) -> Self {
        self.resource_tier = Some(Some(resource_tier.into()));
        self
    }

    /// Sends `resource_tier` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_tier(mut self) -> Self {
        self.resource_tier = Some(None);
        self
    }

    /// Sets `resource_version`.
    #[must_use]
    pub fn resource_version(mut self, resource_version: impl Into<String>) -> Self {
        self.resource_version = Some(Some(resource_version.into()));
        self
    }

    /// Sends `resource_version` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_version(mut self) -> Self {
        self.resource_version = Some(None);
        self
    }

    /// Sets `secret_refs`.
    #[must_use]
    pub fn secret_refs(mut self, secret_refs: impl Into<Vec<SecretRefInput>>) -> Self {
        self.secret_refs = Some(Some(secret_refs.into()));
        self
    }

    /// Sends `secret_refs` as `null`, clearing it.
    #[must_use]
    pub fn clear_secret_refs(mut self) -> Self {
        self.secret_refs = Some(None);
        self
    }

    /// Sets `volume_backup`.
    #[must_use]
    pub fn volume_backup(mut self, volume_backup: impl Into<VolumeBackupInput>) -> Self {
        self.volume_backup = Some(Some(volume_backup.into()));
        self
    }

    /// Sends `volume_backup` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backup(mut self) -> Self {
        self.volume_backup = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchContainerAppCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("alert_on_sync_failure")?;
        let field_1 = fields.nullable("args")?;
        let field_2 = fields.nullable("auth")?;
        let field_3 = fields.nullable("autoscaling")?;
        let field_4 = fields.nullable("bucket_refs")?;
        let field_5 = fields.nullable("clear_auth")?;
        let field_6 = fields.nullable("clear_autoscaling")?;
        let field_7 = fields.nullable("clear_cron_job")?;
        let field_8 = fields.nullable("clear_health_check")?;
        let field_9 = fields.nullable("clear_metrics")?;
        let field_10 = fields.nullable("command")?;
        let field_11 = fields.nullable("confirm_volume_deletion")?;
        let field_12 = fields.nullable("cron_job")?;
        let field_13 = fields.nullable("custom_domains")?;
        let field_14 = fields.nullable("custom_resources")?;
        let field_15 = fields.nullable("enabled")?;
        let field_16 = fields.nullable("env")?;
        let field_17 = fields.nullable("expose_to_internet")?;
        let field_18 = fields.nullable("file_mounts")?;
        let field_19 = fields.nullable("health_check_path")?;
        let field_20 = fields.nullable("health_check_port")?;
        let field_21 = fields.nullable("image_digest")?;
        let field_22 = fields.nullable("image_pull_secrets")?;
        let field_23 = fields.nullable("image_repository")?;
        let field_24 = fields.nullable("image_source")?;
        let field_25 = fields.nullable("image_tag")?;
        let field_26 = fields.nullable("init_containers")?;
        let field_27 = fields.nullable("metrics")?;
        let field_28 = fields.nullable("network")?;
        let field_29 = fields.nullable("persistence")?;
        let field_30 = fields.nullable("placement")?;
        let field_31 = fields.nullable("port")?;
        let field_32 = fields.nullable("port_forward")?;
        let field_33 = fields.nullable("ports")?;
        let field_34 = fields.nullable("replicas")?;
        let field_35 = fields.nullable("resource_mode")?;
        let field_36 = fields.nullable("resource_tier")?;
        let field_37 = fields.nullable("resource_version")?;
        let field_38 = fields.nullable("secret_refs")?;
        let field_39 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            alert_on_sync_failure: field_0,
            args: field_1,
            auth: field_2,
            autoscaling: field_3,
            bucket_refs: field_4,
            clear_auth: field_5,
            clear_autoscaling: field_6,
            clear_cron_job: field_7,
            clear_health_check: field_8,
            clear_metrics: field_9,
            command: field_10,
            confirm_volume_deletion: field_11,
            cron_job: field_12,
            custom_domains: field_13,
            custom_resources: field_14,
            enabled: field_15,
            env: field_16,
            expose_to_internet: field_17,
            file_mounts: field_18,
            health_check_path: field_19,
            health_check_port: field_20,
            image_digest: field_21,
            image_pull_secrets: field_22,
            image_repository: field_23,
            image_source: field_24,
            image_tag: field_25,
            init_containers: field_26,
            metrics: field_27,
            network: field_28,
            persistence: field_29,
            placement: field_30,
            port: field_31,
            port_forward: field_32,
            ports: field_33,
            replicas: field_34,
            resource_mode: field_35,
            resource_tier: field_36,
            resource_version: field_37,
            secret_refs: field_38,
            volume_backup: field_39,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchContainerAppCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "alert_on_sync_failure", &self.alert_on_sync_failure)?;
        crate::models::codec::put_some(out, "args", &self.args)?;
        crate::models::codec::put_some(out, "auth", &self.auth)?;
        crate::models::codec::put_some(out, "autoscaling", &self.autoscaling)?;
        crate::models::codec::put_some(out, "bucket_refs", &self.bucket_refs)?;
        crate::models::codec::put_some(out, "clear_auth", &self.clear_auth)?;
        crate::models::codec::put_some(out, "clear_autoscaling", &self.clear_autoscaling)?;
        crate::models::codec::put_some(out, "clear_cron_job", &self.clear_cron_job)?;
        crate::models::codec::put_some(out, "clear_health_check", &self.clear_health_check)?;
        crate::models::codec::put_some(out, "clear_metrics", &self.clear_metrics)?;
        crate::models::codec::put_some(out, "command", &self.command)?;
        crate::models::codec::put_some(
            out,
            "confirm_volume_deletion",
            &self.confirm_volume_deletion,
        )?;
        crate::models::codec::put_some(out, "cron_job", &self.cron_job)?;
        crate::models::codec::put_some(out, "custom_domains", &self.custom_domains)?;
        crate::models::codec::put_some(out, "custom_resources", &self.custom_resources)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "env", &self.env)?;
        crate::models::codec::put_some(out, "expose_to_internet", &self.expose_to_internet)?;
        crate::models::codec::put_some(out, "file_mounts", &self.file_mounts)?;
        crate::models::codec::put_some(out, "health_check_path", &self.health_check_path)?;
        crate::models::codec::put_some(out, "health_check_port", &self.health_check_port)?;
        crate::models::codec::put_some(out, "image_digest", &self.image_digest)?;
        crate::models::codec::put_some(out, "image_pull_secrets", &self.image_pull_secrets)?;
        crate::models::codec::put_some(out, "image_repository", &self.image_repository)?;
        crate::models::codec::put_some(out, "image_source", &self.image_source)?;
        crate::models::codec::put_some(out, "image_tag", &self.image_tag)?;
        crate::models::codec::put_some(out, "init_containers", &self.init_containers)?;
        crate::models::codec::put_some(out, "metrics", &self.metrics)?;
        crate::models::codec::put_some(out, "network", &self.network)?;
        crate::models::codec::put_some(out, "persistence", &self.persistence)?;
        crate::models::codec::put_some(out, "placement", &self.placement)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "ports", &self.ports)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::put_some(out, "resource_mode", &self.resource_mode)?;
        crate::models::codec::put_some(out, "resource_tier", &self.resource_tier)?;
        crate::models::codec::put_some(out, "resource_version", &self.resource_version)?;
        crate::models::codec::put_some(out, "secret_refs", &self.secret_refs)?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchContainerAppCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchContainerAppCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
