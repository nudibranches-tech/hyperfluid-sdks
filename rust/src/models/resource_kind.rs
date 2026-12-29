// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which monitoring target family a rule watches. One variant per
/// `MonitoringTarget`, because that is what decides how `resource_ref` is
/// resolved into a live target at evaluation time.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ResourceKind {
    Postgres,
    Model,
    ContainerApp,
    Trino,
    Kafka,
    HfKeyValueCache,
    HfRabbitmq,
    DevWorkstation,
    GithubRunnerPool,
    ScheduledQuery,
    StreamConnector,
    FlinkDeployment,
    KafkaReplication,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ResourceKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Postgres => "postgres",
            Self::Model => "model",
            Self::ContainerApp => "container_app",
            Self::Trino => "trino",
            Self::Kafka => "kafka",
            Self::HfKeyValueCache => "hf_key_value_cache",
            Self::HfRabbitmq => "hf_rabbitmq",
            Self::DevWorkstation => "dev_workstation",
            Self::GithubRunnerPool => "github_runner_pool",
            Self::ScheduledQuery => "scheduled_query",
            Self::StreamConnector => "stream_connector",
            Self::FlinkDeployment => "flink_deployment",
            Self::KafkaReplication => "kafka_replication",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ResourceKind {
    fn from(value: &str) -> Self {
        match value {
            "postgres" => Self::Postgres,
            "model" => Self::Model,
            "container_app" => Self::ContainerApp,
            "trino" => Self::Trino,
            "kafka" => Self::Kafka,
            "hf_key_value_cache" => Self::HfKeyValueCache,
            "hf_rabbitmq" => Self::HfRabbitmq,
            "dev_workstation" => Self::DevWorkstation,
            "github_runner_pool" => Self::GithubRunnerPool,
            "scheduled_query" => Self::ScheduledQuery,
            "stream_connector" => Self::StreamConnector,
            "flink_deployment" => Self::FlinkDeployment,
            "kafka_replication" => Self::KafkaReplication,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ResourceKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ResourceKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ResourceKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ResourceKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ResourceKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ResourceKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
