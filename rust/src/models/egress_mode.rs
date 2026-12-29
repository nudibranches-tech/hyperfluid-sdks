// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// `Off` restricts nothing; `Audit` blocks nothing and reports what would be
/// dropped; `Enforced` closes everything outside the cluster except resolved rules.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EgressMode {
    Off,
    Audit,
    Enforced,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EgressMode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Off => "Off",
            Self::Audit => "Audit",
            Self::Enforced => "Enforced",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EgressMode {
    fn from(value: &str) -> Self {
        match value {
            "Off" => Self::Off,
            "Audit" => Self::Audit,
            "Enforced" => Self::Enforced,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EgressMode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EgressMode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EgressMode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EgressMode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EgressMode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EgressMode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
