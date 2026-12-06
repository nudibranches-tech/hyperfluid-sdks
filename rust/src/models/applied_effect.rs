// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What applying an approved permission or role request did to the access of
/// the requester (ADR-0077 cycle 2, B6). Stored in `requests.result` as
/// `applied_effect`, so the response tells the truth instead of the console
/// recomputing it from the clock.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AppliedEffect {
    Created,
    Extended,
    MadePermanent,
    AlreadyHeld,
    OrgWideRole,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AppliedEffect {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Created => "created",
            Self::Extended => "extended",
            Self::MadePermanent => "made_permanent",
            Self::AlreadyHeld => "already_held",
            Self::OrgWideRole => "org_wide_role",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AppliedEffect {
    fn from(value: &str) -> Self {
        match value {
            "created" => Self::Created,
            "extended" => Self::Extended,
            "made_permanent" => Self::MadePermanent,
            "already_held" => Self::AlreadyHeld,
            "org_wide_role" => Self::OrgWideRole,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AppliedEffect {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AppliedEffect {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AppliedEffect {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AppliedEffect {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AppliedEffect {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AppliedEffect {
    fn encode(&self) -> String {
        self.to_string()
    }
}
