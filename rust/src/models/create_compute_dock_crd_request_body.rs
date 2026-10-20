// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    auto_suspend_input::AutoSuspendInput, compute_engine_input::ComputeEngineInput,
    partition_input::PartitionInput,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateComputeDockCrdRequestBody {
    /// Whether to run `slurmdbd` accounting (`sacct` history). Off by default,
    /// and only honoured on a cluster whose operator is configured with an
    /// accounting database (ADR-0040).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub accounting_enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub auto_suspend: Option<AutoSuspendInput>,

    /// Optional description (DB-only, not stored in the CRD).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// When false, the operator suspends the cluster. Defaults to true.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub engine: Option<ComputeEngineInput>,

    /// Shared `/home` volume size (K8s `Quantity`, e.g. `"20Gi"`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub home_size: Option<String>,

    /// RWX StorageClass for `/home`. Falls back to the operator default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub home_storage_class: Option<String>,

    /// Whether to run an SSH login node. Defaults to true.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub login_enabled: Option<bool>,

    /// Number of load-balanced login replicas.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub login_replicas: Option<i32>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot
    /// start or end with a hyphen.
    pub name: String,

    /// Let jobs run inside their own OCI image via Pyxis/enroot
    /// (`srun --container-image=...`). Off by default (ADR-0041).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub oci_jobs: Option<bool>,

    /// Compute partitions. At least one is required.
    pub partitions: Vec<PartitionInput>,

    /// Whether to run `slurmrestd` (REST submission). Defaults to true.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rest_api_enabled: Option<bool>,

    /// Number of `slurmrestd` replicas.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rest_api_replicas: Option<i32>,

    /// User-defined tags (DB-only, not stored in the CRD).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// Slinky image tag shared by all Slurm components. When omitted the
    /// operator uses its configured default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
        self.auto_suspend = Some(auto_suspend.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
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
        self.home_storage_class = Some(home_storage_class.into());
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
        self.version = Some(version.into());
        self
    }
}
