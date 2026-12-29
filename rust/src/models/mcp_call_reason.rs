// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum McpCallReason {
    WriteToolsOff,
    NeedsReview,
    ToolNotApproved,
    ToolNotEnabled,
    CallerNotAllowed,
    CertificationMissing,
    LimitReached,
    ArgumentsTooLarge,
    RequestNotAccepted,
    DataTagsNotAccepted,
    ServerSuspended,
    ServerNotReady,
    GatewayUnavailable,
    GatewayStopped,
    ToolError,
    ServerError,
    ServerUnreachable,
    ConnectionLost,
    InvalidAnswer,
    ResultTooLarge,
    NoAnswerInTime,
    CallerLeft,
    NoOutcomeRecorded,
    Other,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl McpCallReason {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::WriteToolsOff => "write_tools_off",
            Self::NeedsReview => "needs_review",
            Self::ToolNotApproved => "tool_not_approved",
            Self::ToolNotEnabled => "tool_not_enabled",
            Self::CallerNotAllowed => "caller_not_allowed",
            Self::CertificationMissing => "certification_missing",
            Self::LimitReached => "limit_reached",
            Self::ArgumentsTooLarge => "arguments_too_large",
            Self::RequestNotAccepted => "request_not_accepted",
            Self::DataTagsNotAccepted => "data_tags_not_accepted",
            Self::ServerSuspended => "server_suspended",
            Self::ServerNotReady => "server_not_ready",
            Self::GatewayUnavailable => "gateway_unavailable",
            Self::GatewayStopped => "gateway_stopped",
            Self::ToolError => "tool_error",
            Self::ServerError => "server_error",
            Self::ServerUnreachable => "server_unreachable",
            Self::ConnectionLost => "connection_lost",
            Self::InvalidAnswer => "invalid_answer",
            Self::ResultTooLarge => "result_too_large",
            Self::NoAnswerInTime => "no_answer_in_time",
            Self::CallerLeft => "caller_left",
            Self::NoOutcomeRecorded => "no_outcome_recorded",
            Self::Other => "other",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for McpCallReason {
    fn from(value: &str) -> Self {
        match value {
            "write_tools_off" => Self::WriteToolsOff,
            "needs_review" => Self::NeedsReview,
            "tool_not_approved" => Self::ToolNotApproved,
            "tool_not_enabled" => Self::ToolNotEnabled,
            "caller_not_allowed" => Self::CallerNotAllowed,
            "certification_missing" => Self::CertificationMissing,
            "limit_reached" => Self::LimitReached,
            "arguments_too_large" => Self::ArgumentsTooLarge,
            "request_not_accepted" => Self::RequestNotAccepted,
            "data_tags_not_accepted" => Self::DataTagsNotAccepted,
            "server_suspended" => Self::ServerSuspended,
            "server_not_ready" => Self::ServerNotReady,
            "gateway_unavailable" => Self::GatewayUnavailable,
            "gateway_stopped" => Self::GatewayStopped,
            "tool_error" => Self::ToolError,
            "server_error" => Self::ServerError,
            "server_unreachable" => Self::ServerUnreachable,
            "connection_lost" => Self::ConnectionLost,
            "invalid_answer" => Self::InvalidAnswer,
            "result_too_large" => Self::ResultTooLarge,
            "no_answer_in_time" => Self::NoAnswerInTime,
            "caller_left" => Self::CallerLeft,
            "no_outcome_recorded" => Self::NoOutcomeRecorded,
            "other" => Self::Other,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for McpCallReason {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for McpCallReason {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for McpCallReason {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for McpCallReason {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for McpCallReason {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for McpCallReason {
    fn encode(&self) -> String {
        self.to_string()
    }
}
