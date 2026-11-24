// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Why an option cannot be set on a bucket of a zone: one enum for every
/// option, shared by the zone listing, the create refusals and the bucket
/// doors (the versioning door's answer included).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum BucketOptionUnavailable {
    BackendUnsupported,
    GatewayRelease,
    CapabilitiesUnknown,
    RequiresVersioning,
    NotProvenOnDriver,
    AuditDisabled,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl BucketOptionUnavailable {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::BackendUnsupported => "backend_unsupported",
            Self::GatewayRelease => "gateway_release",
            Self::CapabilitiesUnknown => "capabilities_unknown",
            Self::RequiresVersioning => "requires_versioning",
            Self::NotProvenOnDriver => "not_proven_on_driver",
            Self::AuditDisabled => "audit_disabled",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for BucketOptionUnavailable {
    fn from(value: &str) -> Self {
        match value {
            "backend_unsupported" => Self::BackendUnsupported,
            "gateway_release" => Self::GatewayRelease,
            "capabilities_unknown" => Self::CapabilitiesUnknown,
            "requires_versioning" => Self::RequiresVersioning,
            "not_proven_on_driver" => Self::NotProvenOnDriver,
            "audit_disabled" => Self::AuditDisabled,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for BucketOptionUnavailable {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for BucketOptionUnavailable {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for BucketOptionUnavailable {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for BucketOptionUnavailable {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for BucketOptionUnavailable {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for BucketOptionUnavailable {
    fn encode(&self) -> String {
        self.to_string()
    }
}
