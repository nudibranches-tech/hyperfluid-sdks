// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InventoryKind {
    ContainerApp,
    ManagedPostgresql,
    Kafka,
    KvCache,
    Rabbitmq,
    VirtualMachine,
    Volume,
    Airflow,
    Nextflow,
    AppInstance,
    ComputeDock,
    BackupTarget,
    SqlEngine,
    Catalog,
    RegistryProject,
    Pipeline,
    ScheduledQuery,
    Dashboard,
    AiAgent,
    DevWorkstation,
    CodeSession,
    ModelServing,
    HfBucket,
    VolumeBackupSchedule,
    GithubRunner,
    ForgejoRunner,
    UserPool,
    FlinkDeployment,
    StreamConnector,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InventoryKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ContainerApp => "container_app",
            Self::ManagedPostgresql => "managed_postgresql",
            Self::Kafka => "kafka",
            Self::KvCache => "kv_cache",
            Self::Rabbitmq => "rabbitmq",
            Self::VirtualMachine => "virtual_machine",
            Self::Volume => "volume",
            Self::Airflow => "airflow",
            Self::Nextflow => "nextflow",
            Self::AppInstance => "app_instance",
            Self::ComputeDock => "compute_dock",
            Self::BackupTarget => "backup_target",
            Self::SqlEngine => "sql_engine",
            Self::Catalog => "catalog",
            Self::RegistryProject => "registry_project",
            Self::Pipeline => "pipeline",
            Self::ScheduledQuery => "scheduled_query",
            Self::Dashboard => "dashboard",
            Self::AiAgent => "ai_agent",
            Self::DevWorkstation => "dev_workstation",
            Self::CodeSession => "code_session",
            Self::ModelServing => "model_serving",
            Self::HfBucket => "hf_bucket",
            Self::VolumeBackupSchedule => "volume_backup_schedule",
            Self::GithubRunner => "github_runner",
            Self::ForgejoRunner => "forgejo_runner",
            Self::UserPool => "user_pool",
            Self::FlinkDeployment => "flink_deployment",
            Self::StreamConnector => "stream_connector",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InventoryKind {
    fn from(value: &str) -> Self {
        match value {
            "container_app" => Self::ContainerApp,
            "managed_postgresql" => Self::ManagedPostgresql,
            "kafka" => Self::Kafka,
            "kv_cache" => Self::KvCache,
            "rabbitmq" => Self::Rabbitmq,
            "virtual_machine" => Self::VirtualMachine,
            "volume" => Self::Volume,
            "airflow" => Self::Airflow,
            "nextflow" => Self::Nextflow,
            "app_instance" => Self::AppInstance,
            "compute_dock" => Self::ComputeDock,
            "backup_target" => Self::BackupTarget,
            "sql_engine" => Self::SqlEngine,
            "catalog" => Self::Catalog,
            "registry_project" => Self::RegistryProject,
            "pipeline" => Self::Pipeline,
            "scheduled_query" => Self::ScheduledQuery,
            "dashboard" => Self::Dashboard,
            "ai_agent" => Self::AiAgent,
            "dev_workstation" => Self::DevWorkstation,
            "code_session" => Self::CodeSession,
            "model_serving" => Self::ModelServing,
            "hf_bucket" => Self::HfBucket,
            "volume_backup_schedule" => Self::VolumeBackupSchedule,
            "github_runner" => Self::GithubRunner,
            "forgejo_runner" => Self::ForgejoRunner,
            "user_pool" => Self::UserPool,
            "flink_deployment" => Self::FlinkDeployment,
            "stream_connector" => Self::StreamConnector,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InventoryKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InventoryKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InventoryKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InventoryKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InventoryKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InventoryKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
