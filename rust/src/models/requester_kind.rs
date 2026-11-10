// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Who is requesting a trial (public signup form). Stored as the matching
/// lowercase/snake_case string in `signup_requests.requester_kind` (see the
/// table's CHECK constraint) — `as_str`/`parse_str` are the single source of
/// truth for that mapping.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RequesterKind {
    Personal,
    Company,
    PublicInstitution,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RequesterKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Personal => "personal",
            Self::Company => "company",
            Self::PublicInstitution => "public_institution",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RequesterKind {
    fn from(value: &str) -> Self {
        match value {
            "personal" => Self::Personal,
            "company" => Self::Company,
            "public_institution" => Self::PublicInstitution,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RequesterKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RequesterKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RequesterKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RequesterKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RequesterKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RequesterKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
