// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a reviewer decided on a proposed item: the organization's reviewers
/// accept, refuse or escalate; the cockpit accepts or refuses an escalated one.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EgressReviewDecision {
    Accepted,
    Refused,
    Escalated,
    CockpitAccepted,
    CockpitRefused,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EgressReviewDecision {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Accepted => "accepted",
            Self::Refused => "refused",
            Self::Escalated => "escalated",
            Self::CockpitAccepted => "cockpit_accepted",
            Self::CockpitRefused => "cockpit_refused",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EgressReviewDecision {
    fn from(value: &str) -> Self {
        match value {
            "accepted" => Self::Accepted,
            "refused" => Self::Refused,
            "escalated" => Self::Escalated,
            "cockpit_accepted" => Self::CockpitAccepted,
            "cockpit_refused" => Self::CockpitRefused,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EgressReviewDecision {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EgressReviewDecision {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EgressReviewDecision {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EgressReviewDecision {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EgressReviewDecision {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EgressReviewDecision {
    fn encode(&self) -> String {
        self.to_string()
    }
}
