// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where an extension is, as the operator last observed it.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ExtensionPhase {
    Installing,
    Installed,
    Failed,
    Absent,
    Unmanaged,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ExtensionPhase {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Installing => "installing",
            Self::Installed => "installed",
            Self::Failed => "failed",
            Self::Absent => "absent",
            Self::Unmanaged => "unmanaged",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ExtensionPhase {
    fn from(value: &str) -> Self {
        match value {
            "installing" => Self::Installing,
            "installed" => Self::Installed,
            "failed" => Self::Failed,
            "absent" => Self::Absent,
            "unmanaged" => Self::Unmanaged,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ExtensionPhase {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ExtensionPhase {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ExtensionPhase {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ExtensionPhase {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ExtensionPhase {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ExtensionPhase {
    fn encode(&self) -> String {
        self.to_string()
    }
}
