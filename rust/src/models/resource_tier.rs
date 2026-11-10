// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Predefined resource tiers for container apps.
///
/// A tier sells ONE number — `entitlement_cpu_millis`, what the customer
/// buys and is billed for (ADR-0012 `requests × replicas`... except since
/// #3628 the *billed* request is no longer the *scheduled* request: see
/// below). `request`/`limit`/`bonus` are all DERIVED from it via
/// [`CaasTierConfig`]'s ratios, never a hand-written per-tier pair:
///
/// ```text
/// vCPU sold  =  what the customer picks       ->  quota, invoice
///   request  =  reserved_ratio of sold        ->  scheduler, density
///   limit    =  max(limit_ratio * sold,
///                    limit_floor_millis)      ->  ceiling, burst given away
/// ```
///
/// The ratios are PLATFORM configuration ([`CaasTierConfig`]), not code —
/// they were measured on one cluster (chimera / `hyperfluid.cloud`) and must
/// not silently apply to every deployment this image ships to. Every method
/// below that derives request/limit/bonus takes the deployment's
/// `CaasTierConfig` explicitly rather than reading a hardcoded constant.
///
/// Memory limits are always equal to memory requests — RAM does not get the
/// ceiling's gift (it is incompressible; granting headroom above the
/// reservation would make the pod evictable under pressure).
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum ResourceTier {
    Nano,
    Micro,
    Small,
    Medium,
    Large,
    Xlarge,
    Value2xlarge,
    Value4xlarge,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl ResourceTier {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Nano => "nano",
            Self::Micro => "micro",
            Self::Small => "small",
            Self::Medium => "medium",
            Self::Large => "large",
            Self::Xlarge => "xlarge",
            Self::Value2xlarge => "2xlarge",
            Self::Value4xlarge => "4xlarge",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for ResourceTier {
    fn from(value: &str) -> Self {
        match value {
            "nano" => Self::Nano,
            "micro" => Self::Micro,
            "small" => Self::Small,
            "medium" => Self::Medium,
            "large" => Self::Large,
            "xlarge" => Self::Xlarge,
            "2xlarge" => Self::Value2xlarge,
            "4xlarge" => Self::Value4xlarge,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for ResourceTier {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for ResourceTier {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for ResourceTier {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for ResourceTier {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for ResourceTier {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for ResourceTier {
    fn encode(&self) -> String {
        self.to_string()
    }
}
