// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How the signup form asks one of its optional fields.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SignupFieldMode {
    Required,
    Optional,
    Hidden,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SignupFieldMode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Required => "required",
            Self::Optional => "optional",
            Self::Hidden => "hidden",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SignupFieldMode {
    fn from(value: &str) -> Self {
        match value {
            "required" => Self::Required,
            "optional" => Self::Optional,
            "hidden" => Self::Hidden,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SignupFieldMode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SignupFieldMode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SignupFieldMode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SignupFieldMode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SignupFieldMode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SignupFieldMode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
