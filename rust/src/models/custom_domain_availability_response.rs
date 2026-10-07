// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    custom_domain_dns_record::CustomDomainDnsRecord, custom_domain_holder::CustomDomainHolder,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CustomDomainAvailabilityResponse {
    /// True when the FQDN is well-formed, unclaimed, and covered by a verified domain —
    /// i.e. assigning it now would succeed.
    pub available: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub dns_record: Option<CustomDomainDnsRecord>,

    /// The normalised FQDN the rest of the response describes.
    pub fqdn: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub holder: Option<CustomDomainHolder>,

    /// True when a `Verified` domain in this organization covers the FQDN.
    pub ownership_verified: bool,

    /// Why the FQDN cannot be used, when `available` is false.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub reason: Option<String>,

    /// Domain the organization needs to verify to use this FQDN, when it has not.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub required_apex: Option<String>,

    /// The verified domain covering the FQDN, when there is one.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub verified_by_apex: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomDomainAvailabilityResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(available: bool, fqdn: impl Into<String>, ownership_verified: bool) -> Self {
        Self {
            available,
            dns_record: None,
            fqdn: fqdn.into(),
            holder: None,
            ownership_verified,
            reason: None,
            required_apex: None,
            verified_by_apex: None,
            extra: serde_json::Map::new(),
        }
    }
}
