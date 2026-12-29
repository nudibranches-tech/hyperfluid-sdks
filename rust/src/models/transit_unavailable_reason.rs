// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why an environment has no usable transit bucket.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TransitUnavailableReason {
    NotProvisioned,
    NotReady,
    OtherZone,
    Disabled,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TransitUnavailableReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::NotProvisioned => "not_provisioned",
            Self::NotReady => "not_ready",
            Self::OtherZone => "other_zone",
            Self::Disabled => "disabled",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TransitUnavailableReason {
    fn from(value: &str) -> Self {
        match value {
            "not_provisioned" => Self::NotProvisioned,
            "not_ready" => Self::NotReady,
            "other_zone" => Self::OtherZone,
            "disabled" => Self::Disabled,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TransitUnavailableReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TransitUnavailableReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TransitUnavailableReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TransitUnavailableReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TransitUnavailableReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TransitUnavailableReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
