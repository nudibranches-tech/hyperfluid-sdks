// this file is @generated
use super::{comparator::Comparator, resource_kind::ResourceKind};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AlertRuleTemplateDto {
    pub comparator: Comparator,

    pub default_critical: Option<f64>,

    pub default_for_seconds: i32,

    pub default_warning: Option<f64>,

    pub description: String,

    pub id: String,

    /// The catalog panel the rule watches (`GET .../alerting/alertable-panels`).
    pub panel_id: String,

    pub resource_kind: ResourceKind,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertRuleTemplateDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        comparator: impl Into<Comparator>,
        default_for_seconds: i32,
        description: impl Into<String>,
        id: impl Into<String>,
        panel_id: impl Into<String>,
        resource_kind: impl Into<ResourceKind>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            comparator: comparator.into(),
            default_critical: None,
            default_for_seconds,
            default_warning: None,
            description: description.into(),
            id: id.into(),
            panel_id: panel_id.into(),
            resource_kind: resource_kind.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AlertRuleTemplateDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("comparator")?;
        let field_1 = fields.optional("default_critical")?;
        let field_2 = fields.required("default_for_seconds")?;
        let field_3 = fields.optional("default_warning")?;
        let field_4 = fields.required("description")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("panel_id")?;
        let field_7 = fields.required("resource_kind")?;
        let field_8 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            comparator: field_0,
            default_critical: field_1,
            default_for_seconds: field_2,
            default_warning: field_3,
            description: field_4,
            id: field_5,
            panel_id: field_6,
            resource_kind: field_7,
            title: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AlertRuleTemplateDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("comparator", &self.comparator)?;
        crate::models::codec::put_some(out, "default_critical", &self.default_critical)?;
        out.put("default_for_seconds", &self.default_for_seconds)?;
        crate::models::codec::put_some(out, "default_warning", &self.default_warning)?;
        out.put("description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("panel_id", &self.panel_id)?;
        out.put("resource_kind", &self.resource_kind)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AlertRuleTemplateDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AlertRuleTemplateDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
