// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a matching rule does, from the mildest to the most disruptive.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CveAction {
    Alert,
    BlockDeploy,
    CutEgress,
    CutIngress,
    Isolate,
    Stop,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CveAction {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Alert => "alert",
            Self::BlockDeploy => "block_deploy",
            Self::CutEgress => "cut_egress",
            Self::CutIngress => "cut_ingress",
            Self::Isolate => "isolate",
            Self::Stop => "stop",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CveAction {
    fn from(value: &str) -> Self {
        match value {
            "alert" => Self::Alert,
            "block_deploy" => Self::BlockDeploy,
            "cut_egress" => Self::CutEgress,
            "cut_ingress" => Self::CutIngress,
            "isolate" => Self::Isolate,
            "stop" => Self::Stop,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CveAction {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CveAction {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CveAction {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CveAction {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CveAction {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CveAction {
    fn encode(&self) -> String {
        self.to_string()
    }
}
