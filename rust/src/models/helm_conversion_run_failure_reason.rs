// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a run ended `Failed` (§1.9). Stored on the console row as
/// `failure_reason`, and the key of the console's `failure.<reason>` copy.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum HelmConversionRunFailureReason {
    InvalidRef,
    InvalidChartPath,
    CloneFailed,
    CloneAuthFailed,
    RepositoryTooLarge,
    ChartNotFound,
    ChartDependenciesMissing,
    RenderFailed,
    ModelUnresolved,
    ModelRefused,
    InferenceKeyUnreadable,
    KeyMintFailed,
    PolicyApplyFailed,
    EngineFailed,
    TokenBudgetExhausted,
    DeadlineExceeded,
    BundleMissing,
    BundleInvalid,
    ValidationFailed,
    ConsentWithdrawn,
    Swept,
    OrganizationSuspended,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl HelmConversionRunFailureReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::InvalidRef => "invalid_ref",
            Self::InvalidChartPath => "invalid_chart_path",
            Self::CloneFailed => "clone_failed",
            Self::CloneAuthFailed => "clone_auth_failed",
            Self::RepositoryTooLarge => "repository_too_large",
            Self::ChartNotFound => "chart_not_found",
            Self::ChartDependenciesMissing => "chart_dependencies_missing",
            Self::RenderFailed => "render_failed",
            Self::ModelUnresolved => "model_unresolved",
            Self::ModelRefused => "model_refused",
            Self::InferenceKeyUnreadable => "inference_key_unreadable",
            Self::KeyMintFailed => "key_mint_failed",
            Self::PolicyApplyFailed => "policy_apply_failed",
            Self::EngineFailed => "engine_failed",
            Self::TokenBudgetExhausted => "token_budget_exhausted",
            Self::DeadlineExceeded => "deadline_exceeded",
            Self::BundleMissing => "bundle_missing",
            Self::BundleInvalid => "bundle_invalid",
            Self::ValidationFailed => "validation_failed",
            Self::ConsentWithdrawn => "consent_withdrawn",
            Self::Swept => "swept",
            Self::OrganizationSuspended => "organization_suspended",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for HelmConversionRunFailureReason {
    fn from(value: &str) -> Self {
        match value {
            "invalid_ref" => Self::InvalidRef,
            "invalid_chart_path" => Self::InvalidChartPath,
            "clone_failed" => Self::CloneFailed,
            "clone_auth_failed" => Self::CloneAuthFailed,
            "repository_too_large" => Self::RepositoryTooLarge,
            "chart_not_found" => Self::ChartNotFound,
            "chart_dependencies_missing" => Self::ChartDependenciesMissing,
            "render_failed" => Self::RenderFailed,
            "model_unresolved" => Self::ModelUnresolved,
            "model_refused" => Self::ModelRefused,
            "inference_key_unreadable" => Self::InferenceKeyUnreadable,
            "key_mint_failed" => Self::KeyMintFailed,
            "policy_apply_failed" => Self::PolicyApplyFailed,
            "engine_failed" => Self::EngineFailed,
            "token_budget_exhausted" => Self::TokenBudgetExhausted,
            "deadline_exceeded" => Self::DeadlineExceeded,
            "bundle_missing" => Self::BundleMissing,
            "bundle_invalid" => Self::BundleInvalid,
            "validation_failed" => Self::ValidationFailed,
            "consent_withdrawn" => Self::ConsentWithdrawn,
            "swept" => Self::Swept,
            "organization_suspended" => Self::OrganizationSuspended,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for HelmConversionRunFailureReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for HelmConversionRunFailureReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for HelmConversionRunFailureReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for HelmConversionRunFailureReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for HelmConversionRunFailureReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for HelmConversionRunFailureReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
