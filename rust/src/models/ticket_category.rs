// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What the ticket is about, chosen by the reporter. Used to route triage, not
/// to change behaviour.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum TicketCategory {
    Technical,
    Billing,
    Quota,
    Bug,
    FeatureRequest,
    Other,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl TicketCategory {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Technical => "technical",
            Self::Billing => "billing",
            Self::Quota => "quota",
            Self::Bug => "bug",
            Self::FeatureRequest => "feature_request",
            Self::Other => "other",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for TicketCategory {
    fn from(value: &str) -> Self {
        match value {
            "technical" => Self::Technical,
            "billing" => Self::Billing,
            "quota" => Self::Quota,
            "bug" => Self::Bug,
            "feature_request" => Self::FeatureRequest,
            "other" => Self::Other,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for TicketCategory {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for TicketCategory {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for TicketCategory {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for TicketCategory {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for TicketCategory {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for TicketCategory {
    fn encode(&self) -> String {
        self.to_string()
    }
}
