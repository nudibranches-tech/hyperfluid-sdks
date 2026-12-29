// this file is @generated
use super::egress_rule_dto::EgressRuleDto;

/// Destinations the platform requires on every workload of the organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressRequiredRuleDto {
    pub description: Option<String>,

    pub platform_rule: String,

    pub rules: Vec<EgressRuleDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressRequiredRuleDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(platform_rule: impl Into<String>, rules: Vec<EgressRuleDto>) -> Self {
        Self {
            description: None,
            platform_rule: platform_rule.into(),
            rules,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressRequiredRuleDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("description")?;
        let field_1 = fields.required("platform_rule")?;
        let field_2 = fields.required("rules")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            platform_rule: field_1,
            rules: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressRequiredRuleDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("platform_rule", &self.platform_rule)?;
        out.put("rules", &self.rules)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressRequiredRuleDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressRequiredRuleDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
