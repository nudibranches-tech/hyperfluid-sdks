// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What chose the group: the workload's own spec, or one of the defaults.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PlacementSource {
    Explicit,
    HarborDefault,
    OrganizationDefault,
    PlatformDefault,
    NoDefault,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PlacementSource {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Explicit => "Explicit",
            Self::HarborDefault => "HarborDefault",
            Self::OrganizationDefault => "OrganizationDefault",
            Self::PlatformDefault => "PlatformDefault",
            Self::NoDefault => "NoDefault",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PlacementSource {
    fn from(value: &str) -> Self {
        match value {
            "Explicit" => Self::Explicit,
            "HarborDefault" => Self::HarborDefault,
            "OrganizationDefault" => Self::OrganizationDefault,
            "PlatformDefault" => Self::PlatformDefault,
            "NoDefault" => Self::NoDefault,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PlacementSource {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PlacementSource {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PlacementSource {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PlacementSource {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PlacementSource {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PlacementSource {
    fn encode(&self) -> String {
        self.to_string()
    }
}
