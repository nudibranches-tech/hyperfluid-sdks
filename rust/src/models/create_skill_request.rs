// this file is @generated
use super::skill_file_dto::SkillFileDto;

/// Add a skill to a registry.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateSkillRequest {
    /// Markdown body, without YAML front matter.
    pub content: String,

    /// One-line summary. The operator puts it in the rendered front matter, so
    /// it is what an agent reads when deciding whether to load the skill.
    pub description: Option<Option<String>>,

    /// Supporting files created with the skill. Defaults to none.
    pub files: Option<Vec<SkillFileDto>>,

    /// Slug, same rules as a registry name.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSkillRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            description: None,
            files: None,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `files`.
    #[must_use]
    pub fn files(mut self, files: impl Into<Vec<SkillFileDto>>) -> Self {
        self.files = Some(files.into());
        self
    }
}

impl crate::models::codec::Decode for CreateSkillRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.optional("files")?;
        let field_3 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            description: field_1,
            files: field_2,
            name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSkillRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "files", &self.files)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSkillRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSkillRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
