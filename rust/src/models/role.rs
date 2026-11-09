// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Role {
    pub color: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub is_system: bool,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Role {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        is_system: bool,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            color: None,
            created_at,
            description: None,
            id,
            is_system,
            name: name.into(),
            organization_id,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Role {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("color")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("is_system")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("organization_id")?;
        let field_7 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            color: field_0,
            created_at: field_1,
            description: field_2,
            id: field_3,
            is_system: field_4,
            name: field_5,
            organization_id: field_6,
            updated_at: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Role {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "color", &self.color)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("is_system", &self.is_system)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Role {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Role {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
