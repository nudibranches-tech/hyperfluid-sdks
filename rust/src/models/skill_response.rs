// this file is @generated

/// One skill of a registry, with its markdown body.
///
/// `content` is the body **only**: the YAML front matter (including the skill's
/// `name` and `description`) is composed by the operator when it renders the
/// file into the workstation, so a body that starts with `---` is rejected on
/// write.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SkillResponse {
    pub content: String,

    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    pub description: Option<String>,

    /// `null` for a skill of a platform registry — it has no row.
    pub id: Option<uuid::Uuid>,

    pub name: String,

    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkillResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            created_at: None,
            description: None,
            id: None,
            name: name.into(),
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SkillResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.optional("created_at")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.optional("id")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            created_at: field_1,
            description: field_2,
            id: field_3,
            name: field_4,
            updated_at: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SkillResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SkillResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SkillResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
