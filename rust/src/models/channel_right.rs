// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A right an organization may allow: a grant name of Bluewarp's token. Every right is signable today.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ChannelRight {
    ClipboardToHost,
    ClipboardFromHost,
    FileToHost,
    FileFromHost,
    AudioOut,
    AudioIn,
    DisplayResize,
    DriveToHost,
    DriveFromHost,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ChannelRight {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::ClipboardToHost => "clipboard_to_host",
            Self::ClipboardFromHost => "clipboard_from_host",
            Self::FileToHost => "file_to_host",
            Self::FileFromHost => "file_from_host",
            Self::AudioOut => "audio_out",
            Self::AudioIn => "audio_in",
            Self::DisplayResize => "display_resize",
            Self::DriveToHost => "drive_to_host",
            Self::DriveFromHost => "drive_from_host",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ChannelRight {
    fn from(value: &str) -> Self {
        match value {
            "clipboard_to_host" => Self::ClipboardToHost,
            "clipboard_from_host" => Self::ClipboardFromHost,
            "file_to_host" => Self::FileToHost,
            "file_from_host" => Self::FileFromHost,
            "audio_out" => Self::AudioOut,
            "audio_in" => Self::AudioIn,
            "display_resize" => Self::DisplayResize,
            "drive_to_host" => Self::DriveToHost,
            "drive_from_host" => Self::DriveFromHost,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ChannelRight {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ChannelRight {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ChannelRight {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ChannelRight {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ChannelRight {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ChannelRight {
    fn encode(&self) -> String {
        self.to_string()
    }
}
