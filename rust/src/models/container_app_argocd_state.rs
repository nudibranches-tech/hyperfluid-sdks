// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ContainerAppArgocdState {
    NotTracked,
    Tracked,
    Unresolved,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ContainerAppArgocdState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotTracked => "not_tracked",
            Self::Tracked => "tracked",
            Self::Unresolved => "unresolved",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ContainerAppArgocdState {
    fn from(value: &str) -> Self {
        match value {
            "not_tracked" => Self::NotTracked,
            "tracked" => Self::Tracked,
            "unresolved" => Self::Unresolved,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ContainerAppArgocdState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ContainerAppArgocdState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ContainerAppArgocdState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ContainerAppArgocdState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ContainerAppArgocdState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ContainerAppArgocdState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
