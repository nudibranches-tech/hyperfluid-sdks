// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegistryProjectResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub name: String,

    pub registry_id: uuid::Uuid,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryProjectResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        name: impl Into<String>,
        registry_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            description: None,
            id,
            name: name.into(),
            registry_id,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegistryProjectResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("registry_id")?;
        let field_5 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            description: field_1,
            id: field_2,
            name: field_3,
            registry_id: field_4,
            updated_at: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegistryProjectResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("registry_id", &self.registry_id)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegistryProjectResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegistryProjectResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
