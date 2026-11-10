// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The trial tier requested on the public form; maps to the `trial-s` /
/// `trial-m` quota profiles (`quota_profile_slug`), prefilled as the default
/// in the admin approve dialog.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RequestedSize {
    S,
    M,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RequestedSize {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::S => "s",
            Self::M => "m",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RequestedSize {
    fn from(value: &str) -> Self {
        match value {
            "s" => Self::S,
            "m" => Self::M,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RequestedSize {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RequestedSize {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RequestedSize {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RequestedSize {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RequestedSize {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RequestedSize {
    fn encode(&self) -> String {
        self.to_string()
    }
}
