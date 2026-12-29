// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What became of a channel rule change whose audit row was already written.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum VirtualDesktopChannelRulesOutcome {
    NotStored,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl VirtualDesktopChannelRulesOutcome {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotStored => "not_stored",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for VirtualDesktopChannelRulesOutcome {
    fn from(value: &str) -> Self {
        match value {
            "not_stored" => Self::NotStored,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for VirtualDesktopChannelRulesOutcome {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for VirtualDesktopChannelRulesOutcome {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for VirtualDesktopChannelRulesOutcome {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for VirtualDesktopChannelRulesOutcome {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for VirtualDesktopChannelRulesOutcome {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for VirtualDesktopChannelRulesOutcome {
    fn encode(&self) -> String {
        self.to_string()
    }
}
