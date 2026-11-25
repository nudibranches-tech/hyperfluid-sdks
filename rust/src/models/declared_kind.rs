// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum DeclaredKind {
    ServiceLink,
    PublicEndpoint,
    InternetEgress,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl DeclaredKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ServiceLink => "service_link",
            Self::PublicEndpoint => "public_endpoint",
            Self::InternetEgress => "internet_egress",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for DeclaredKind {
    fn from(value: &str) -> Self {
        match value {
            "service_link" => Self::ServiceLink,
            "public_endpoint" => Self::PublicEndpoint,
            "internet_egress" => Self::InternetEgress,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for DeclaredKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for DeclaredKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for DeclaredKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for DeclaredKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for DeclaredKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for DeclaredKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
