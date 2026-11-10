// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A named, one-click permission policy. `Default` mirrors the workstation's
/// provisioned policy (write-class → ask, read-class → allow); `AllowAll` is the
/// live equivalent of `WS_OPENCODE_AUTOAPPROVE` (skip every prompt); `ReadOnly`
/// denies all write-class tools while keeping reads silent. `Custom` is reported
/// (never sent) when the live per-tool policy matches none of the presets.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum PolicyPreset {
    Default,
    AllowAll,
    ReadOnly,
    Custom,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl PolicyPreset {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Default => "default",
            Self::AllowAll => "allow_all",
            Self::ReadOnly => "read_only",
            Self::Custom => "custom",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for PolicyPreset {
    fn from(value: &str) -> Self {
        match value {
            "default" => Self::Default,
            "allow_all" => Self::AllowAll,
            "read_only" => Self::ReadOnly,
            "custom" => Self::Custom,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for PolicyPreset {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for PolicyPreset {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for PolicyPreset {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for PolicyPreset {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for PolicyPreset {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for PolicyPreset {
    fn encode(&self) -> String {
        self.to_string()
    }
}
