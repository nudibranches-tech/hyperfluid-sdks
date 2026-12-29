// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A family of session channels, by the name the host and the platform use
/// (`status.read.channels`, `status.desktop.bluewarp.channels`).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ChannelFamily {
    Clipboard,
    File,
    Audio,
    Microphone,
    Display,
    Drive,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ChannelFamily {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Clipboard => "clipboard",
            Self::File => "file",
            Self::Audio => "audio",
            Self::Microphone => "microphone",
            Self::Display => "display",
            Self::Drive => "drive",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ChannelFamily {
    fn from(value: &str) -> Self {
        match value {
            "clipboard" => Self::Clipboard,
            "file" => Self::File,
            "audio" => Self::Audio,
            "microphone" => Self::Microphone,
            "display" => Self::Display,
            "drive" => Self::Drive,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ChannelFamily {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ChannelFamily {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ChannelFamily {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ChannelFamily {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ChannelFamily {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ChannelFamily {
    fn encode(&self) -> String {
        self.to_string()
    }
}
