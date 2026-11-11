// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SamlNameIdFormat {
    Persistent,
    Transient,
    EmailAddress,
    Unspecified,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SamlNameIdFormat {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Persistent => "persistent",
            Self::Transient => "transient",
            Self::EmailAddress => "emailAddress",
            Self::Unspecified => "unspecified",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SamlNameIdFormat {
    fn from(value: &str) -> Self {
        match value {
            "persistent" => Self::Persistent,
            "transient" => Self::Transient,
            "emailAddress" => Self::EmailAddress,
            "unspecified" => Self::Unspecified,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SamlNameIdFormat {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SamlNameIdFormat {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SamlNameIdFormat {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SamlNameIdFormat {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SamlNameIdFormat {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SamlNameIdFormat {
    fn encode(&self) -> String {
        self.to_string()
    }
}
