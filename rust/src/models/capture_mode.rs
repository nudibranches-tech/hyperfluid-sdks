// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a capture renders: the Screens of the Spec, or the pages a crawl from `/` finds
/// (Describe what's built, UX revision 9.8).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum CaptureMode {
    Screens,
    Discover,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl CaptureMode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Screens => "screens",
            Self::Discover => "discover",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for CaptureMode {
    fn from(value: &str) -> Self {
        match value {
            "screens" => Self::Screens,
            "discover" => Self::Discover,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for CaptureMode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for CaptureMode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for CaptureMode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for CaptureMode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for CaptureMode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for CaptureMode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
