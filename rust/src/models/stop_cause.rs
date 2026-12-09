// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Who or what stopped a Preview.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum StopCause {
    Person,
    NoBuild,
    Outside,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl StopCause {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Person => "person",
            Self::NoBuild => "no_build",
            Self::Outside => "outside",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for StopCause {
    fn from(value: &str) -> Self {
        match value {
            "person" => Self::Person,
            "no_build" => Self::NoBuild,
            "outside" => Self::Outside,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for StopCause {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for StopCause {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for StopCause {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for StopCause {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for StopCause {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for StopCause {
    fn encode(&self) -> String {
        self.to_string()
    }
}
