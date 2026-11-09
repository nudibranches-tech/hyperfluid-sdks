// this file is @generated
use super::create_skill_request::CreateSkillRequest;

/// Create a harbor registry, optionally with its first skills in the same call.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateSkillRegistryRequest {
    /// Pre-check this registry in the workstation create wizard.
    pub auto_attach: Option<bool>,

    pub description: Option<Option<String>>,

    pub display_name: Option<Option<String>>,

    /// Slug: `[a-z0-9][a-z0-9-]*`, at most 63 characters, and never containing
    /// `--` (that pair separates registry from skill in the in-pod directory
    /// name, so it must not appear inside either half).
    pub name: String,

    /// `REGISTRY.md` content.
    pub root_doc: Option<Option<String>>,

    /// Skills created together with the registry. A registry with only a root
    /// doc is valid, so this may be empty.
    pub skills: Option<Vec<CreateSkillRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSkillRegistryRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            auto_attach: None,
            description: None,
            display_name: None,
            name: name.into(),
            root_doc: None,
            skills: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `auto_attach`.
    #[must_use]
    pub fn auto_attach(mut self, auto_attach: impl Into<bool>) -> Self {
        self.auto_attach = Some(auto_attach.into());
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

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(Some(display_name.into()));
        self
    }

    /// Sends `display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_display_name(mut self) -> Self {
        self.display_name = Some(None);
        self
    }

    /// Sets `root_doc`.
    #[must_use]
    pub fn root_doc(mut self, root_doc: impl Into<String>) -> Self {
        self.root_doc = Some(Some(root_doc.into()));
        self
    }

    /// Sends `root_doc` as `null`, clearing it.
    #[must_use]
    pub fn clear_root_doc(mut self) -> Self {
        self.root_doc = Some(None);
        self
    }

    /// Sets `skills`.
    #[must_use]
    pub fn skills(mut self, skills: impl Into<Vec<CreateSkillRequest>>) -> Self {
        self.skills = Some(skills.into());
        self
    }
}

impl crate::models::codec::Decode for CreateSkillRegistryRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("auto_attach")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("display_name")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.nullable("root_doc")?;
        let field_5 = fields.optional("skills")?;
        let rest = fields.rest()?;
        Ok(Self {
            auto_attach: field_0,
            description: field_1,
            display_name: field_2,
            name: field_3,
            root_doc: field_4,
            skills: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSkillRegistryRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "auto_attach", &self.auto_attach)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "root_doc", &self.root_doc)?;
        crate::models::codec::put_some(out, "skills", &self.skills)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSkillRegistryRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSkillRegistryRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
