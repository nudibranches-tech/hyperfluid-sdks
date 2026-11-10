// this file is @generated

/// One fully-resolved effective permission for a principal: a permission the
/// principal can exercise — directly, expanded from a role bundle, or inherited
/// through a group — together with the scope it applies at and its effect. This
/// is the exact projection the OPA enforcement reads, filtered to one subject,
/// so the "resolved access" preview can never drift from what is enforced.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResolvedGrant {
    /// `true` when the grant carries a principal-attribute condition, so the
    /// effective access is conditional rather than unconditional.
    pub conditional: bool,

    /// `"allow"` | `"deny"`.
    pub effect: String,

    /// `resource:action` permission key.
    pub permission_key: String,

    /// Scope key within the family (a harbor slug, a folder path, or a `*`
    /// wildcard); `None` with `resource_type` = organization-wide.
    pub resource_id: Option<String>,

    /// Resource family the scope targets; `None` = organization-wide.
    pub resource_type: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResolvedGrant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        conditional: bool,
        effect: impl Into<String>,
        permission_key: impl Into<String>,
    ) -> Self {
        Self {
            conditional,
            effect: effect.into(),
            permission_key: permission_key.into(),
            resource_id: None,
            resource_type: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResolvedGrant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("conditional")?;
        let field_1 = fields.required("effect")?;
        let field_2 = fields.required("permission_key")?;
        let field_3 = fields.optional("resource_id")?;
        let field_4 = fields.optional("resource_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            conditional: field_0,
            effect: field_1,
            permission_key: field_2,
            resource_id: field_3,
            resource_type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResolvedGrant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("conditional", &self.conditional)?;
        out.put("effect", &self.effect)?;
        out.put("permission_key", &self.permission_key)?;
        crate::models::codec::put_some(out, "resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "resource_type", &self.resource_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResolvedGrant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResolvedGrant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
