// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A kind of resource that carries tags. `HFBucket` (S3 key/value tags in its
/// spec) and app templates (catalog categories) are deliberately not here.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TaggedKind {
    ContainerApp,
    ManagedPostgresql,
    KvCache,
    Rabbitmq,
    VirtualMachine,
    Airflow,
    Nextflow,
    AppInstance,
    ComputeDock,
    BackupTarget,
    SavedQuery,
    Secret,
    ManagedPostgresqlUser,
    VirtualMachineUser,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TaggedKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ContainerApp => "container_app",
            Self::ManagedPostgresql => "managed_postgresql",
            Self::KvCache => "kv_cache",
            Self::Rabbitmq => "rabbitmq",
            Self::VirtualMachine => "virtual_machine",
            Self::Airflow => "airflow",
            Self::Nextflow => "nextflow",
            Self::AppInstance => "app_instance",
            Self::ComputeDock => "compute_dock",
            Self::BackupTarget => "backup_target",
            Self::SavedQuery => "saved_query",
            Self::Secret => "secret",
            Self::ManagedPostgresqlUser => "managed_postgresql_user",
            Self::VirtualMachineUser => "virtual_machine_user",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TaggedKind {
    fn from(value: &str) -> Self {
        match value {
            "container_app" => Self::ContainerApp,
            "managed_postgresql" => Self::ManagedPostgresql,
            "kv_cache" => Self::KvCache,
            "rabbitmq" => Self::Rabbitmq,
            "virtual_machine" => Self::VirtualMachine,
            "airflow" => Self::Airflow,
            "nextflow" => Self::Nextflow,
            "app_instance" => Self::AppInstance,
            "compute_dock" => Self::ComputeDock,
            "backup_target" => Self::BackupTarget,
            "saved_query" => Self::SavedQuery,
            "secret" => Self::Secret,
            "managed_postgresql_user" => Self::ManagedPostgresqlUser,
            "virtual_machine_user" => Self::VirtualMachineUser,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TaggedKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TaggedKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TaggedKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TaggedKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TaggedKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TaggedKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
