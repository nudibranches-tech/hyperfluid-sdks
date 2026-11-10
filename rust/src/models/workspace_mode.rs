// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum WorkspaceMode {
    Repository,
    NewWorktree,
    ExistingWorktree,
    Branch,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl WorkspaceMode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Repository => "repository",
            Self::NewWorktree => "new_worktree",
            Self::ExistingWorktree => "existing_worktree",
            Self::Branch => "branch",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for WorkspaceMode {
    fn from(value: &str) -> Self {
        match value {
            "repository" => Self::Repository,
            "new_worktree" => Self::NewWorktree,
            "existing_worktree" => Self::ExistingWorktree,
            "branch" => Self::Branch,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for WorkspaceMode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for WorkspaceMode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for WorkspaceMode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for WorkspaceMode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for WorkspaceMode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for WorkspaceMode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
