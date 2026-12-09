// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why no runner took a Build's image job yet, read from the forge's runners (`ForgejoRunner`).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum WaitingKind {
    NoRunner,
    RunnerUnschedulable,
    RunnerOffline,
    Queued,
    Unknown,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl WaitingKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NoRunner => "no_runner",
            Self::RunnerUnschedulable => "runner_unschedulable",
            Self::RunnerOffline => "runner_offline",
            Self::Queued => "queued",
            Self::Unknown => "unknown",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for WaitingKind {
    fn from(value: &str) -> Self {
        match value {
            "no_runner" => Self::NoRunner,
            "runner_unschedulable" => Self::RunnerUnschedulable,
            "runner_offline" => Self::RunnerOffline,
            "queued" => Self::Queued,
            "unknown" => Self::Unknown,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for WaitingKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for WaitingKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for WaitingKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for WaitingKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for WaitingKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for WaitingKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
