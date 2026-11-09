// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A named rung's identity in the catalog.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RunnerFlavorName {
    S,
    M,
    L,
    Xl,
    C2,
    C3,
    C4,
    C8,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RunnerFlavorName {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::S => "s",
            Self::M => "m",
            Self::L => "l",
            Self::Xl => "xl",
            Self::C2 => "c2",
            Self::C3 => "c3",
            Self::C4 => "c4",
            Self::C8 => "c8",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RunnerFlavorName {
    fn from(value: &str) -> Self {
        match value {
            "s" => Self::S,
            "m" => Self::M,
            "l" => Self::L,
            "xl" => Self::Xl,
            "c2" => Self::C2,
            "c3" => Self::C3,
            "c4" => Self::C4,
            "c8" => Self::C8,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RunnerFlavorName {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RunnerFlavorName {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RunnerFlavorName {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RunnerFlavorName {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RunnerFlavorName {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RunnerFlavorName {
    fn encode(&self) -> String {
        self.to_string()
    }
}
