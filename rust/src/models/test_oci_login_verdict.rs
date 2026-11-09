// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TestOciLoginVerdict {
    Authenticated,
    AnonymousAccepted,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TestOciLoginVerdict {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Authenticated => "AUTHENTICATED",
            Self::AnonymousAccepted => "ANONYMOUS_ACCEPTED",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TestOciLoginVerdict {
    fn from(value: &str) -> Self {
        match value {
            "AUTHENTICATED" => Self::Authenticated,
            "ANONYMOUS_ACCEPTED" => Self::AnonymousAccepted,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TestOciLoginVerdict {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TestOciLoginVerdict {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TestOciLoginVerdict {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TestOciLoginVerdict {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TestOciLoginVerdict {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TestOciLoginVerdict {
    fn encode(&self) -> String {
        self.to_string()
    }
}
