// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlUserResponse {
    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub managed_postgresql_id: uuid::Uuid,

    pub observed_permission_level: Option<String>,

    pub organization_id: uuid::Uuid,

    pub permission_level: String,

    pub phase: Option<String>,

    pub slug: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlUserResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        permission_level: impl Into<String>,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            conditions: None,
            created_at,
            description: None,
            id,
            managed_postgresql_id,
            observed_permission_level: None,
            organization_id,
            permission_level: permission_level.into(),
            phase: None,
            slug: slug.into(),
            tags,
            updated_at,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlUserResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("conditions")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("managed_postgresql_id")?;
        let field_5 = fields.optional("observed_permission_level")?;
        let field_6 = fields.required("organization_id")?;
        let field_7 = fields.required("permission_level")?;
        let field_8 = fields.optional("phase")?;
        let field_9 = fields.required("slug")?;
        let field_10 = fields.required("tags")?;
        let field_11 = fields.required("updated_at")?;
        let field_12 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            conditions: field_0,
            created_at: field_1,
            description: field_2,
            id: field_3,
            managed_postgresql_id: field_4,
            observed_permission_level: field_5,
            organization_id: field_6,
            permission_level: field_7,
            phase: field_8,
            slug: field_9,
            tags: field_10,
            updated_at: field_11,
            username: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlUserResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("managed_postgresql_id", &self.managed_postgresql_id)?;
        crate::models::codec::put_some(
            out,
            "observed_permission_level",
            &self.observed_permission_level,
        )?;
        out.put("organization_id", &self.organization_id)?;
        out.put("permission_level", &self.permission_level)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("slug", &self.slug)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlUserResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlUserResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
