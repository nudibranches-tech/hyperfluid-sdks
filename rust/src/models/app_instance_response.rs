// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AppInstanceResponse {
    pub components: serde_json::Value,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub parameters: serde_json::Value,

    pub phase: String,

    pub slug: String,

    pub tags: Vec<String>,

    pub template_name: String,

    pub template_version: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppInstanceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        components: serde_json::Value,
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        parameters: serde_json::Value,
        phase: impl Into<String>,
        slug: impl Into<String>,
        tags: Vec<String>,
        template_name: impl Into<String>,
        template_version: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            components,
            created_at,
            description: None,
            harbor_id,
            id,
            name: name.into(),
            organization_id,
            parameters,
            phase: phase.into(),
            slug: slug.into(),
            tags,
            template_name: template_name.into(),
            template_version: template_version.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AppInstanceResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("components")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("organization_id")?;
        let field_7 = fields.required("parameters")?;
        let field_8 = fields.required("phase")?;
        let field_9 = fields.required("slug")?;
        let field_10 = fields.required("tags")?;
        let field_11 = fields.required("template_name")?;
        let field_12 = fields.required("template_version")?;
        let field_13 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            components: field_0,
            created_at: field_1,
            description: field_2,
            harbor_id: field_3,
            id: field_4,
            name: field_5,
            organization_id: field_6,
            parameters: field_7,
            phase: field_8,
            slug: field_9,
            tags: field_10,
            template_name: field_11,
            template_version: field_12,
            updated_at: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AppInstanceResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("components", &self.components)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("parameters", &self.parameters)?;
        out.put("phase", &self.phase)?;
        out.put("slug", &self.slug)?;
        out.put("tags", &self.tags)?;
        out.put("template_name", &self.template_name)?;
        out.put("template_version", &self.template_version)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AppInstanceResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AppInstanceResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
