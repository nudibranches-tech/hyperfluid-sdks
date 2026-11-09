// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Phase of the ModelServing lifecycle.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ModelServingPhase {
    Pending,
    Provisioning,
    Ready,
    Failed,
    Terminating,
    Disabled,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ModelServingPhase {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pending => "Pending",
            Self::Provisioning => "Provisioning",
            Self::Ready => "Ready",
            Self::Failed => "Failed",
            Self::Terminating => "Terminating",
            Self::Disabled => "Disabled",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ModelServingPhase {
    fn from(value: &str) -> Self {
        match value {
            "Pending" => Self::Pending,
            "Provisioning" => Self::Provisioning,
            "Ready" => Self::Ready,
            "Failed" => Self::Failed,
            "Terminating" => Self::Terminating,
            "Disabled" => Self::Disabled,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ModelServingPhase {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ModelServingPhase {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ModelServingPhase {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ModelServingPhase {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ModelServingPhase {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ModelServingPhase {
    fn encode(&self) -> String {
        self.to_string()
    }
}
