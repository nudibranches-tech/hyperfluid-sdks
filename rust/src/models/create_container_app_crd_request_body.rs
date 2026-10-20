// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    autoscaling_spec::AutoscalingSpec, container_app_metrics::ContainerAppMetrics,
    container_app_port_input::ContainerAppPortInput, custom_domain_input::CustomDomainInput,
    custom_resource_input::CustomResourceInput, env_var_input::EnvVarInput,
    file_mount_input::FileMountInput, image_source::ImageSource,
    init_container_input::InitContainerInput, persistence_input::PersistenceInput,
    resource_mode::ResourceMode, resource_tier::ResourceTier, secret_ref_input::SecretRefInput,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateContainerAppCrdRequestBody {
    /// With `image_source`: whether to create the default "Git sync failed"
    /// alert rule. Absent means yes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub alert_on_sync_failure: Option<bool>,

    /// Arguments passed to the main container's entrypoint. Empty (or omitted)
    /// keeps the image's CMD.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub args: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub autoscaling: Option<AutoscalingSpec>,

    /// Entrypoint of the main container. Empty (or omitted) keeps the image's
    /// ENTRYPOINT.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub command: Option<Vec<String>>,

    /// Bring-your-own custom domains. Each FQDN's apex must have a `Verified`
    /// `DomainVerification` for the operator to provision a route + cert; otherwise
    /// the per-domain status sits in `PendingVerification` until the user completes
    /// ownership verification.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub custom_domains: Option<Vec<CustomDomainInput>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub custom_resources: Option<CustomResourceInput>,

    /// Free-text description, at most 1000 characters. A blank value is the
    /// same as leaving it out.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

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

    /// Required unless `image_source` is set, and refused with it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_repository: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_source: Option<ImageSource>,

    /// Required unless `image_source` is set, and refused with it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_tag: Option<String>,

    /// Init containers, run to completion (in order) before the main
    /// container starts. Each inherits the app's resolved env and persistent
    /// volumes by default. Capped at 4 entries.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub init_containers: Option<Vec<InitContainerInput>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub metrics: Option<ContainerAppMetrics>,

    /// Display name shown in the console, at most 255 characters. Several apps
    /// may share one; only `slug` is unique.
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

    /// The app's identifier, unique in its environment, used in its URL and
    /// Kubernetes resource names; it cannot change later. Lowercase letters,
    /// digits and single hyphens, not starting or ending with a hyphen, at most
    /// 49 characters. Derived from `name` when omitted, so a `name` that is
    /// already a valid slug is used as is.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub slug: Option<String>,

    /// Tags shown on the app: at most 20, none blank, each at most 64 characters.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
            command: None,
            custom_domains: None,
            custom_resources: None,
            description: None,
            enabled,
            env: None,
            expose_to_internet: None,
            file_mounts: None,
            health_check_path: None,
            health_check_port: None,
            image_pull_secrets: None,
            image_repository: None,
            image_source: None,
            image_tag: None,
            init_containers: None,
            metrics: None,
            name: name.into(),
            persistence: None,
            port: None,
            ports: None,
            replicas: None,
            resource_mode: None,
            resource_tier: None,
            secret_refs: None,
            slug: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `alert_on_sync_failure`.
    #[must_use]
    pub fn alert_on_sync_failure(mut self, alert_on_sync_failure: impl Into<bool>) -> Self {
        self.alert_on_sync_failure = Some(alert_on_sync_failure.into());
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
        self.autoscaling = Some(autoscaling.into());
        self
    }

    /// Sets `command`.
    #[must_use]
    pub fn command(mut self, command: impl Into<Vec<String>>) -> Self {
        self.command = Some(command.into());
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
        self.custom_resources = Some(custom_resources.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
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
        self.health_check_path = Some(health_check_path.into());
        self
    }

    /// Sets `health_check_port`.
    #[must_use]
    pub fn health_check_port(mut self, health_check_port: impl Into<i32>) -> Self {
        self.health_check_port = Some(health_check_port.into());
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
        self.image_source = Some(image_source.into());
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
        self.metrics = Some(metrics.into());
        self
    }

    /// Sets `persistence`.
    #[must_use]
    pub fn persistence(mut self, persistence: impl Into<Vec<PersistenceInput>>) -> Self {
        self.persistence = Some(persistence.into());
        self
    }

    /// Sets `port`.
    #[must_use]
    pub fn port(mut self, port: impl Into<i32>) -> Self {
        self.port = Some(port.into());
        self
    }

    /// Sets `ports`.
    #[must_use]
    pub fn ports(mut self, ports: impl Into<Vec<ContainerAppPortInput>>) -> Self {
        self.ports = Some(ports.into());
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
        self.resource_mode = Some(resource_mode.into());
        self
    }

    /// Sets `resource_tier`.
    #[must_use]
    pub fn resource_tier(mut self, resource_tier: impl Into<ResourceTier>) -> Self {
        self.resource_tier = Some(resource_tier.into());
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
        self.slug = Some(slug.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}
