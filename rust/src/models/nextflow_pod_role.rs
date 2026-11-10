// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Role of a pod inside a Nextflow environment's task namespace (ADR-0050 §3),
/// the value of the `hyperfluid.nudibranches.tech/nextflow-role` pod label the
/// operator (head, cleanup) and the platform `k8s.pod` config (tasks) stamp.
/// A closed enum mapped to a static label value, so narrowing a Nextflow run's
/// logs to one role adds no user text to the LogsQL filter.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum NextflowPodRole {
    Head,
    Task,
    Cleanup,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl NextflowPodRole {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Head => "head",
            Self::Task => "task",
            Self::Cleanup => "cleanup",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for NextflowPodRole {
    fn from(value: &str) -> Self {
        match value {
            "head" => Self::Head,
            "task" => Self::Task,
            "cleanup" => Self::Cleanup,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for NextflowPodRole {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for NextflowPodRole {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for NextflowPodRole {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for NextflowPodRole {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for NextflowPodRole {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for NextflowPodRole {
    fn encode(&self) -> String {
        self.to_string()
    }
}
