// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AirflowResponse {
    pub cpu_limit: Option<String>,

    pub cpu_request: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub dag_bucket: Option<String>,

    pub description: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub managed_postgresql_name: Option<String>,

    pub memory_limit: Option<String>,

    pub memory_request: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub runtime_image: Option<String>,

    pub service_account: Option<String>,

    pub slug: String,

    pub status: String,

    pub tags: Vec<String>,

    pub triggerer_enabled: bool,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub web_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        slug: impl Into<String>,
        status: impl Into<String>,
        tags: Vec<String>,
        triggerer_enabled: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            cpu_limit: None,
            cpu_request: None,
            created_at,
            dag_bucket: None,
            description: description.into(),
            harbor_id,
            id,
            managed_postgresql_name: None,
            memory_limit: None,
            memory_request: None,
            name: name.into(),
            organization_id,
            runtime_image: None,
            service_account: None,
            slug: slug.into(),
            status: status.into(),
            tags,
            triggerer_enabled,
            updated_at,
            web_url: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AirflowResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cpu_limit")?;
        let field_1 = fields.optional("cpu_request")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.optional("dag_bucket")?;
        let field_4 = fields.required("description")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.optional("managed_postgresql_name")?;
        let field_8 = fields.optional("memory_limit")?;
        let field_9 = fields.optional("memory_request")?;
        let field_10 = fields.required("name")?;
        let field_11 = fields.required("organization_id")?;
        let field_12 = fields.optional("runtime_image")?;
        let field_13 = fields.optional("service_account")?;
        let field_14 = fields.required("slug")?;
        let field_15 = fields.required("status")?;
        let field_16 = fields.required("tags")?;
        let field_17 = fields.required("triggerer_enabled")?;
        let field_18 = fields.required("updated_at")?;
        let field_19 = fields.optional("web_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu_limit: field_0,
            cpu_request: field_1,
            created_at: field_2,
            dag_bucket: field_3,
            description: field_4,
            harbor_id: field_5,
            id: field_6,
            managed_postgresql_name: field_7,
            memory_limit: field_8,
            memory_request: field_9,
            name: field_10,
            organization_id: field_11,
            runtime_image: field_12,
            service_account: field_13,
            slug: field_14,
            status: field_15,
            tags: field_16,
            triggerer_enabled: field_17,
            updated_at: field_18,
            web_url: field_19,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cpu_limit", &self.cpu_limit)?;
        crate::models::codec::put_some(out, "cpu_request", &self.cpu_request)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "dag_bucket", &self.dag_bucket)?;
        out.put("description", &self.description)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(
            out,
            "managed_postgresql_name",
            &self.managed_postgresql_name,
        )?;
        crate::models::codec::put_some(out, "memory_limit", &self.memory_limit)?;
        crate::models::codec::put_some(out, "memory_request", &self.memory_request)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        crate::models::codec::put_some(out, "service_account", &self.service_account)?;
        out.put("slug", &self.slug)?;
        out.put("status", &self.status)?;
        out.put("tags", &self.tags)?;
        out.put("triggerer_enabled", &self.triggerer_enabled)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "web_url", &self.web_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
