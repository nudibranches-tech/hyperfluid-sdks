// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Bifrost protocol path (ADR-0022 event contract `protocol` field).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BifrostProtocol {
    Pgwire,
    Sql,
    Graphql,
    Openapi,
    Vector,
    Fts,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BifrostProtocol {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Pgwire => "pgwire",
            Self::Sql => "sql",
            Self::Graphql => "graphql",
            Self::Openapi => "openapi",
            Self::Vector => "vector",
            Self::Fts => "fts",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BifrostProtocol {
    fn from(value: &str) -> Self {
        match value {
            "pgwire" => Self::Pgwire,
            "sql" => Self::Sql,
            "graphql" => Self::Graphql,
            "openapi" => Self::Openapi,
            "vector" => Self::Vector,
            "fts" => Self::Fts,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BifrostProtocol {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BifrostProtocol {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BifrostProtocol {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BifrostProtocol {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BifrostProtocol {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BifrostProtocol {
    fn encode(&self) -> String {
        self.to_string()
    }
}
