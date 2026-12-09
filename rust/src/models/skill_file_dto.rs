// this file is @generated

/// A supporting file of a skill, such as `resources/container_app.md`. It lands
/// next to `SKILL.md` in the skill directory inside the workstation.
#[derive(Clone, Debug, PartialEq)]
pub struct SkillFileDto {
    /// The file's text, at most 48 KiB.
    pub content: String,

    /// Path relative to the skill directory: at most 3 `/`-separated segments,
    /// each starting and ending with a letter or digit and made of letters,
    /// digits, `.`, `_` and `-` (no `__`). `SKILL.md` is reserved.
    pub path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SkillFileDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, path: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            path: path.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SkillFileDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.required("path")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            path: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SkillFileDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        out.put("path", &self.path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SkillFileDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SkillFileDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
