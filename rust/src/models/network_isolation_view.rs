// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// East-west posture of a harbor, surfaced to the UI so the topology page can
/// frame ServiceLinks as enforced (`strict`) or additive (`lenient`). Mirrors
/// `HarborSpec::network_isolation` on the Harbor CRD.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum NetworkIsolationView {
    Lenient,
    Strict,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl NetworkIsolationView {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Lenient => "lenient",
            Self::Strict => "strict",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for NetworkIsolationView {
    fn from(value: &str) -> Self {
        match value {
            "lenient" => Self::Lenient,
            "strict" => Self::Strict,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for NetworkIsolationView {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for NetworkIsolationView {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for NetworkIsolationView {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for NetworkIsolationView {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for NetworkIsolationView {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for NetworkIsolationView {
    fn encode(&self) -> String {
        self.to_string()
    }
}
