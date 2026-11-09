// this file is @generated

/// A row of the permission catalog, as exposed to the management UI.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PermissionCatalogEntry {
    pub action: String,

    pub description: Option<String>,

    pub id: uuid::Uuid,

    /// `<resource_type>:<action>`, e.g. `secret:create`.
    pub key: String,

    pub resource_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PermissionCatalogEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        id: uuid::Uuid,
        key: impl Into<String>,
        resource_type: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            description: None,
            id,
            key: key.into(),
            resource_type: resource_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PermissionCatalogEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("key")?;
        let field_4 = fields.required("resource_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            description: field_1,
            id: field_2,
            key: field_3,
            resource_type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PermissionCatalogEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("key", &self.key)?;
        out.put("resource_type", &self.resource_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PermissionCatalogEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PermissionCatalogEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
