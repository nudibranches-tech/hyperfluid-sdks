// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The Spec a new product starts from, written to its repository as the first commit.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SeedFrom {
    Empty,
    Example,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SeedFrom {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Empty => "empty",
            Self::Example => "example",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SeedFrom {
    fn from(value: &str) -> Self {
        match value {
            "empty" => Self::Empty,
            "example" => Self::Example,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SeedFrom {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SeedFrom {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SeedFrom {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SeedFrom {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SeedFrom {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SeedFrom {
    fn encode(&self) -> String {
        self.to_string()
    }
}
