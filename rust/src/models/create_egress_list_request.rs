// this file is @generated
use super::egress_rule_dto::EgressRuleDto;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateEgressListRequest {
    /// Accept, in the same call, every item the platform offers (needs `organization_egress:review`).
    pub accept: Option<Option<bool>>,

    /// The kind of the resource the list is created with: the
    /// list is deleted with it unless something else attaches it.
    pub created_with_kind: Option<Option<String>>,

    pub created_with_name: Option<Option<String>>,

    pub description: Option<Option<String>>,

    pub display_name: Option<Option<String>>,

    /// Absent = off.
    pub inherit: Option<Option<bool>>,

    /// A DNS-1123 label of at most 50 characters; derived from `display_name` when absent.
    pub name: Option<Option<String>>,

    pub rules: Vec<EgressRuleDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateEgressListRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(rules: Vec<EgressRuleDto>) -> Self {
        Self {
            accept: None,
            created_with_kind: None,
            created_with_name: None,
            description: None,
            display_name: None,
            inherit: None,
            name: None,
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

    /// Sets `created_with_kind`.
    #[must_use]
    pub fn created_with_kind(mut self, created_with_kind: impl Into<String>) -> Self {
        self.created_with_kind = Some(Some(created_with_kind.into()));
        self
    }

    /// Sends `created_with_kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_created_with_kind(mut self) -> Self {
        self.created_with_kind = Some(None);
        self
    }

    /// Sets `created_with_name`.
    #[must_use]
    pub fn created_with_name(mut self, created_with_name: impl Into<String>) -> Self {
        self.created_with_name = Some(Some(created_with_name.into()));
        self
    }

    /// Sends `created_with_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_created_with_name(mut self) -> Self {
        self.created_with_name = Some(None);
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

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateEgressListRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("accept")?;
        let field_1 = fields.nullable("created_with_kind")?;
        let field_2 = fields.nullable("created_with_name")?;
        let field_3 = fields.nullable("description")?;
        let field_4 = fields.nullable("display_name")?;
        let field_5 = fields.nullable("inherit")?;
        let field_6 = fields.nullable("name")?;
        let field_7 = fields.required("rules")?;
        let rest = fields.rest()?;
        Ok(Self {
            accept: field_0,
            created_with_kind: field_1,
            created_with_name: field_2,
            description: field_3,
            display_name: field_4,
            inherit: field_5,
            name: field_6,
            rules: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateEgressListRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accept", &self.accept)?;
        crate::models::codec::put_some(out, "created_with_kind", &self.created_with_kind)?;
        crate::models::codec::put_some(out, "created_with_name", &self.created_with_name)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "inherit", &self.inherit)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("rules", &self.rules)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateEgressListRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateEgressListRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
