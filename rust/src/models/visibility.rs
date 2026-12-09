// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Who may use an Interface (ADR-0060 D5, invariant I2).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum Visibility {
    Product,
    Group,
    Org,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl Visibility {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Product => "product",
            Self::Group => "group",
            Self::Org => "org",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for Visibility {
    fn from(value: &str) -> Self {
        match value {
            "product" => Self::Product,
            "group" => Self::Group,
            "org" => Self::Org,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for Visibility {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for Visibility {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for Visibility {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for Visibility {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for Visibility {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for Visibility {
    fn encode(&self) -> String {
        self.to_string()
    }
}
