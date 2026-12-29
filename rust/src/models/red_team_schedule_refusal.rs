// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a fire did not start a run: a closed code, stored as is and served.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RedTeamScheduleRefusal {
    OwnerLostPermission,
    FeatureDisabled,
    RuleRefused,
    QuotaExceeded,
    ConcurrencyLimit,
    RunInFlight,
    InvalidRequest,
    RepositoryMissing,
    InternalError,
    OrganizationSuspended,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RedTeamScheduleRefusal {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::OwnerLostPermission => "owner_lost_permission",
            Self::FeatureDisabled => "feature_disabled",
            Self::RuleRefused => "rule_refused",
            Self::QuotaExceeded => "quota_exceeded",
            Self::ConcurrencyLimit => "concurrency_limit",
            Self::RunInFlight => "run_in_flight",
            Self::InvalidRequest => "invalid_request",
            Self::RepositoryMissing => "repository_missing",
            Self::InternalError => "internal_error",
            Self::OrganizationSuspended => "organization_suspended",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RedTeamScheduleRefusal {
    fn from(value: &str) -> Self {
        match value {
            "owner_lost_permission" => Self::OwnerLostPermission,
            "feature_disabled" => Self::FeatureDisabled,
            "rule_refused" => Self::RuleRefused,
            "quota_exceeded" => Self::QuotaExceeded,
            "concurrency_limit" => Self::ConcurrencyLimit,
            "run_in_flight" => Self::RunInFlight,
            "invalid_request" => Self::InvalidRequest,
            "repository_missing" => Self::RepositoryMissing,
            "internal_error" => Self::InternalError,
            "organization_suspended" => Self::OrganizationSuspended,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RedTeamScheduleRefusal {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RedTeamScheduleRefusal {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RedTeamScheduleRefusal {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RedTeamScheduleRefusal {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RedTeamScheduleRefusal {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RedTeamScheduleRefusal {
    fn encode(&self) -> String {
        self.to_string()
    }
}
