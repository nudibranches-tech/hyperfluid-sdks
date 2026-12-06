// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What creating the request would answer.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PreviewOutcome {
    Ready,
    NotEnoughApprovers,
    AlreadyOpen,
    DifferentOpen,
    TooManyOpen,
    RateLimited,
    Refused,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PreviewOutcome {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Ready => "ready",
            Self::NotEnoughApprovers => "not_enough_approvers",
            Self::AlreadyOpen => "already_open",
            Self::DifferentOpen => "different_open",
            Self::TooManyOpen => "too_many_open",
            Self::RateLimited => "rate_limited",
            Self::Refused => "refused",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PreviewOutcome {
    fn from(value: &str) -> Self {
        match value {
            "ready" => Self::Ready,
            "not_enough_approvers" => Self::NotEnoughApprovers,
            "already_open" => Self::AlreadyOpen,
            "different_open" => Self::DifferentOpen,
            "too_many_open" => Self::TooManyOpen,
            "rate_limited" => Self::RateLimited,
            "refused" => Self::Refused,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PreviewOutcome {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PreviewOutcome {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PreviewOutcome {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PreviewOutcome {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PreviewOutcome {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PreviewOutcome {
    fn encode(&self) -> String {
        self.to_string()
    }
}
