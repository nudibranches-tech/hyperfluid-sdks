// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What a versioning write asks for. `unset` is the escape door of a
/// versioning the backend never held (a create-time setting the zone
/// refused): it removes the setting, and is refused once the backend holds
/// versioning or the bucket is under Object Lock.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BucketVersioningRequestStatus {
    Enabled,
    Suspended,
    Unset,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BucketVersioningRequestStatus {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Enabled => "enabled",
            Self::Suspended => "suspended",
            Self::Unset => "unset",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BucketVersioningRequestStatus {
    fn from(value: &str) -> Self {
        match value {
            "enabled" => Self::Enabled,
            "suspended" => Self::Suspended,
            "unset" => Self::Unset,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BucketVersioningRequestStatus {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BucketVersioningRequestStatus {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BucketVersioningRequestStatus {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BucketVersioningRequestStatus {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BucketVersioningRequestStatus {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BucketVersioningRequestStatus {
    fn encode(&self) -> String {
        self.to_string()
    }
}
