// this file is @generated
use super::{
    autoscaling_spec::AutoscalingSpec, bucket_ref_input::BucketRefInput,
    container_app_metrics::ContainerAppMetrics,
    container_app_network_input::ContainerAppNetworkInput,
    container_app_port_input::ContainerAppPortInput, cron_job_input::CronJobInput,
    custom_domain_input::CustomDomainInput, custom_resource_input::CustomResourceInput,
    env_var_input::EnvVarInput, file_mount_input::FileMountInput, image_source::ImageSource,
    init_container_input::InitContainerInput, persistence_input::PersistenceInput,
    resource_mode::ResourceMode, resource_tier::ResourceTier, secret_ref_input::SecretRefInput,
    volume_backup_input::VolumeBackupInput, workload_egress::WorkloadEgress,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateContainerAppCrdRequestBody {
    /// With `image_source`: whether to create the default "Git sync failed"
    /// alert rule. Absent means yes.
    pub alert_on_sync_failure: Option<Option<bool>>,

    /// Arguments passed to the main container's entrypoint. Empty (or omitted)
    /// keeps the image's CMD.
    pub args: Option<Vec<String>>,

    pub autoscaling: Option<Option<AutoscalingSpec>>,

    /// Env vars resolved from a bucket of the organization (endpoint, name,
    /// credentials…). See `BucketRefInput`.
    pub bucket_refs: Option<Vec<BucketRefInput>>,

    /// Entrypoint of the main container. Empty (or omitted) keeps the image's
    /// ENTRYPOINT.
    pub command: Option<Vec<String>>,

    pub cron_job: Option<Option<CronJobInput>>,

    /// Bring-your-own custom domains. Each FQDN's apex must have a `Verified`
    /// `DomainVerification` for the platform to provision a route + cert; otherwise
    /// the per-domain status sits in `PendingVerification` until the user completes
    /// ownership verification.
    pub custom_domains: Option<Vec<CustomDomainInput>>,

    pub custom_resources: Option<Option<CustomResourceInput>>,

    /// Free-text description, at most 1000 characters. A blank value is the
    /// same as leaving it out.
    pub description: Option<Option<String>>,

    pub egress: Option<Option<WorkloadEgress>>,

    pub enabled: bool,

    pub env: Option<Vec<EnvVarInput>>,

    /// Whether to create internet-facing routes (platform host route and custom-domain
    /// routes) for this app. Defaults to `false` — new apps are private by default.
    /// When `false`, the platform keeps the ClusterIP Service so the app is still
    /// reachable in-cluster. Set to `true` to opt into a public endpoint explicitly.
    pub expose_to_internet: Option<bool>,

    /// Files to mount into the container at startup. Each entry is either an
    /// inline literal or a reference to a platform secret. Inline content is
    /// hard-capped at 8 KiB per file and 32 KiB total across all entries —
    /// file mounts are for small configs, not data.
    pub file_mounts: Option<Vec<FileMountInput>>,

    pub health_check_path: Option<Option<String>>,

    pub health_check_port: Option<Option<i32>>,

    /// Content digest (`sha256:<64 lowercase hex>`) that pins the literal
    /// image: the pod runs `image_repository:image_tag@image_digest`, so what
    /// runs is exactly what was built even if the tag moves. Refused with
    /// `image_source`, whose digest comes from `hyperfluid.toml`. Absent leaves
    /// the spec without a digest.
    pub image_digest: Option<Option<String>>,

    /// Names of secrets from the secret store to use as image pull secrets.
    pub image_pull_secrets: Option<Vec<String>>,

    /// Required unless `image_source` is set, and refused with it.
    pub image_repository: Option<String>,

    pub image_source: Option<Option<ImageSource>>,

    /// Required unless `image_source` is set, and refused with it.
    pub image_tag: Option<String>,

    /// Init containers, run to completion (in order) before the main
    /// container starts. Each inherits the app's resolved env and persistent
    /// volumes by default. Capped at 4 entries.
    pub init_containers: Option<Vec<InitContainerInput>>,

    pub metrics: Option<Option<ContainerAppMetrics>>,

    /// Display name shown in the console, at most 255 characters. Several apps
    /// may share one; only `slug` is unique.
    pub name: String,

    pub network: Option<Option<ContainerAppNetworkInput>>,

    /// Persistent volumes attached to the container. Capped at 8
    /// entries. PVCs are always `ReadWriteOnce`; `size` and `storageClass` are
    /// immutable after creation in v1 — volume expansion is not yet supported.
    pub persistence: Option<Vec<PersistenceInput>>,

    /// The placement group to run in, `shared-pool` included: id
    /// from `GET .../placement-groups?product=ContainerApp`. Absent takes the
    /// defaults, resolved by the platform when the app is created and never
    /// written into the app. A group that does not exist or that the
    /// organization may not use is refused with 422
    /// `PLACEMENT_GROUP_NOT_USABLE`; a volume that would land on storage not
    /// serving the group with 422 `STORAGE_NOT_SERVING`.
    pub placement_group: Option<Option<String>>,

    /// **Deprecated — use `ports`.** With `ports` omitted, it becomes the
    /// app's single `http` port; it is never stored on the app itself.
    pub port: Option<Option<i32>>,

    /// Port forwarding: `true` lets principals holding
    /// `container_app:port_forward` on this app open tunnels to its TCP ports
    /// with `hfctl port-forward app/<slug> <port>`. Omit, or `false`, to keep
    /// it off. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the
    /// platform administrator keeps the `container_apps_port_forward` rule off.
    pub port_forward: Option<Option<bool>>,

    /// Ports the container listens on. When present this replaces `port`.
    /// Omitted along with `port`, or empty, the app listens on no port, which
    /// no other application or internet visitor can reach; an empty array is
    /// refused beside `port`, and either is refused with a health check that
    /// has no port to probe.
    /// Only the primary port gets a public route; the others are reachable
    /// in-cluster through the app's Service.
    pub ports: Option<Option<Vec<ContainerAppPortInput>>>,

    pub replicas: Option<i32>,

    pub resource_mode: Option<Option<ResourceMode>>,

    pub resource_tier: Option<Option<ResourceTier>>,

    pub secret_refs: Option<Vec<SecretRefInput>>,

    /// The app's identifier, unique in its environment, used in its URL and
    /// Kubernetes resource names; it cannot change later. Lowercase letters,
    /// digits and single hyphens, not starting or ending with a hyphen, at most
    /// 49 characters. Derived from `name` when omitted, so a `name` that is
    /// already a valid slug is used as is.
    pub slug: Option<Option<String>>,

    /// Tags shown on the app, under the platform tag rule: at most 20, none
    /// blank, each at most 64 bytes, none reserved for the platform.
    pub tags: Option<Vec<String>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateContainerAppCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(enabled: bool, name: impl Into<String>) -> Self {
        Self {
            alert_on_sync_failure: None,
            args: None,
            autoscaling: None,
            bucket_refs: None,
            command: None,
            cron_job: None,
            custom_domains: None,
            custom_resources: None,
            description: None,
            egress: None,
            enabled,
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
            name: name.into(),
            network: None,
            persistence: None,
            placement_group: None,
            port: None,
            port_forward: None,
            ports: None,
            replicas: None,
            resource_mode: None,
            resource_tier: None,
            secret_refs: None,
            slug: None,
            tags: None,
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
        self.args = Some(args.into());
        self
    }

    /// Sets `autoscaling`.
    #[must_use]
    pub fn autoscaling(mut self, autoscaling: impl Into<AutoscalingSpec>) -> Self {
        self.autoscaling = Some(Some(autoscaling.into()));
        self
    }

    /// Sends `autoscaling` as `null`, clearing it.
    #[must_use]
    pub fn clear_autoscaling(mut self) -> Self {
        self.autoscaling = Some(None);
        self
    }

    /// Sets `bucket_refs`.
    #[must_use]
    pub fn bucket_refs(mut self, bucket_refs: impl Into<Vec<BucketRefInput>>) -> Self {
        self.bucket_refs = Some(bucket_refs.into());
        self
    }

    /// Sets `command`.
    #[must_use]
    pub fn command(mut self, command: impl Into<Vec<String>>) -> Self {
        self.command = Some(command.into());
        self
    }

    /// Sets `cron_job`.
    #[must_use]
    pub fn cron_job(mut self, cron_job: impl Into<CronJobInput>) -> Self {
        self.cron_job = Some(Some(cron_job.into()));
        self
    }

    /// Sends `cron_job` as `null`, clearing it.
    #[must_use]
    pub fn clear_cron_job(mut self) -> Self {
        self.cron_job = Some(None);
        self
    }

    /// Sets `custom_domains`.
    #[must_use]
    pub fn custom_domains(mut self, custom_domains: impl Into<Vec<CustomDomainInput>>) -> Self {
        self.custom_domains = Some(custom_domains.into());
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

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `env`.
    #[must_use]
    pub fn env(mut self, env: impl Into<Vec<EnvVarInput>>) -> Self {
        self.env = Some(env.into());
        self
    }

    /// Sets `expose_to_internet`.
    #[must_use]
    pub fn expose_to_internet(mut self, expose_to_internet: impl Into<bool>) -> Self {
        self.expose_to_internet = Some(expose_to_internet.into());
        self
    }

    /// Sets `file_mounts`.
    #[must_use]
    pub fn file_mounts(mut self, file_mounts: impl Into<Vec<FileMountInput>>) -> Self {
        self.file_mounts = Some(file_mounts.into());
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
        self.image_pull_secrets = Some(image_pull_secrets.into());
        self
    }

    /// Sets `image_repository`.
    #[must_use]
    pub fn image_repository(mut self, image_repository: impl Into<String>) -> Self {
        self.image_repository = Some(image_repository.into());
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
        self.image_tag = Some(image_tag.into());
        self
    }

    /// Sets `init_containers`.
    #[must_use]
    pub fn init_containers(mut self, init_containers: impl Into<Vec<InitContainerInput>>) -> Self {
        self.init_containers = Some(init_containers.into());
        self
    }

    /// Sets `metrics`.
    #[must_use]
    pub fn metrics(mut self, metrics: impl Into<ContainerAppMetrics>) -> Self {
        self.metrics = Some(Some(metrics.into()));
        self
    }

    /// Sends `metrics` as `null`, clearing it.
    #[must_use]
    pub fn clear_metrics(mut self) -> Self {
        self.metrics = Some(None);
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
        self.persistence = Some(persistence.into());
        self
    }

    /// Sets `placement_group`.
    #[must_use]
    pub fn placement_group(mut self, placement_group: impl Into<String>) -> Self {
        self.placement_group = Some(Some(placement_group.into()));
        self
    }

    /// Sends `placement_group` as `null`, clearing it.
    #[must_use]
    pub fn clear_placement_group(mut self) -> Self {
        self.placement_group = Some(None);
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
        self.replicas = Some(replicas.into());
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

    /// Sets `secret_refs`.
    #[must_use]
    pub fn secret_refs(mut self, secret_refs: impl Into<Vec<SecretRefInput>>) -> Self {
        self.secret_refs = Some(secret_refs.into());
        self
    }

    /// Sets `slug`.
    #[must_use]
    pub fn slug(mut self, slug: impl Into<String>) -> Self {
        self.slug = Some(Some(slug.into()));
        self
    }

    /// Sends `slug` as `null`, clearing it.
    #[must_use]
    pub fn clear_slug(mut self) -> Self {
        self.slug = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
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

impl crate::models::codec::Decode for CreateContainerAppCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("alert_on_sync_failure")?;
        let field_1 = fields.optional("args")?;
        let field_2 = fields.nullable("autoscaling")?;
        let field_3 = fields.optional("bucket_refs")?;
        let field_4 = fields.optional("command")?;
        let field_5 = fields.nullable("cron_job")?;
        let field_6 = fields.optional("custom_domains")?;
        let field_7 = fields.nullable("custom_resources")?;
        let field_8 = fields.nullable("description")?;
        let field_9 = fields.nullable("egress")?;
        let field_10 = fields.required("enabled")?;
        let field_11 = fields.optional("env")?;
        let field_12 = fields.optional("expose_to_internet")?;
        let field_13 = fields.optional("file_mounts")?;
        let field_14 = fields.nullable("health_check_path")?;
        let field_15 = fields.nullable("health_check_port")?;
        let field_16 = fields.nullable("image_digest")?;
        let field_17 = fields.optional("image_pull_secrets")?;
        let field_18 = fields.optional("image_repository")?;
        let field_19 = fields.nullable("image_source")?;
        let field_20 = fields.optional("image_tag")?;
        let field_21 = fields.optional("init_containers")?;
        let field_22 = fields.nullable("metrics")?;
        let field_23 = fields.required("name")?;
        let field_24 = fields.nullable("network")?;
        let field_25 = fields.optional("persistence")?;
        let field_26 = fields.nullable("placement_group")?;
        let field_27 = fields.nullable("port")?;
        let field_28 = fields.nullable("port_forward")?;
        let field_29 = fields.nullable("ports")?;
        let field_30 = fields.optional("replicas")?;
        let field_31 = fields.nullable("resource_mode")?;
        let field_32 = fields.nullable("resource_tier")?;
        let field_33 = fields.optional("secret_refs")?;
        let field_34 = fields.nullable("slug")?;
        let field_35 = fields.optional("tags")?;
        let field_36 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            alert_on_sync_failure: field_0,
            args: field_1,
            autoscaling: field_2,
            bucket_refs: field_3,
            command: field_4,
            cron_job: field_5,
            custom_domains: field_6,
            custom_resources: field_7,
            description: field_8,
            egress: field_9,
            enabled: field_10,
            env: field_11,
            expose_to_internet: field_12,
            file_mounts: field_13,
            health_check_path: field_14,
            health_check_port: field_15,
            image_digest: field_16,
            image_pull_secrets: field_17,
            image_repository: field_18,
            image_source: field_19,
            image_tag: field_20,
            init_containers: field_21,
            metrics: field_22,
            name: field_23,
            network: field_24,
            persistence: field_25,
            placement_group: field_26,
            port: field_27,
            port_forward: field_28,
            ports: field_29,
            replicas: field_30,
            resource_mode: field_31,
            resource_tier: field_32,
            secret_refs: field_33,
            slug: field_34,
            tags: field_35,
            volume_backup: field_36,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateContainerAppCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "alert_on_sync_failure", &self.alert_on_sync_failure)?;
        crate::models::codec::put_some(out, "args", &self.args)?;
        crate::models::codec::put_some(out, "autoscaling", &self.autoscaling)?;
        crate::models::codec::put_some(out, "bucket_refs", &self.bucket_refs)?;
        crate::models::codec::put_some(out, "command", &self.command)?;
        crate::models::codec::put_some(out, "cron_job", &self.cron_job)?;
        crate::models::codec::put_some(out, "custom_domains", &self.custom_domains)?;
        crate::models::codec::put_some(out, "custom_resources", &self.custom_resources)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        out.put("enabled", &self.enabled)?;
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
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "network", &self.network)?;
        crate::models::codec::put_some(out, "persistence", &self.persistence)?;
        crate::models::codec::put_some(out, "placement_group", &self.placement_group)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "ports", &self.ports)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::put_some(out, "resource_mode", &self.resource_mode)?;
        crate::models::codec::put_some(out, "resource_tier", &self.resource_tier)?;
        crate::models::codec::put_some(out, "secret_refs", &self.secret_refs)?;
        crate::models::codec::put_some(out, "slug", &self.slug)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateContainerAppCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateContainerAppCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
