// this file is @generated
use super::{
    workstation_template_scope_dto::WorkstationTemplateScopeDto,
    workstation_tool_dto::WorkstationToolDto,
};

/// Request body for creating a workstation template.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateWorkstationTemplateRequest {
    /// Fully-qualified base image reference. Must be on the vetted-base
    /// allow-list (`DEV_WORKSTATION_VETTED_BASE_IMAGES` env, plus the platform
    /// default the Helm chart derives from `global.registry`).
    pub base_image: String,

    pub description: Option<Option<String>>,

    /// Human-facing catalog name.
    pub display_name: String,

    /// URL of the icon shown on the catalog card.
    pub icon: Option<Option<String>>,

    /// Facet badge for catalog filtering (e.g. `"python"`, `"rust"`).
    pub language: Option<Option<String>>,

    /// Desired CRD name (ASCII, slugified by the server). When absent, the
    /// server generates a name from `displayName`.
    pub name: Option<Option<String>>,

    /// Organization the template is created in. Required for `org` and `user`
    /// scopes.
    pub organization_id: uuid::Uuid,

    pub scope: WorkstationTemplateScopeDto,

    /// Raw, idempotent bash setup script. When non-empty, takes precedence over
    /// the `tooling`-generated script.
    pub script: Option<Option<String>>,

    /// High-level tool declarations. Resolved into a setup script by the server
    /// when `script` is absent or empty.
    pub tooling: Option<Vec<WorkstationToolDto>>,

    /// Semver string (e.g. `"1.0.0"`).
    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateWorkstationTemplateRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        base_image: impl Into<String>,
        display_name: impl Into<String>,
        organization_id: uuid::Uuid,
        scope: impl Into<WorkstationTemplateScopeDto>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            base_image: base_image.into(),
            description: None,
            display_name: display_name.into(),
            icon: None,
            language: None,
            name: None,
            organization_id,
            scope: scope.into(),
            script: None,
            tooling: None,
            version: version.into(),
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

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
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
        self.tooling = Some(tooling.into());
        self
    }
}

impl crate::models::codec::Decode for CreateWorkstationTemplateRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("baseImage")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.required("displayName")?;
        let field_3 = fields.nullable("icon")?;
        let field_4 = fields.nullable("language")?;
        let field_5 = fields.nullable("name")?;
        let field_6 = fields.required("organizationId")?;
        let field_7 = fields.required("scope")?;
        let field_8 = fields.nullable("script")?;
        let field_9 = fields.optional("tooling")?;
        let field_10 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_image: field_0,
            description: field_1,
            display_name: field_2,
            icon: field_3,
            language: field_4,
            name: field_5,
            organization_id: field_6,
            scope: field_7,
            script: field_8,
            tooling: field_9,
            version: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateWorkstationTemplateRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("baseImage", &self.base_image)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("displayName", &self.display_name)?;
        crate::models::codec::put_some(out, "icon", &self.icon)?;
        crate::models::codec::put_some(out, "language", &self.language)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("organizationId", &self.organization_id)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::put_some(out, "script", &self.script)?;
        crate::models::codec::put_some(out, "tooling", &self.tooling)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateWorkstationTemplateRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateWorkstationTemplateRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
