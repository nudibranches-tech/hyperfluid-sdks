// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ArgocdVersionWarning {
    IgnoreApplicationDifferencesBroken,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ArgocdVersionWarning {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::IgnoreApplicationDifferencesBroken => "ignore_application_differences_broken",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ArgocdVersionWarning {
    fn from(value: &str) -> Self {
        match value {
            "ignore_application_differences_broken" => Self::IgnoreApplicationDifferencesBroken,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ArgocdVersionWarning {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ArgocdVersionWarning {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ArgocdVersionWarning {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ArgocdVersionWarning {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ArgocdVersionWarning {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ArgocdVersionWarning {
    fn encode(&self) -> String {
        self.to_string()
    }
}
