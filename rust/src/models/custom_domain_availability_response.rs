// this file is @generated
use super::{
    custom_domain_dns_record::CustomDomainDnsRecord, custom_domain_holder::CustomDomainHolder,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CustomDomainAvailabilityResponse {
    /// True when the FQDN is well-formed, unclaimed, and covered by a verified domain —
    /// i.e. assigning it now would succeed.
    pub available: bool,

    pub dns_record: Option<CustomDomainDnsRecord>,

    /// The normalised FQDN the rest of the response describes.
    pub fqdn: String,

    pub holder: Option<CustomDomainHolder>,

    /// True when a `Verified` domain in this organization covers the FQDN.
    pub ownership_verified: bool,

    /// Why the FQDN cannot be used, when `available` is false.
    pub reason: Option<String>,

    /// Domain the organization needs to verify to use this FQDN, when it has not.
    pub required_apex: Option<String>,

    /// The verified domain covering the FQDN, when there is one.
    pub verified_by_apex: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for CustomDomainAvailabilityResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.optional("dns_record")?;
        let field_2 = fields.required("fqdn")?;
        let field_3 = fields.optional("holder")?;
        let field_4 = fields.required("ownership_verified")?;
        let field_5 = fields.optional("reason")?;
        let field_6 = fields.optional("required_apex")?;
        let field_7 = fields.optional("verified_by_apex")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            dns_record: field_1,
            fqdn: field_2,
            holder: field_3,
            ownership_verified: field_4,
            reason: field_5,
            required_apex: field_6,
            verified_by_apex: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomDomainAvailabilityResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        crate::models::codec::put_some(out, "dns_record", &self.dns_record)?;
        out.put("fqdn", &self.fqdn)?;
        crate::models::codec::put_some(out, "holder", &self.holder)?;
        out.put("ownership_verified", &self.ownership_verified)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "required_apex", &self.required_apex)?;
        crate::models::codec::put_some(out, "verified_by_apex", &self.verified_by_apex)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomDomainAvailabilityResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomDomainAvailabilityResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
