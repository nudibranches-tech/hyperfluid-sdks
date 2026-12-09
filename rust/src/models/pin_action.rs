// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a pin did to an environment: put a release on it, or Return it to an earlier one.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PinAction {
    Put,
    Return,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PinAction {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Put => "put",
            Self::Return => "return",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PinAction {
    fn from(value: &str) -> Self {
        match value {
            "put" => Self::Put,
            "return" => Self::Return,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PinAction {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PinAction {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PinAction {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PinAction {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PinAction {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PinAction {
    fn encode(&self) -> String {
        self.to_string()
    }
}
