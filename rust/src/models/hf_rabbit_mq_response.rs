// this file is @generated
use super::rabbit_mq_plugin::RabbitMqPlugin;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HfRabbitMqResponse {
    pub amqp_port: Option<i32>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub harbor_id: uuid::Uuid,

    pub host: Option<String>,

    pub id: uuid::Uuid,

    /// Pinned image; absent when the broker tracks the platform default.
    pub image: Option<String>,

    pub management_port: Option<i32>,

    pub message: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub phase: Option<String>,

    pub plugins: Vec<RabbitMqPlugin>,

    pub ready_replicas: Option<i32>,

    /// Pinned node count; absent when the user did not set it.
    pub replicas: Option<i32>,

    pub slug: String,

    /// Pinned volume size; absent when the user did not set it.
    pub storage: Option<String>,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfRabbitMqResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        plugins: Vec<RabbitMqPlugin>,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            amqp_port: None,
            created_at,
            description: None,
            harbor_id,
            host: None,
            id,
            image: None,
            management_port: None,
            message: None,
            name: name.into(),
            organization_id,
            phase: None,
            plugins,
            ready_replicas: None,
            replicas: None,
            slug: slug.into(),
            storage: None,
            tags,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HfRabbitMqResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("amqp_port")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.optional("host")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.optional("image")?;
        let field_7 = fields.optional("management_port")?;
        let field_8 = fields.optional("message")?;
        let field_9 = fields.required("name")?;
        let field_10 = fields.required("organization_id")?;
        let field_11 = fields.optional("phase")?;
        let field_12 = fields.required("plugins")?;
        let field_13 = fields.optional("ready_replicas")?;
        let field_14 = fields.optional("replicas")?;
        let field_15 = fields.required("slug")?;
        let field_16 = fields.optional("storage")?;
        let field_17 = fields.required("tags")?;
        let field_18 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            amqp_port: field_0,
            created_at: field_1,
            description: field_2,
            harbor_id: field_3,
            host: field_4,
            id: field_5,
            image: field_6,
            management_port: field_7,
            message: field_8,
            name: field_9,
            organization_id: field_10,
            phase: field_11,
            plugins: field_12,
            ready_replicas: field_13,
            replicas: field_14,
            slug: field_15,
            storage: field_16,
            tags: field_17,
            updated_at: field_18,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HfRabbitMqResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "amqp_port", &self.amqp_port)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "host", &self.host)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        crate::models::codec::put_some(out, "management_port", &self.management_port)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("plugins", &self.plugins)?;
        crate::models::codec::put_some(out, "ready_replicas", &self.ready_replicas)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "storage", &self.storage)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HfRabbitMqResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HfRabbitMqResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
