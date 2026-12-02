// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The machine-readable reason of a refusal, stable across releases.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ArgocdErrorCode {
    ArgocdNotConnected,
    ArgocdUnreachable,
    ArgocdTokenRejected,
    ArgocdProjectTooLarge,
    ArgocdBusy,
    ArgocdInvalid,
    ArgocdPrecondition,
    ArgocdAppNotInEnvironment,
    ArgocdAppReadOnly,
    ArgocdAppGenerated,
    ArgocdRevisionLocked,
    ArgocdOpenRecords,
    ArgocdUrlRefused,
    ArgocdTokenRequired,
    ArgocdVersionUnsupported,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ArgocdErrorCode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ArgocdNotConnected => "ARGOCD_NOT_CONNECTED",
            Self::ArgocdUnreachable => "ARGOCD_UNREACHABLE",
            Self::ArgocdTokenRejected => "ARGOCD_TOKEN_REJECTED",
            Self::ArgocdProjectTooLarge => "ARGOCD_PROJECT_TOO_LARGE",
            Self::ArgocdBusy => "ARGOCD_BUSY",
            Self::ArgocdInvalid => "ARGOCD_INVALID",
            Self::ArgocdPrecondition => "ARGOCD_PRECONDITION",
            Self::ArgocdAppNotInEnvironment => "ARGOCD_APP_NOT_IN_ENVIRONMENT",
            Self::ArgocdAppReadOnly => "ARGOCD_APP_READ_ONLY",
            Self::ArgocdAppGenerated => "ARGOCD_APP_GENERATED",
            Self::ArgocdRevisionLocked => "ARGOCD_REVISION_LOCKED",
            Self::ArgocdOpenRecords => "ARGOCD_OPEN_RECORDS",
            Self::ArgocdUrlRefused => "ARGOCD_URL_REFUSED",
            Self::ArgocdTokenRequired => "ARGOCD_TOKEN_REQUIRED",
            Self::ArgocdVersionUnsupported => "ARGOCD_VERSION_UNSUPPORTED",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ArgocdErrorCode {
    fn from(value: &str) -> Self {
        match value {
            "ARGOCD_NOT_CONNECTED" => Self::ArgocdNotConnected,
            "ARGOCD_UNREACHABLE" => Self::ArgocdUnreachable,
            "ARGOCD_TOKEN_REJECTED" => Self::ArgocdTokenRejected,
            "ARGOCD_PROJECT_TOO_LARGE" => Self::ArgocdProjectTooLarge,
            "ARGOCD_BUSY" => Self::ArgocdBusy,
            "ARGOCD_INVALID" => Self::ArgocdInvalid,
            "ARGOCD_PRECONDITION" => Self::ArgocdPrecondition,
            "ARGOCD_APP_NOT_IN_ENVIRONMENT" => Self::ArgocdAppNotInEnvironment,
            "ARGOCD_APP_READ_ONLY" => Self::ArgocdAppReadOnly,
            "ARGOCD_APP_GENERATED" => Self::ArgocdAppGenerated,
            "ARGOCD_REVISION_LOCKED" => Self::ArgocdRevisionLocked,
            "ARGOCD_OPEN_RECORDS" => Self::ArgocdOpenRecords,
            "ARGOCD_URL_REFUSED" => Self::ArgocdUrlRefused,
            "ARGOCD_TOKEN_REQUIRED" => Self::ArgocdTokenRequired,
            "ARGOCD_VERSION_UNSUPPORTED" => Self::ArgocdVersionUnsupported,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ArgocdErrorCode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ArgocdErrorCode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ArgocdErrorCode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ArgocdErrorCode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ArgocdErrorCode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ArgocdErrorCode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
