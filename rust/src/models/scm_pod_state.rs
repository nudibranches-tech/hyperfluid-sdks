// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What the workstation's pod holds.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ScmPodState {
    Ok,
    Propagating,
    Stale,
    AuthFailed,
    Unreachable,
    NoHelper,
    NoToken,
    NotRunning,
    OriginMismatch,
    Unknown,
    /// A value this version of the SDK does not know yet.
    Other(String),
}

impl ScmPodState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Ok => "ok",
            Self::Propagating => "propagating",
            Self::Stale => "stale",
            Self::AuthFailed => "auth_failed",
            Self::Unreachable => "unreachable",
            Self::NoHelper => "no_helper",
            Self::NoToken => "no_token",
            Self::NotRunning => "not_running",
            Self::OriginMismatch => "origin_mismatch",
            Self::Unknown => "unknown",
            Self::Other(value) => value,
        }
    }
}

impl From<&str> for ScmPodState {
    fn from(value: &str) -> Self {
        match value {
            "ok" => Self::Ok,
            "propagating" => Self::Propagating,
            "stale" => Self::Stale,
            "auth_failed" => Self::AuthFailed,
            "unreachable" => Self::Unreachable,
            "no_helper" => Self::NoHelper,
            "no_token" => Self::NoToken,
            "not_running" => Self::NotRunning,
            "origin_mismatch" => Self::OriginMismatch,
            "unknown" => Self::Unknown,
            other => Self::Other(other.to_owned()),
        }
    }
}

impl From<String> for ScmPodState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ScmPodState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ScmPodState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ScmPodState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ScmPodState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ScmPodState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
