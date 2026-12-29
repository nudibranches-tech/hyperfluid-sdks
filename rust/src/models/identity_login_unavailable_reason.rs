// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a database cannot offer the feature now.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum IdentityLoginUnavailableReason {
    UnsupportedVersion,
    UnsupportedEngine,
    KillSwitchOff,
    RuleForbids,
    RoleConflict,
    PreflightFailed,
    ClientIdTaken,
    UnsupportedDatabaseName,
    ScopeNotReady,
    SettingNotApplied,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl IdentityLoginUnavailableReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::UnsupportedVersion => "unsupported_version",
            Self::UnsupportedEngine => "unsupported_engine",
            Self::KillSwitchOff => "kill_switch_off",
            Self::RuleForbids => "rule_forbids",
            Self::RoleConflict => "role_conflict",
            Self::PreflightFailed => "preflight_failed",
            Self::ClientIdTaken => "client_id_taken",
            Self::UnsupportedDatabaseName => "unsupported_database_name",
            Self::ScopeNotReady => "scope_not_ready",
            Self::SettingNotApplied => "setting_not_applied",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for IdentityLoginUnavailableReason {
    fn from(value: &str) -> Self {
        match value {
            "unsupported_version" => Self::UnsupportedVersion,
            "unsupported_engine" => Self::UnsupportedEngine,
            "kill_switch_off" => Self::KillSwitchOff,
            "rule_forbids" => Self::RuleForbids,
            "role_conflict" => Self::RoleConflict,
            "preflight_failed" => Self::PreflightFailed,
            "client_id_taken" => Self::ClientIdTaken,
            "unsupported_database_name" => Self::UnsupportedDatabaseName,
            "scope_not_ready" => Self::ScopeNotReady,
            "setting_not_applied" => Self::SettingNotApplied,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for IdentityLoginUnavailableReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for IdentityLoginUnavailableReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for IdentityLoginUnavailableReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for IdentityLoginUnavailableReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for IdentityLoginUnavailableReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for IdentityLoginUnavailableReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
