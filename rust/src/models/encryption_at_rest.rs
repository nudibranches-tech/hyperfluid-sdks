// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// What Hyperfluid does about encryption at rest on a zone's new buckets. It
/// says what the platform adds, never what the disks do.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum EncryptionAtRest {
    PlatformSseS3,
    NotAddedByPlatform,
    ProviderManaged,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl EncryptionAtRest {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::PlatformSseS3 => "platform_sse_s3",
            Self::NotAddedByPlatform => "not_added_by_platform",
            Self::ProviderManaged => "provider_managed",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for EncryptionAtRest {
    fn from(value: &str) -> Self {
        match value {
            "platform_sse_s3" => Self::PlatformSseS3,
            "not_added_by_platform" => Self::NotAddedByPlatform,
            "provider_managed" => Self::ProviderManaged,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for EncryptionAtRest {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for EncryptionAtRest {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for EncryptionAtRest {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for EncryptionAtRest {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for EncryptionAtRest {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for EncryptionAtRest {
    fn encode(&self) -> String {
        self.to_string()
    }
}
