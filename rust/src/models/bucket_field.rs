// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which fact about a bucket an environment variable receives.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BucketField {
    Endpoint,
    EndpointHost,
    UseTls,
    Bucket,
    AccessKeyId,
    SecretAccessKey,
    Region,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BucketField {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Endpoint => "endpoint",
            Self::EndpointHost => "endpointHost",
            Self::UseTls => "useTls",
            Self::Bucket => "bucket",
            Self::AccessKeyId => "accessKeyId",
            Self::SecretAccessKey => "secretAccessKey",
            Self::Region => "region",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BucketField {
    fn from(value: &str) -> Self {
        match value {
            "endpoint" => Self::Endpoint,
            "endpointHost" => Self::EndpointHost,
            "useTls" => Self::UseTls,
            "bucket" => Self::Bucket,
            "accessKeyId" => Self::AccessKeyId,
            "secretAccessKey" => Self::SecretAccessKey,
            "region" => Self::Region,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BucketField {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BucketField {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BucketField {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BucketField {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BucketField {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BucketField {
    fn encode(&self) -> String {
        self.to_string()
    }
}
