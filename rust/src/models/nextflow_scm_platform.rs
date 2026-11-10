// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Git hosting platforms Nextflow's SCM file knows. Serialised lowercase,
/// which is also the spelling Nextflow expects in `platform = '…'`.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum NextflowScmPlatform {
    Github,
    Gitlab,
    Gitea,
    Bitbucket,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl NextflowScmPlatform {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Github => "github",
            Self::Gitlab => "gitlab",
            Self::Gitea => "gitea",
            Self::Bitbucket => "bitbucket",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for NextflowScmPlatform {
    fn from(value: &str) -> Self {
        match value {
            "github" => Self::Github,
            "gitlab" => Self::Gitlab,
            "gitea" => Self::Gitea,
            "bitbucket" => Self::Bitbucket,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for NextflowScmPlatform {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for NextflowScmPlatform {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for NextflowScmPlatform {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for NextflowScmPlatform {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for NextflowScmPlatform {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for NextflowScmPlatform {
    fn encode(&self) -> String {
        self.to_string()
    }
}
