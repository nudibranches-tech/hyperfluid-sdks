// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AppTemplateResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// Retired version: existing instances keep it, new ones are refused.
    pub deprecated: Option<bool>,

    pub description: Option<String>,

    pub display_name: Option<String>,

    pub icon: Option<String>,

    pub id: uuid::Uuid,

    pub license: Option<String>,

    pub maintainer: Option<String>,

    pub name: String,

    /// Run-once: at most one instance of this template may exist per environment.
    pub singleton: bool,

    pub source_url: Option<String>,

    pub spec: serde_json::Value,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppTemplateResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        name: impl Into<String>,
        singleton: bool,
        spec: serde_json::Value,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            deprecated: None,
            description: None,
            display_name: None,
            icon: None,
            id,
            license: None,
            maintainer: None,
            name: name.into(),
            singleton,
            source_url: None,
            spec,
            tags,
            updated_at,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AppTemplateResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("deprecated")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.optional("display_name")?;
        let field_4 = fields.optional("icon")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.optional("license")?;
        let field_7 = fields.optional("maintainer")?;
        let field_8 = fields.required("name")?;
        let field_9 = fields.required("singleton")?;
        let field_10 = fields.optional("source_url")?;
        let field_11 = fields.required("spec")?;
        let field_12 = fields.required("tags")?;
        let field_13 = fields.required("updated_at")?;
        let field_14 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            deprecated: field_1,
            description: field_2,
            display_name: field_3,
            icon: field_4,
            id: field_5,
            license: field_6,
            maintainer: field_7,
            name: field_8,
            singleton: field_9,
            source_url: field_10,
            spec: field_11,
            tags: field_12,
            updated_at: field_13,
            version: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AppTemplateResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "deprecated", &self.deprecated)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "icon", &self.icon)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "license", &self.license)?;
        crate::models::codec::put_some(out, "maintainer", &self.maintainer)?;
        out.put("name", &self.name)?;
        out.put("singleton", &self.singleton)?;
        crate::models::codec::put_some(out, "source_url", &self.source_url)?;
        out.put("spec", &self.spec)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AppTemplateResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AppTemplateResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
