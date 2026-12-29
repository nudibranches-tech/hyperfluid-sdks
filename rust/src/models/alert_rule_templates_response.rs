// this file is @generated
use super::alert_rule_template_dto::AlertRuleTemplateDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AlertRuleTemplatesResponse {
    pub templates: Vec<AlertRuleTemplateDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertRuleTemplatesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(templates: Vec<AlertRuleTemplateDto>) -> Self {
        Self {
            templates,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AlertRuleTemplatesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("templates")?;
        let rest = fields.rest()?;
        Ok(Self {
            templates: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AlertRuleTemplatesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("templates", &self.templates)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AlertRuleTemplatesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AlertRuleTemplatesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
