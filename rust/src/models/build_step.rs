// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The step a Build failed at: making the image ("Building app") or its tests ("Running tests").
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BuildStep {
    Image,
    Tests,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BuildStep {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Image => "image",
            Self::Tests => "tests",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BuildStep {
    fn from(value: &str) -> Self {
        match value {
            "image" => Self::Image,
            "tests" => Self::Tests,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BuildStep {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BuildStep {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BuildStep {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BuildStep {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BuildStep {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BuildStep {
    fn encode(&self) -> String {
        self.to_string()
    }
}
