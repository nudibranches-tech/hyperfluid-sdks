// this file is @generated
use super::egress_rule_dto::EgressRuleDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressOfferDto {
    pub applied: bool,

    pub description: Option<String>,

    pub platform_rule: String,

    pub rules: Vec<EgressRuleDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressOfferDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(applied: bool, platform_rule: impl Into<String>, rules: Vec<EgressRuleDto>) -> Self {
        Self {
            applied,
            description: None,
            platform_rule: platform_rule.into(),
            rules,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressOfferDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("applied")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("platform_rule")?;
        let field_3 = fields.required("rules")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied: field_0,
            description: field_1,
            platform_rule: field_2,
            rules: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressOfferDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("applied", &self.applied)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("platform_rule", &self.platform_rule)?;
        out.put("rules", &self.rules)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressOfferDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressOfferDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
