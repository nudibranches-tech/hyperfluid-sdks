// this file is @generated
use super::{egress_opening_source_dto::EgressOpeningSourceDto, egress_rule_dto::EgressRuleDto};

/// Destinations the platform opened for this organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressOpeningDto {
    pub description: Option<String>,

    pub platform_rule: String,

    pub required: bool,

    pub rules: Vec<EgressRuleDto>,

    pub source: EgressOpeningSourceDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressOpeningDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        platform_rule: impl Into<String>,
        required: bool,
        rules: Vec<EgressRuleDto>,
        source: impl Into<EgressOpeningSourceDto>,
    ) -> Self {
        Self {
            description: None,
            platform_rule: platform_rule.into(),
            required,
            rules,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressOpeningDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("description")?;
        let field_1 = fields.required("platform_rule")?;
        let field_2 = fields.required("required")?;
        let field_3 = fields.required("rules")?;
        let field_4 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            platform_rule: field_1,
            required: field_2,
            rules: field_3,
            source: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressOpeningDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("platform_rule", &self.platform_rule)?;
        out.put("required", &self.required)?;
        out.put("rules", &self.rules)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressOpeningDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressOpeningDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
