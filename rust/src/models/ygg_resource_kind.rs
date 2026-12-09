// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum YggResourceKind {
    Postgres,
    Bucket,
    Secret,
    Model,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl YggResourceKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Postgres => "postgres",
            Self::Bucket => "bucket",
            Self::Secret => "secret",
            Self::Model => "model",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for YggResourceKind {
    fn from(value: &str) -> Self {
        match value {
            "postgres" => Self::Postgres,
            "bucket" => Self::Bucket,
            "secret" => Self::Secret,
            "model" => Self::Model,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for YggResourceKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for YggResourceKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for YggResourceKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for YggResourceKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for YggResourceKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for YggResourceKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
