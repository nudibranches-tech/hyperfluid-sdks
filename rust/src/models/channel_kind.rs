// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Delivery kinds, all delivered end to end. The webhook kinds share one
/// transport (an HTTPS POST to a capability URL) and differ only in payload
/// shape, so they differ here only by the hosts their URL must be on.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ChannelKind {
    Email,
    SlackWebhook,
    DiscordWebhook,
    TeamsWebhook,
    Matrix,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ChannelKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Email => "email",
            Self::SlackWebhook => "slack_webhook",
            Self::DiscordWebhook => "discord_webhook",
            Self::TeamsWebhook => "teams_webhook",
            Self::Matrix => "matrix",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ChannelKind {
    fn from(value: &str) -> Self {
        match value {
            "email" => Self::Email,
            "slack_webhook" => Self::SlackWebhook,
            "discord_webhook" => Self::DiscordWebhook,
            "teams_webhook" => Self::TeamsWebhook,
            "matrix" => Self::Matrix,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ChannelKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ChannelKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ChannelKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ChannelKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ChannelKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ChannelKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
