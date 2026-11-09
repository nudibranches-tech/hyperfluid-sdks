// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How a VM uses an image.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VmImageKind {
    Disk,
    Installer,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VmImageKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Disk => "disk",
            Self::Installer => "installer",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VmImageKind {
    fn from(value: &str) -> Self {
        match value {
            "disk" => Self::Disk,
            "installer" => Self::Installer,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VmImageKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VmImageKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VmImageKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VmImageKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VmImageKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VmImageKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
