// this file is @generated
use super::egress_rule_dto::EgressRuleDto;

#[derive(Clone, Debug, PartialEq)]
pub struct UpdateEgressListRequest {
    pub accept: Option<Option<bool>>,

    pub description: Option<Option<String>>,

    pub display_name: Option<Option<String>>,

    pub inherit: Option<Option<bool>>,

    /// The `resource_version` of the list as read. When given and the list
    /// changed since, nothing is written: 409 `concurrent_write`. Absent,
    /// the replacement wins.
    pub resource_version: Option<Option<String>>,

    pub rules: Vec<EgressRuleDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateEgressListRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(rules: Vec<EgressRuleDto>) -> Self {
        Self {
            accept: None,
            description: None,
            display_name: None,
            inherit: None,
            resource_version: None,
            rules,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `accept`.
    #[must_use]
    pub fn accept(mut self, accept: impl Into<bool>) -> Self {
        self.accept = Some(Some(accept.into()));
        self
    }

    /// Sends `accept` as `null`, clearing it.
    #[must_use]
    pub fn clear_accept(mut self) -> Self {
        self.accept = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(Some(display_name.into()));
        self
    }

    /// Sends `display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_display_name(mut self) -> Self {
        self.display_name = Some(None);
        self
    }

    /// Sets `inherit`.
    #[must_use]
    pub fn inherit(mut self, inherit: impl Into<bool>) -> Self {
        self.inherit = Some(Some(inherit.into()));
        self
    }

    /// Sends `inherit` as `null`, clearing it.
    #[must_use]
    pub fn clear_inherit(mut self) -> Self {
        self.inherit = Some(None);
        self
    }

    /// Sets `resource_version`.
    #[must_use]
    pub fn resource_version(mut self, resource_version: impl Into<String>) -> Self {
        self.resource_version = Some(Some(resource_version.into()));
        self
    }

    /// Sends `resource_version` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_version(mut self) -> Self {
        self.resource_version = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateEgressListRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("accept")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("display_name")?;
        let field_3 = fields.nullable("inherit")?;
        let field_4 = fields.nullable("resource_version")?;
        let field_5 = fields.required("rules")?;
        let rest = fields.rest()?;
        Ok(Self {
            accept: field_0,
            description: field_1,
            display_name: field_2,
            inherit: field_3,
            resource_version: field_4,
            rules: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateEgressListRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accept", &self.accept)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "inherit", &self.inherit)?;
        crate::models::codec::put_some(out, "resource_version", &self.resource_version)?;
        out.put("rules", &self.rules)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateEgressListRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateEgressListRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
