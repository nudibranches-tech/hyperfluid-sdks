// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Sortable columns of the secrets list. A closed vocabulary: the repository
/// maps each variant to a fixed `ORDER BY` fragment, so caller input never
/// reaches the SQL. No `sort` keeps the default order, by name.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SecretSort {
    Name,
    SecretType,
    CreatedBy,
    CreatedAt,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SecretSort {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Name => "name",
            Self::SecretType => "secret_type",
            Self::CreatedBy => "created_by",
            Self::CreatedAt => "created_at",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SecretSort {
    fn from(value: &str) -> Self {
        match value {
            "name" => Self::Name,
            "secret_type" => Self::SecretType,
            "created_by" => Self::CreatedBy,
            "created_at" => Self::CreatedAt,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SecretSort {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SecretSort {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SecretSort {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SecretSort {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SecretSort {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SecretSort {
    fn encode(&self) -> String {
        self.to_string()
    }
}
