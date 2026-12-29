// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Permission level granted to the user on the target database.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PermissionLevel {
    Viewer,
    Editor,
    Writer,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PermissionLevel {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Viewer => "viewer",
            Self::Editor => "editor",
            Self::Writer => "writer",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PermissionLevel {
    fn from(value: &str) -> Self {
        match value {
            "viewer" => Self::Viewer,
            "editor" => Self::Editor,
            "writer" => Self::Writer,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PermissionLevel {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PermissionLevel {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PermissionLevel {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PermissionLevel {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PermissionLevel {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PermissionLevel {
    fn encode(&self) -> String {
        self.to_string()
    }
}
