// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether a schema / table was declared via a Hyperfluid CRD
/// (`TrinoSchema`, `TrinoTable`) or materialized ad-hoc through Trino DDL.
///
/// Lives here (domain layer) rather than in the HTTP DTO layer because
/// both domain models and HTTP responses carry this label.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ResourceSource {
    Crd,
    Adhoc,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ResourceSource {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Crd => "crd",
            Self::Adhoc => "adhoc",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ResourceSource {
    fn from(value: &str) -> Self {
        match value {
            "crd" => Self::Crd,
            "adhoc" => Self::Adhoc,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ResourceSource {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ResourceSource {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ResourceSource {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ResourceSource {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ResourceSource {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ResourceSource {
    fn encode(&self) -> String {
        self.to_string()
    }
}
