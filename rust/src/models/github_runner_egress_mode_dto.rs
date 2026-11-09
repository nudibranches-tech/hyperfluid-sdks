// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How the pool's `CiliumNetworkPolicy` treats egress the built-in preset and
/// the allow-list do not cover.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum GithubRunnerEgressModeDto {
    Allowlist,
    Unrestricted,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl GithubRunnerEgressModeDto {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Allowlist => "allowlist",
            Self::Unrestricted => "unrestricted",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for GithubRunnerEgressModeDto {
    fn from(value: &str) -> Self {
        match value {
            "allowlist" => Self::Allowlist,
            "unrestricted" => Self::Unrestricted,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for GithubRunnerEgressModeDto {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for GithubRunnerEgressModeDto {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for GithubRunnerEgressModeDto {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for GithubRunnerEgressModeDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for GithubRunnerEgressModeDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for GithubRunnerEgressModeDto {
    fn encode(&self) -> String {
        self.to_string()
    }
}
