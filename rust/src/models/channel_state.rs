// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why a direction is or is not open in a session (the mint answer's
/// `channels` summary): the first layer that says no.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ChannelState {
    Allowed,
    OffByOrganization,
    OffByPlatform,
    OffOnThisDesktop,
    NotOnThisDesktop,
    OffWhileRecording,
    NextSession,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ChannelState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Allowed => "allowed",
            Self::OffByOrganization => "off_by_organization",
            Self::OffByPlatform => "off_by_platform",
            Self::OffOnThisDesktop => "off_on_this_desktop",
            Self::NotOnThisDesktop => "not_on_this_desktop",
            Self::OffWhileRecording => "off_while_recording",
            Self::NextSession => "next_session",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ChannelState {
    fn from(value: &str) -> Self {
        match value {
            "allowed" => Self::Allowed,
            "off_by_organization" => Self::OffByOrganization,
            "off_by_platform" => Self::OffByPlatform,
            "off_on_this_desktop" => Self::OffOnThisDesktop,
            "not_on_this_desktop" => Self::NotOnThisDesktop,
            "off_while_recording" => Self::OffWhileRecording,
            "next_session" => Self::NextSession,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ChannelState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ChannelState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ChannelState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ChannelState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ChannelState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ChannelState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
