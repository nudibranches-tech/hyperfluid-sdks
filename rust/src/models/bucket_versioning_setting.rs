// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a bucket's versioning may be set to. It cannot go back to
/// `unversioned`: an S3 bucket's versioning is suspended, never removed.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BucketVersioningSetting {
    Enabled,
    Suspended,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BucketVersioningSetting {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Enabled => "enabled",
            Self::Suspended => "suspended",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BucketVersioningSetting {
    fn from(value: &str) -> Self {
        match value {
            "enabled" => Self::Enabled,
            "suspended" => Self::Suspended,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BucketVersioningSetting {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BucketVersioningSetting {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BucketVersioningSetting {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BucketVersioningSetting {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BucketVersioningSetting {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BucketVersioningSetting {
    fn encode(&self) -> String {
        self.to_string()
    }
}
