// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why an approval stopped counting. The approval moves to the record of
/// invalidated approvals; it is never deleted.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum InvalidationReason {
    EligibilityLost,
    Narrowed,
    MemberLeft,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl InvalidationReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::EligibilityLost => "eligibility_lost",
            Self::Narrowed => "narrowed",
            Self::MemberLeft => "member_left",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for InvalidationReason {
    fn from(value: &str) -> Self {
        match value {
            "eligibility_lost" => Self::EligibilityLost,
            "narrowed" => Self::Narrowed,
            "member_left" => Self::MemberLeft,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for InvalidationReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for InvalidationReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for InvalidationReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for InvalidationReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for InvalidationReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for InvalidationReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
