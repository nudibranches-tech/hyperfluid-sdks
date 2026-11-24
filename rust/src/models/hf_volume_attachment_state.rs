// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Whether the volume's holder owns the claim (`Claimed`) or is giving it up
/// (`Releasing`). The operator's open enum folds an unknown state into
/// `Releasing`: held, nothing granted, nothing rendered.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum HfVolumeAttachmentState {
    Claimed,
    Releasing,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl HfVolumeAttachmentState {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Claimed => "Claimed",
            Self::Releasing => "Releasing",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for HfVolumeAttachmentState {
    fn from(value: &str) -> Self {
        match value {
            "Claimed" => Self::Claimed,
            "Releasing" => Self::Releasing,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for HfVolumeAttachmentState {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for HfVolumeAttachmentState {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for HfVolumeAttachmentState {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for HfVolumeAttachmentState {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for HfVolumeAttachmentState {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for HfVolumeAttachmentState {
    fn encode(&self) -> String {
        self.to_string()
    }
}
