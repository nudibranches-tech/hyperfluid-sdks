// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A capability of a Bluewarp session. Increment 1 signs `view` and
/// `control`; the four channel grants are reserved and refused by the signer.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BluewarpGrant {
    View,
    Control,
    ClipboardToHost,
    ClipboardFromHost,
    FileToHost,
    FileFromHost,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BluewarpGrant {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::View => "view",
            Self::Control => "control",
            Self::ClipboardToHost => "clipboard_to_host",
            Self::ClipboardFromHost => "clipboard_from_host",
            Self::FileToHost => "file_to_host",
            Self::FileFromHost => "file_from_host",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BluewarpGrant {
    fn from(value: &str) -> Self {
        match value {
            "view" => Self::View,
            "control" => Self::Control,
            "clipboard_to_host" => Self::ClipboardToHost,
            "clipboard_from_host" => Self::ClipboardFromHost,
            "file_to_host" => Self::FileToHost,
            "file_from_host" => Self::FileFromHost,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BluewarpGrant {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BluewarpGrant {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BluewarpGrant {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BluewarpGrant {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BluewarpGrant {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BluewarpGrant {
    fn encode(&self) -> String {
        self.to_string()
    }
}
