// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The level that answered.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ResolutionSource {
    Explicit,
    HarborDefault,
    OrganizationDefault,
    PlatformDefault,
    HelmFallback,
    ClusterDefault,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ResolutionSource {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Explicit => "Explicit",
            Self::HarborDefault => "HarborDefault",
            Self::OrganizationDefault => "OrganizationDefault",
            Self::PlatformDefault => "PlatformDefault",
            Self::HelmFallback => "HelmFallback",
            Self::ClusterDefault => "ClusterDefault",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ResolutionSource {
    fn from(value: &str) -> Self {
        match value {
            "Explicit" => Self::Explicit,
            "HarborDefault" => Self::HarborDefault,
            "OrganizationDefault" => Self::OrganizationDefault,
            "PlatformDefault" => Self::PlatformDefault,
            "HelmFallback" => Self::HelmFallback,
            "ClusterDefault" => Self::ClusterDefault,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ResolutionSource {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ResolutionSource {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ResolutionSource {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ResolutionSource {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ResolutionSource {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ResolutionSource {
    fn encode(&self) -> String {
        self.to_string()
    }
}
