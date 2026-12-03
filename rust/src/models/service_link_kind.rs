// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The kind of a service participating in a link. Constrained to the kinds the
/// ServiceLink controller knows how to resolve into a pod selector + port.
///
/// Object storage (shared Ceph/RGW) and the Hyperfluid platform control plane
/// are deliberately NOT link kinds: both are effectively always-reachable
/// (object storage is internet-exposed; the platform is a hard runtime
/// dependency), so their egress lives unconditionally in every workload's
/// baseline policy rather than being declared per-link (ADR-0021 §6–§7).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ServiceLinkKind {
    /// An Airflow environment's task and selected component pods — **consumer
    /// only**. The Airflow controller owns their egress policy; a ServiceLink
    /// contributes only the target's ingress allow.
    Airflow,
    /// A CaaS workload — consumer or target (target port comes from the
    /// target ContainerApp's `spec.network.port`).
    ContainerApp,
    /// A managed Valkey/Redis cache (`:6379`).
    HfKeyValueCache,
    /// A managed RabbitMQ broker (`:5672`, AMQP), ADR-0055.
    HfRabbitMq,
    /// A managed PostgreSQL database (`:5432`).
    ManagedPostgreSql,
    /// A Trino coordinator for a named DataDock instance (`:8443`, HTTPS).
    Trino,
    /// A Strimzi-managed Kafka cluster for a named KafkaHfService instance
    /// (`:9092`, the in-cluster plaintext listener).
    Kafka,
    /// A harbor-scoped Pipeline — **consumer only**. A pipeline initiates
    /// connections (to Trino, ModelServing, object storage, …); nothing ever
    /// connects to a pipeline over the network, so it can never be a link
    /// target. The reconciler rejects a link naming `Pipeline` as its target
    /// with a clear condition (ADR-0021 Rollout §4).
    Pipeline,
    /// A KubeVirt virtual machine (`HfVirtualMachine`) — consumer or target
    /// (ADR-0061). As a target it opens only the ports the VM declares in
    /// `spec.network.ports`, named by `targetPortNames` or `targetPorts`; the
    /// link never opens a port the VM does not currently declare.
    HfVirtualMachine,
    /// A personal dev workstation — **consumer only** (ADR-0061, decision W).
    /// Nothing ever connects into a workstation over the network, so a link
    /// naming one as its target is refused by the CRD schema and by the
    /// reconciler.
    DevWorkstation,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ServiceLinkKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Airflow => "Airflow",
            Self::ContainerApp => "ContainerApp",
            Self::HfKeyValueCache => "HfKeyValueCache",
            Self::HfRabbitMq => "HfRabbitMq",
            Self::ManagedPostgreSql => "ManagedPostgreSQL",
            Self::Trino => "Trino",
            Self::Kafka => "Kafka",
            Self::Pipeline => "Pipeline",
            Self::HfVirtualMachine => "HfVirtualMachine",
            Self::DevWorkstation => "DevWorkstation",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ServiceLinkKind {
    fn from(value: &str) -> Self {
        match value {
            "Airflow" => Self::Airflow,
            "ContainerApp" => Self::ContainerApp,
            "HfKeyValueCache" => Self::HfKeyValueCache,
            "HfRabbitMq" => Self::HfRabbitMq,
            "ManagedPostgreSQL" => Self::ManagedPostgreSql,
            "Trino" => Self::Trino,
            "Kafka" => Self::Kafka,
            "Pipeline" => Self::Pipeline,
            "HfVirtualMachine" => Self::HfVirtualMachine,
            "DevWorkstation" => Self::DevWorkstation,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ServiceLinkKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ServiceLinkKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ServiceLinkKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ServiceLinkKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ServiceLinkKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ServiceLinkKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
