// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum QuotaResourceType {
    Harbor,
    DataDock,
    Pipeline,
    ModelServing,
    User,
    ApiKey,
    ServiceAccount,
    KafkaService,
    NextflowEnvironment,
    VirtualMachine,
    KafkaClient,
    StreamConnector,
    KafkaReplication,
    FlinkDeployment,
    KafkaGatewayPort,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl QuotaResourceType {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Harbor => "harbor",
            Self::DataDock => "data_dock",
            Self::Pipeline => "pipeline",
            Self::ModelServing => "model_serving",
            Self::User => "user",
            Self::ApiKey => "api_key",
            Self::ServiceAccount => "service_account",
            Self::KafkaService => "kafka_service",
            Self::NextflowEnvironment => "nextflow_environment",
            Self::VirtualMachine => "virtual_machine",
            Self::KafkaClient => "kafka_client",
            Self::StreamConnector => "stream_connector",
            Self::KafkaReplication => "kafka_replication",
            Self::FlinkDeployment => "flink_deployment",
            Self::KafkaGatewayPort => "kafka_gateway_port",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for QuotaResourceType {
    fn from(value: &str) -> Self {
        match value {
            "harbor" => Self::Harbor,
            "data_dock" => Self::DataDock,
            "pipeline" => Self::Pipeline,
            "model_serving" => Self::ModelServing,
            "user" => Self::User,
            "api_key" => Self::ApiKey,
            "service_account" => Self::ServiceAccount,
            "kafka_service" => Self::KafkaService,
            "nextflow_environment" => Self::NextflowEnvironment,
            "virtual_machine" => Self::VirtualMachine,
            "kafka_client" => Self::KafkaClient,
            "stream_connector" => Self::StreamConnector,
            "kafka_replication" => Self::KafkaReplication,
            "flink_deployment" => Self::FlinkDeployment,
            "kafka_gateway_port" => Self::KafkaGatewayPort,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for QuotaResourceType {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for QuotaResourceType {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for QuotaResourceType {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for QuotaResourceType {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for QuotaResourceType {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for QuotaResourceType {
    fn encode(&self) -> String {
        self.to_string()
    }
}
