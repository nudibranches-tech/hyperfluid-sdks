// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which workstation surface a recorded agent request came through.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum AgentRequestKind {
    Prompt,
    PermissionReply,
    QuestionReply,
    PermissionPolicyChange,
    InlineEditInstruction,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl AgentRequestKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Prompt => "prompt",
            Self::PermissionReply => "permission_reply",
            Self::QuestionReply => "question_reply",
            Self::PermissionPolicyChange => "permission_policy_change",
            Self::InlineEditInstruction => "inline_edit_instruction",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for AgentRequestKind {
    fn from(value: &str) -> Self {
        match value {
            "prompt" => Self::Prompt,
            "permission_reply" => Self::PermissionReply,
            "question_reply" => Self::QuestionReply,
            "permission_policy_change" => Self::PermissionPolicyChange,
            "inline_edit_instruction" => Self::InlineEditInstruction,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for AgentRequestKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for AgentRequestKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for AgentRequestKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for AgentRequestKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for AgentRequestKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for AgentRequestKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
