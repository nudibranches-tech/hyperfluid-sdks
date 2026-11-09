// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    github_runner_scope_org_variant::GithubRunnerScopeOrgVariant,
    github_runner_scope_repo_variant::GithubRunnerScopeRepoVariant,
};
use crate::models::codec;

/// Where the runner scale set registers on GitHub.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum GithubRunnerScope {
    Org(GithubRunnerScopeOrgVariant),
    Repo(GithubRunnerScopeRepoVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl GithubRunnerScope {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Org(_) => Some("org"),
            Self::Repo(_) => Some("repo"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<GithubRunnerScopeOrgVariant> for GithubRunnerScope {
    fn from(value: GithubRunnerScopeOrgVariant) -> Self {
        Self::Org(value)
    }
}

impl From<GithubRunnerScopeRepoVariant> for GithubRunnerScope {
    fn from(value: GithubRunnerScopeRepoVariant) -> Self {
        Self::Repo(value)
    }
}

impl Serialize for GithubRunnerScope {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Org(value) => codec::internally_tagged(serializer, "kind", "org", value),
            Self::Repo(value) => codec::internally_tagged(serializer, "kind", "repo", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for GithubRunnerScope {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "org" => Self::Org(codec::from_value(value)?),
            "repo" => Self::Repo(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
