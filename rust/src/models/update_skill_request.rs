// this file is @generated
use super::skill_file_dto::SkillFileDto;

/// Patch a skill. `name` is absent by design — it is immutable (it is the
/// ConfigMap key and half of the `<registry>--<skill>` identity agents resolve
/// skills by).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateSkillRequest {
    /// Replaces the body when present. Never cleared: a skill with no body is
    /// not a skill.
    pub content: Option<Option<String>>,

    /// Empty string clears it.
    pub description: Option<Option<String>>,

    /// Absent keeps the stored supporting files. Present REPLACES the whole set
    /// (an empty list removes them all).
    pub files: Option<Option<Vec<SkillFileDto>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateSkillRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            content: None,
            description: None,
            files: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `content`.
    #[must_use]
    pub fn content(mut self, content: impl Into<String>) -> Self {
        self.content = Some(Some(content.into()));
        self
    }

    /// Sends `content` as `null`, clearing it.
    #[must_use]
    pub fn clear_content(mut self) -> Self {
        self.content = Some(None);
        self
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
        self.files = Some(Some(files.into()));
        self
    }

    /// Sends `files` as `null`, clearing it.
    #[must_use]
    pub fn clear_files(mut self) -> Self {
        self.files = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateSkillRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("content")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("files")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            description: field_1,
            files: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateSkillRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "content", &self.content)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "files", &self.files)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateSkillRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateSkillRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
