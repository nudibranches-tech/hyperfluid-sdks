// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The kind of traffic an edge carries, computed on the nodes the caller sees,
/// so it never reveals what a hidden end is. Clients decode it tolerantly.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EdgeClass {
    BetweenApps,
    PublicEntry,
    InternetEgress,
    Platform,
    Restricted,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EdgeClass {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::BetweenApps => "between_apps",
            Self::PublicEntry => "public_entry",
            Self::InternetEgress => "internet_egress",
            Self::Platform => "platform",
            Self::Restricted => "restricted",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EdgeClass {
    fn from(value: &str) -> Self {
        match value {
            "between_apps" => Self::BetweenApps,
            "public_entry" => Self::PublicEntry,
            "internet_egress" => Self::InternetEgress,
            "platform" => Self::Platform,
            "restricted" => Self::Restricted,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EdgeClass {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EdgeClass {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EdgeClass {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EdgeClass {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EdgeClass {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EdgeClass {
    fn encode(&self) -> String {
        self.to_string()
    }
}
