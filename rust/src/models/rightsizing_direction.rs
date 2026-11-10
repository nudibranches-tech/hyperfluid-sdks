// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which way (if any) this app's measured CPU usage diverges from its
/// current plan — the banner variant for #3636's advisory surface.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RightsizingDirection {
    UnderSized,
    OverSized,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RightsizingDirection {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::UnderSized => "underSized",
            Self::OverSized => "overSized",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RightsizingDirection {
    fn from(value: &str) -> Self {
        match value {
            "underSized" => Self::UnderSized,
            "overSized" => Self::OverSized,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RightsizingDirection {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RightsizingDirection {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RightsizingDirection {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RightsizingDirection {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RightsizingDirection {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RightsizingDirection {
    fn encode(&self) -> String {
        self.to_string()
    }
}
