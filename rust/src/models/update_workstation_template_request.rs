// this file is @generated
use super::workstation_tool_dto::WorkstationToolDto;

/// Request body for updating an existing workstation template.
/// All fields are optional: absent fields leave the existing value unchanged.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateWorkstationTemplateRequest {
    pub base_image: Option<Option<String>>,

    pub description: Option<Option<String>>,

    pub display_name: Option<Option<String>>,

    pub icon: Option<Option<String>>,

    pub language: Option<Option<String>>,

    /// Send an empty string `""` to clear the explicit script and fall back to
    /// the tooling-generated one. Absent = do not change the script.
    pub script: Option<Option<String>>,

    /// Replaces the tooling list. When provided (with no `script`), triggers
    /// script regeneration from the new tooling.
    pub tooling: Option<Option<Vec<WorkstationToolDto>>>,

    pub version: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateWorkstationTemplateRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            base_image: None,
            description: None,
            display_name: None,
            icon: None,
            language: None,
            script: None,
            tooling: None,
            version: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_image`.
    #[must_use]
    pub fn base_image(mut self, base_image: impl Into<String>) -> Self {
        self.base_image = Some(Some(base_image.into()));
        self
    }

    /// Sends `base_image` as `null`, clearing it.
    #[must_use]
    pub fn clear_base_image(mut self) -> Self {
        self.base_image = Some(None);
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

    /// Sets `icon`.
    #[must_use]
    pub fn icon(mut self, icon: impl Into<String>) -> Self {
        self.icon = Some(Some(icon.into()));
        self
    }

    /// Sends `icon` as `null`, clearing it.
    #[must_use]
    pub fn clear_icon(mut self) -> Self {
        self.icon = Some(None);
        self
    }

    /// Sets `language`.
    #[must_use]
    pub fn language(mut self, language: impl Into<String>) -> Self {
        self.language = Some(Some(language.into()));
        self
    }

    /// Sends `language` as `null`, clearing it.
    #[must_use]
    pub fn clear_language(mut self) -> Self {
        self.language = Some(None);
        self
    }

    /// Sets `script`.
    #[must_use]
    pub fn script(mut self, script: impl Into<String>) -> Self {
        self.script = Some(Some(script.into()));
        self
    }

    /// Sends `script` as `null`, clearing it.
    #[must_use]
    pub fn clear_script(mut self) -> Self {
        self.script = Some(None);
        self
    }

    /// Sets `tooling`.
    #[must_use]
    pub fn tooling(mut self, tooling: impl Into<Vec<WorkstationToolDto>>) -> Self {
        self.tooling = Some(Some(tooling.into()));
        self
    }

    /// Sends `tooling` as `null`, clearing it.
    #[must_use]
    pub fn clear_tooling(mut self) -> Self {
        self.tooling = Some(None);
        self
    }

    /// Sets `version`.
    #[must_use]
    pub fn version(mut self, version: impl Into<String>) -> Self {
        self.version = Some(Some(version.into()));
        self
    }

    /// Sends `version` as `null`, clearing it.
    #[must_use]
    pub fn clear_version(mut self) -> Self {
        self.version = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateWorkstationTemplateRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("baseImage")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("displayName")?;
        let field_3 = fields.nullable("icon")?;
        let field_4 = fields.nullable("language")?;
        let field_5 = fields.nullable("script")?;
        let field_6 = fields.nullable("tooling")?;
        let field_7 = fields.nullable("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_image: field_0,
            description: field_1,
            display_name: field_2,
            icon: field_3,
            language: field_4,
            script: field_5,
            tooling: field_6,
            version: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateWorkstationTemplateRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "baseImage", &self.base_image)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "displayName", &self.display_name)?;
        crate::models::codec::put_some(out, "icon", &self.icon)?;
        crate::models::codec::put_some(out, "language", &self.language)?;
        crate::models::codec::put_some(out, "script", &self.script)?;
        crate::models::codec::put_some(out, "tooling", &self.tooling)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateWorkstationTemplateRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateWorkstationTemplateRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
