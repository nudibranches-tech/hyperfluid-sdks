// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The column the resource list can be ordered by. The repository maps each
/// variant to a fixed `ORDER BY` fragment, so caller input never reaches the
/// SQL. No `sort` keeps the default: name, case-insensitively, then kind and id.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ResourceSort {
    Name,
    Kind,
    Status,
    CreatedAt,
    UpdatedAt,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ResourceSort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Name => "name",
            Self::Kind => "kind",
            Self::Status => "status",
            Self::CreatedAt => "created_at",
            Self::UpdatedAt => "updated_at",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ResourceSort {
    fn from(value: &str) -> Self {
        match value {
            "name" => Self::Name,
            "kind" => Self::Kind,
            "status" => Self::Status,
            "created_at" => Self::CreatedAt,
            "updated_at" => Self::UpdatedAt,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ResourceSort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ResourceSort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ResourceSort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ResourceSort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ResourceSort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ResourceSort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
