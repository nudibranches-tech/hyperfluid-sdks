// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The next step of a Change, in the order they are tried.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum NextStep {
    Describe,
    FixSpec,
    ResolveConflict,
    Plan,
    UpdatePlan,
    Build,
    WaitRun,
    WaitBuild,
    FixBuild,
    WaitPreview,
    FixPreview,
    FixChecks,
    Submit,
    Review,
    Apply,
    WaitApply,
    Release,
    Stage,
    SignOff,
    Promote,
    Done,
    ReviewProposals,
    WriteNeeds,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl NextStep {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Describe => "describe",
            Self::FixSpec => "fix_spec",
            Self::ResolveConflict => "resolve_conflict",
            Self::Plan => "plan",
            Self::UpdatePlan => "update_plan",
            Self::Build => "build",
            Self::WaitRun => "wait_run",
            Self::WaitBuild => "wait_build",
            Self::FixBuild => "fix_build",
            Self::WaitPreview => "wait_preview",
            Self::FixPreview => "fix_preview",
            Self::FixChecks => "fix_checks",
            Self::Submit => "submit",
            Self::Review => "review",
            Self::Apply => "apply",
            Self::WaitApply => "wait_apply",
            Self::Release => "release",
            Self::Stage => "stage",
            Self::SignOff => "sign_off",
            Self::Promote => "promote",
            Self::Done => "done",
            Self::ReviewProposals => "review_proposals",
            Self::WriteNeeds => "write_needs",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for NextStep {
    fn from(value: &str) -> Self {
        match value {
            "describe" => Self::Describe,
            "fix_spec" => Self::FixSpec,
            "resolve_conflict" => Self::ResolveConflict,
            "plan" => Self::Plan,
            "update_plan" => Self::UpdatePlan,
            "build" => Self::Build,
            "wait_run" => Self::WaitRun,
            "wait_build" => Self::WaitBuild,
            "fix_build" => Self::FixBuild,
            "wait_preview" => Self::WaitPreview,
            "fix_preview" => Self::FixPreview,
            "fix_checks" => Self::FixChecks,
            "submit" => Self::Submit,
            "review" => Self::Review,
            "apply" => Self::Apply,
            "wait_apply" => Self::WaitApply,
            "release" => Self::Release,
            "stage" => Self::Stage,
            "sign_off" => Self::SignOff,
            "promote" => Self::Promote,
            "done" => Self::Done,
            "review_proposals" => Self::ReviewProposals,
            "write_needs" => Self::WriteNeeds,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for NextStep {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for NextStep {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for NextStep {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for NextStep {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for NextStep {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for NextStep {
    fn encode(&self) -> String {
        self.to_string()
    }
}
