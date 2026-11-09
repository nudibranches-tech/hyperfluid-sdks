// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether an installer VM still has its installation media.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InstallMedia {
    Attached,
    Removed,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InstallMedia {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Attached => "Attached",
            Self::Removed => "Removed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InstallMedia {
    fn from(value: &str) -> Self {
        match value {
            "Attached" => Self::Attached,
            "Removed" => Self::Removed,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InstallMedia {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InstallMedia {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InstallMedia {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InstallMedia {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InstallMedia {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InstallMedia {
    fn encode(&self) -> String {
        self.to_string()
    }
}
