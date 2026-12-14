// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of the changes of access made outside a request. No `sort`
/// keeps the default order, newest first.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DirectAccessChangeSort {
    CreatedAt,
    ScopePath,
    Acknowledged,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DirectAccessChangeSort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::CreatedAt => "created_at",
            Self::ScopePath => "scope_path",
            Self::Acknowledged => "acknowledged",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DirectAccessChangeSort {
    fn from(value: &str) -> Self {
        match value {
            "created_at" => Self::CreatedAt,
            "scope_path" => Self::ScopePath,
            "acknowledged" => Self::Acknowledged,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DirectAccessChangeSort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DirectAccessChangeSort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DirectAccessChangeSort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DirectAccessChangeSort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DirectAccessChangeSort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DirectAccessChangeSort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
