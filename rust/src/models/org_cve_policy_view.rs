// this file is @generated
use super::{cve_platform_policy::CvePlatformPolicy, cve_rule::CveRule};

/// An organization's view: what applies to it, and its own rules.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgCvePolicyView {
    /// The organization's own rules (it can only add to the platform's).
    pub organization_rules: Vec<CveRule>,

    pub platform: CvePlatformPolicy,

    /// Preset + platform custom rules (read-only for the organization).
    pub platform_rules: Vec<CveRule>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgCvePolicyView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        organization_rules: Vec<CveRule>,
        platform: CvePlatformPolicy,
        platform_rules: Vec<CveRule>,
    ) -> Self {
        Self {
            organization_rules,
            platform,
            platform_rules,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgCvePolicyView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("organization_rules")?;
        let field_1 = fields.required("platform")?;
        let field_2 = fields.required("platform_rules")?;
        let rest = fields.rest()?;
        Ok(Self {
            organization_rules: field_0,
            platform: field_1,
            platform_rules: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgCvePolicyView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("organization_rules", &self.organization_rules)?;
        out.put("platform", &self.platform)?;
        out.put("platform_rules", &self.platform_rules)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgCvePolicyView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgCvePolicyView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
