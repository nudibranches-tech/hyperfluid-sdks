// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a run failed, as a code the console translates and a plain sentence.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RunErrorCode {
    WorkstationUnavailable,
    NoRoom,
    OwnerLostAccess,
    TurnFailed,
    Timeout,
    NoPush,
    ModelAuthFailed,
    BuilderReplaced,
    ModelProviderUnsupported,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RunErrorCode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::WorkstationUnavailable => "workstation_unavailable",
            Self::NoRoom => "no_room",
            Self::OwnerLostAccess => "owner_lost_access",
            Self::TurnFailed => "turn_failed",
            Self::Timeout => "timeout",
            Self::NoPush => "no_push",
            Self::ModelAuthFailed => "model_auth_failed",
            Self::BuilderReplaced => "builder_replaced",
            Self::ModelProviderUnsupported => "model_provider_unsupported",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RunErrorCode {
    fn from(value: &str) -> Self {
        match value {
            "workstation_unavailable" => Self::WorkstationUnavailable,
            "no_room" => Self::NoRoom,
            "owner_lost_access" => Self::OwnerLostAccess,
            "turn_failed" => Self::TurnFailed,
            "timeout" => Self::Timeout,
            "no_push" => Self::NoPush,
            "model_auth_failed" => Self::ModelAuthFailed,
            "builder_replaced" => Self::BuilderReplaced,
            "model_provider_unsupported" => Self::ModelProviderUnsupported,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RunErrorCode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RunErrorCode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RunErrorCode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RunErrorCode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RunErrorCode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RunErrorCode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
