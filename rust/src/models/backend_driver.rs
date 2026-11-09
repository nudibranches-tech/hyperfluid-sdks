// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BackendDriver {
    CephRgw,
    S3,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BackendDriver {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::CephRgw => "cephRgw",
            Self::S3 => "s3",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BackendDriver {
    fn from(value: &str) -> Self {
        match value {
            "cephRgw" => Self::CephRgw,
            "s3" => Self::S3,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BackendDriver {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BackendDriver {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BackendDriver {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BackendDriver {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BackendDriver {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BackendDriver {
    fn encode(&self) -> String {
        self.to_string()
    }
}
