// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Compute engine backing the dock. v1 ships `Slurm` only; the enum is the
/// extension point for a future engine, mirroring the CRD's `ComputeEngine`.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ComputeEngineInput {
    Slurm,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ComputeEngineInput {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Slurm => "slurm",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ComputeEngineInput {
    fn from(value: &str) -> Self {
        match value {
            "slurm" => Self::Slurm,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ComputeEngineInput {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ComputeEngineInput {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ComputeEngineInput {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ComputeEngineInput {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ComputeEngineInput {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ComputeEngineInput {
    fn encode(&self) -> String {
        self.to_string()
    }
}
