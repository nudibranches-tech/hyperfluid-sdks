// this file is @generated
use super::{
    inference_rule_view::InferenceRuleView,
    tag_certification_requirement::TagCertificationRequirement,
};

/// The organization's inference routing rules, with what a new value must respect.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InferenceRulesView {
    /// Whether federation is enabled on this installation. Off, the rules govern nothing and
    /// cannot be set.
    pub available: bool,

    /// The certifications an organization may require: those the platform asserts on a site or
    /// names in a routing policy.
    pub known_certifications: Vec<String>,

    /// Certifications the platform requires of every organization (the rule's platform default):
    /// the organization's list keeps them.
    pub platform_certifications: Vec<String>,

    /// The four rules, in dependency order.
    pub rules: Vec<InferenceRuleView>,

    /// The platform tag vocabulary: which certifications each tag demands.
    pub tag_requirements: Vec<TagCertificationRequirement>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InferenceRulesView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        known_certifications: Vec<String>,
        platform_certifications: Vec<String>,
        rules: Vec<InferenceRuleView>,
        tag_requirements: Vec<TagCertificationRequirement>,
    ) -> Self {
        Self {
            available,
            known_certifications,
            platform_certifications,
            rules,
            tag_requirements,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InferenceRulesView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.required("known_certifications")?;
        let field_2 = fields.required("platform_certifications")?;
        let field_3 = fields.required("rules")?;
        let field_4 = fields.required("tag_requirements")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            known_certifications: field_1,
            platform_certifications: field_2,
            rules: field_3,
            tag_requirements: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InferenceRulesView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        out.put("known_certifications", &self.known_certifications)?;
        out.put("platform_certifications", &self.platform_certifications)?;
        out.put("rules", &self.rules)?;
        out.put("tag_requirements", &self.tag_requirements)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InferenceRulesView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InferenceRulesView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
