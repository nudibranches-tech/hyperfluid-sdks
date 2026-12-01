// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a run failed: the operator's reason, or the console's own.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum RedTeamRunFailure {
    InvalidRef,
    RepositoryRefused,
    CredentialRefused,
    CloneFailed,
    RepositoryTooLarge,
    PolicyApplyFailed,
    ModelUnresolved,
    KeyMintFailed,
    ModelRefused,
    PriorContextUndelivered,
    DeadlineExceeded,
    PodFailed,
    RunnerMissing,
    BudgetExceeded,
    BundleMissing,
    BundleTooLarge,
    BundleRejected,
    OrganizationSuspended,
    CrCreateFailed,
    RunLost,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl RedTeamRunFailure {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::InvalidRef => "invalid_ref",
            Self::RepositoryRefused => "repository_refused",
            Self::CredentialRefused => "credential_refused",
            Self::CloneFailed => "clone_failed",
            Self::RepositoryTooLarge => "repository_too_large",
            Self::PolicyApplyFailed => "policy_apply_failed",
            Self::ModelUnresolved => "model_unresolved",
            Self::KeyMintFailed => "key_mint_failed",
            Self::ModelRefused => "model_refused",
            Self::PriorContextUndelivered => "prior_context_undelivered",
            Self::DeadlineExceeded => "deadline_exceeded",
            Self::PodFailed => "pod_failed",
            Self::RunnerMissing => "runner_missing",
            Self::BudgetExceeded => "budget_exceeded",
            Self::BundleMissing => "bundle_missing",
            Self::BundleTooLarge => "bundle_too_large",
            Self::BundleRejected => "bundle_rejected",
            Self::OrganizationSuspended => "organization_suspended",
            Self::CrCreateFailed => "cr_create_failed",
            Self::RunLost => "run_lost",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for RedTeamRunFailure {
    fn from(value: &str) -> Self {
        match value {
            "invalid_ref" => Self::InvalidRef,
            "repository_refused" => Self::RepositoryRefused,
            "credential_refused" => Self::CredentialRefused,
            "clone_failed" => Self::CloneFailed,
            "repository_too_large" => Self::RepositoryTooLarge,
            "policy_apply_failed" => Self::PolicyApplyFailed,
            "model_unresolved" => Self::ModelUnresolved,
            "key_mint_failed" => Self::KeyMintFailed,
            "model_refused" => Self::ModelRefused,
            "prior_context_undelivered" => Self::PriorContextUndelivered,
            "deadline_exceeded" => Self::DeadlineExceeded,
            "pod_failed" => Self::PodFailed,
            "runner_missing" => Self::RunnerMissing,
            "budget_exceeded" => Self::BudgetExceeded,
            "bundle_missing" => Self::BundleMissing,
            "bundle_too_large" => Self::BundleTooLarge,
            "bundle_rejected" => Self::BundleRejected,
            "organization_suspended" => Self::OrganizationSuspended,
            "cr_create_failed" => Self::CrCreateFailed,
            "run_lost" => Self::RunLost,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for RedTeamRunFailure {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for RedTeamRunFailure {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for RedTeamRunFailure {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for RedTeamRunFailure {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for RedTeamRunFailure {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for RedTeamRunFailure {
    fn encode(&self) -> String {
        self.to_string()
    }
}
