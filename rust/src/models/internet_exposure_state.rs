// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Where a Data Dock's Trino stands between the exposure its spec asks for and
/// the one the platform has actually enforced.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InternetExposureState {
    Exposed,
    Private,
    Publishing,
    Removing,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InternetExposureState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Exposed => "exposed",
            Self::Private => "private",
            Self::Publishing => "publishing",
            Self::Removing => "removing",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InternetExposureState {
    fn from(value: &str) -> Self {
        match value {
            "exposed" => Self::Exposed,
            "private" => Self::Private,
            "publishing" => Self::Publishing,
            "removing" => Self::Removing,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InternetExposureState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InternetExposureState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InternetExposureState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InternetExposureState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InternetExposureState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InternetExposureState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
