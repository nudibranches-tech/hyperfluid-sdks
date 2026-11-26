// this file is @generated
use super::{
    auto_suspend_input::AutoSuspendInput, compute_engine_input::ComputeEngineInput,
    partition_input::PartitionInput, volume_backup_input::VolumeBackupInput,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateComputeDockCrdRequestBody {
    /// Whether to run `slurmdbd` accounting (`sacct` history). Off by default,
    /// and only honoured on a cluster whose operator is configured with an
    /// accounting database (ADR-0040).
    pub accounting_enabled: Option<bool>,

    pub auto_suspend: Option<Option<AutoSuspendInput>>,

    /// Optional description (DB-only, not stored in the CRD).
    pub description: Option<Option<String>>,

    /// When false, the operator suspends the cluster. Defaults to true.
    pub enabled: Option<bool>,

    pub engine: Option<ComputeEngineInput>,

    /// Shared `/home` volume size (K8s `Quantity`, e.g. `"20Gi"`).
    pub home_size: Option<String>,

    /// RWX StorageClass for `/home`. Falls back to the operator default.
    /// Under the `Enforced` volume catalogue the class must belong to a
    /// backend granted to the environment (else 422); prefer `volume_backend`.
    /// Mutually exclusive with `volume_backend`.
    pub home_storage_class: Option<Option<String>>,

    /// Whether to run an SSH login node. Defaults to true.
    pub login_enabled: Option<bool>,

    /// Number of load-balanced login replicas.
    pub login_replicas: Option<i32>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot
    /// start or end with a hyphen.
    pub name: String,

    /// Let jobs run inside their own OCI image via Pyxis/enroot
    /// (`srun --container-image=...`). Off by default (ADR-0041).
    pub oci_jobs: Option<bool>,

    /// Compute partitions. At least one is required.
    pub partitions: Vec<PartitionInput>,

    /// Whether to run `slurmrestd` (REST submission). Defaults to true.
    pub rest_api_enabled: Option<bool>,

    /// Number of `slurmrestd` replicas.
    pub rest_api_replicas: Option<i32>,

    /// User-defined tags (DB-only, not stored in the CRD).
    pub tags: Option<Vec<String>>,

    /// Slinky image tag shared by all Slurm components. When omitted the
    /// operator uses its configured default.
    pub version: Option<Option<String>>,

    /// Volume backend (a `VolumeBackend` id, from
    /// `GET /organizations/{id}/volume-backends?product=ComputeDockHome`) for
    /// `/home`, which needs `ReadWriteMany`. Absent, the platform resolves
    /// the default when the dock is reconciled and nothing is stored. Mutually
    /// exclusive with `home_storage_class`; `403` when the backend is not
    /// granted to the environment, `422` when it is not ready or is not
    /// `ReadWriteMany`.
    pub volume_backend: Option<Option<String>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateComputeDockCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, partitions: Vec<PartitionInput>) -> Self {
        Self {
            accounting_enabled: None,
            auto_suspend: None,
            description: None,
            enabled: None,
            engine: None,
            home_size: None,
            home_storage_class: None,
            login_enabled: None,
            login_replicas: None,
            name: name.into(),
            oci_jobs: None,
            partitions,
            rest_api_enabled: None,
            rest_api_replicas: None,
            tags: None,
            version: None,
            volume_backend: None,
            volume_backup: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `accounting_enabled`.
    #[must_use]
    pub fn accounting_enabled(mut self, accounting_enabled: impl Into<bool>) -> Self {
        self.accounting_enabled = Some(accounting_enabled.into());
        self
    }

    /// Sets `auto_suspend`.
    #[must_use]
    pub fn auto_suspend(mut self, auto_suspend: impl Into<AutoSuspendInput>) -> Self {
        self.auto_suspend = Some(Some(auto_suspend.into()));
        self
    }

    /// Sends `auto_suspend` as `null`, clearing it.
    #[must_use]
    pub fn clear_auto_suspend(mut self) -> Self {
        self.auto_suspend = Some(None);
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

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `engine`.
    #[must_use]
    pub fn engine(mut self, engine: impl Into<ComputeEngineInput>) -> Self {
        self.engine = Some(engine.into());
        self
    }

    /// Sets `home_size`.
    #[must_use]
    pub fn home_size(mut self, home_size: impl Into<String>) -> Self {
        self.home_size = Some(home_size.into());
        self
    }

    /// Sets `home_storage_class`.
    #[must_use]
    pub fn home_storage_class(mut self, home_storage_class: impl Into<String>) -> Self {
        self.home_storage_class = Some(Some(home_storage_class.into()));
        self
    }

    /// Sends `home_storage_class` as `null`, clearing it.
    #[must_use]
    pub fn clear_home_storage_class(mut self) -> Self {
        self.home_storage_class = Some(None);
        self
    }

    /// Sets `login_enabled`.
    #[must_use]
    pub fn login_enabled(mut self, login_enabled: impl Into<bool>) -> Self {
        self.login_enabled = Some(login_enabled.into());
        self
    }

    /// Sets `login_replicas`.
    #[must_use]
    pub fn login_replicas(mut self, login_replicas: impl Into<i32>) -> Self {
        self.login_replicas = Some(login_replicas.into());
        self
    }

    /// Sets `oci_jobs`.
    #[must_use]
    pub fn oci_jobs(mut self, oci_jobs: impl Into<bool>) -> Self {
        self.oci_jobs = Some(oci_jobs.into());
        self
    }

    /// Sets `rest_api_enabled`.
    #[must_use]
    pub fn rest_api_enabled(mut self, rest_api_enabled: impl Into<bool>) -> Self {
        self.rest_api_enabled = Some(rest_api_enabled.into());
        self
    }

    /// Sets `rest_api_replicas`.
    #[must_use]
    pub fn rest_api_replicas(mut self, rest_api_replicas: impl Into<i32>) -> Self {
        self.rest_api_replicas = Some(rest_api_replicas.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets `version`.
    #[must_use]
    pub fn version(mut self, version: impl Into<String>) -> Self {
        self.version = Some(Some(version.into()));
        self
    }

    /// Sends `version` as `null`, clearing it.
    #[must_use]
    pub fn clear_version(mut self) -> Self {
        self.version = Some(None);
        self
    }

    /// Sets `volume_backend`.
    #[must_use]
    pub fn volume_backend(mut self, volume_backend: impl Into<String>) -> Self {
        self.volume_backend = Some(Some(volume_backend.into()));
        self
    }

    /// Sends `volume_backend` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backend(mut self) -> Self {
        self.volume_backend = Some(None);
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

impl crate::models::codec::Decode for CreateComputeDockCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("accounting_enabled")?;
        let field_1 = fields.nullable("auto_suspend")?;
        let field_2 = fields.nullable("description")?;
        let field_3 = fields.optional("enabled")?;
        let field_4 = fields.optional("engine")?;
        let field_5 = fields.optional("home_size")?;
        let field_6 = fields.nullable("home_storage_class")?;
        let field_7 = fields.optional("login_enabled")?;
        let field_8 = fields.optional("login_replicas")?;
        let field_9 = fields.required("name")?;
        let field_10 = fields.optional("oci_jobs")?;
        let field_11 = fields.required("partitions")?;
        let field_12 = fields.optional("rest_api_enabled")?;
        let field_13 = fields.optional("rest_api_replicas")?;
        let field_14 = fields.optional("tags")?;
        let field_15 = fields.nullable("version")?;
        let field_16 = fields.nullable("volume_backend")?;
        let field_17 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            accounting_enabled: field_0,
            auto_suspend: field_1,
            description: field_2,
            enabled: field_3,
            engine: field_4,
            home_size: field_5,
            home_storage_class: field_6,
            login_enabled: field_7,
            login_replicas: field_8,
            name: field_9,
            oci_jobs: field_10,
            partitions: field_11,
            rest_api_enabled: field_12,
            rest_api_replicas: field_13,
            tags: field_14,
            version: field_15,
            volume_backend: field_16,
            volume_backup: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateComputeDockCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accounting_enabled", &self.accounting_enabled)?;
        crate::models::codec::put_some(out, "auto_suspend", &self.auto_suspend)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "engine", &self.engine)?;
        crate::models::codec::put_some(out, "home_size", &self.home_size)?;
        crate::models::codec::put_some(out, "home_storage_class", &self.home_storage_class)?;
        crate::models::codec::put_some(out, "login_enabled", &self.login_enabled)?;
        crate::models::codec::put_some(out, "login_replicas", &self.login_replicas)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "oci_jobs", &self.oci_jobs)?;
        out.put("partitions", &self.partitions)?;
        crate::models::codec::put_some(out, "rest_api_enabled", &self.rest_api_enabled)?;
        crate::models::codec::put_some(out, "rest_api_replicas", &self.rest_api_replicas)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::put_some(out, "volume_backend", &self.volume_backend)?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateComputeDockCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateComputeDockCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
