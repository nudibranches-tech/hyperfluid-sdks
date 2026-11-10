// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HfKeyValueCacheResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub credentials_secret_name: Option<String>,

    pub description: Option<String>,

    pub harbor_id: uuid::Uuid,

    pub host: Option<String>,

    pub id: uuid::Uuid,

    pub image: String,

    pub maxmemory: Option<String>,

    pub maxmemory_policy: Option<String>,

    pub message: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub phase: Option<String>,

    pub port: Option<i32>,

    pub slug: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfKeyValueCacheResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        image: impl Into<String>,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            credentials_secret_name: None,
            description: None,
            harbor_id,
            host: None,
            id,
            image: image.into(),
            maxmemory: None,
            maxmemory_policy: None,
            message: None,
            name: name.into(),
            organization_id,
            phase: None,
            port: None,
            slug: slug.into(),
            tags,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HfKeyValueCacheResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("credentials_secret_name")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.optional("host")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("image")?;
        let field_7 = fields.optional("maxmemory")?;
        let field_8 = fields.optional("maxmemory_policy")?;
        let field_9 = fields.optional("message")?;
        let field_10 = fields.required("name")?;
        let field_11 = fields.required("organization_id")?;
        let field_12 = fields.optional("phase")?;
        let field_13 = fields.optional("port")?;
        let field_14 = fields.required("slug")?;
        let field_15 = fields.required("tags")?;
        let field_16 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            credentials_secret_name: field_1,
            description: field_2,
            harbor_id: field_3,
            host: field_4,
            id: field_5,
            image: field_6,
            maxmemory: field_7,
            maxmemory_policy: field_8,
            message: field_9,
            name: field_10,
            organization_id: field_11,
            phase: field_12,
            port: field_13,
            slug: field_14,
            tags: field_15,
            updated_at: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HfKeyValueCacheResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(
            out,
            "credentials_secret_name",
            &self.credentials_secret_name,
        )?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "host", &self.host)?;
        out.put("id", &self.id)?;
        out.put("image", &self.image)?;
        crate::models::codec::put_some(out, "maxmemory", &self.maxmemory)?;
        crate::models::codec::put_some(out, "maxmemory_policy", &self.maxmemory_policy)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        out.put("slug", &self.slug)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HfKeyValueCacheResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HfKeyValueCacheResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
