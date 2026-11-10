// this file is @generated
use super::{
    workstation_template_scope_dto::WorkstationTemplateScopeDto,
    workstation_tool_dto::WorkstationToolDto,
};

/// A workstation template as returned by the API.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationTemplateResponse {
    /// Base image the workstation pod will run on.
    pub base_image: String,

    pub description: Option<String>,

    pub display_name: String,

    pub icon: Option<String>,

    /// Language facet badge.
    pub language: Option<String>,

    /// Kubernetes CRD name — the stable identifier for subsequent API calls.
    pub name: String,

    pub organization_id: Option<uuid::Uuid>,

    pub owner_user_id: Option<String>,

    pub scope: WorkstationTemplateScopeDto,

    /// The resolved setup script that the operator runs at provisioning.
    /// `null` when neither tooling nor an explicit script is declared.
    pub setup_script: Option<String>,

    /// Declared tooling list.
    pub tooling: Vec<WorkstationToolDto>,

    /// Semver string.
    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationTemplateResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        base_image: impl Into<String>,
        display_name: impl Into<String>,
        name: impl Into<String>,
        scope: impl Into<WorkstationTemplateScopeDto>,
        tooling: Vec<WorkstationToolDto>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            base_image: base_image.into(),
            description: None,
            display_name: display_name.into(),
            icon: None,
            language: None,
            name: name.into(),
            organization_id: None,
            owner_user_id: None,
            scope: scope.into(),
            setup_script: None,
            tooling,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationTemplateResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("baseImage")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("displayName")?;
        let field_3 = fields.optional("icon")?;
        let field_4 = fields.optional("language")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("organizationId")?;
        let field_7 = fields.optional("ownerUserId")?;
        let field_8 = fields.required("scope")?;
        let field_9 = fields.optional("setupScript")?;
        let field_10 = fields.required("tooling")?;
        let field_11 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_image: field_0,
            description: field_1,
            display_name: field_2,
            icon: field_3,
            language: field_4,
            name: field_5,
            organization_id: field_6,
            owner_user_id: field_7,
            scope: field_8,
            setup_script: field_9,
            tooling: field_10,
            version: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationTemplateResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("baseImage", &self.base_image)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("displayName", &self.display_name)?;
        crate::models::codec::put_some(out, "icon", &self.icon)?;
        crate::models::codec::put_some(out, "language", &self.language)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "organizationId", &self.organization_id)?;
        crate::models::codec::put_some(out, "ownerUserId", &self.owner_user_id)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::put_some(out, "setupScript", &self.setup_script)?;
        out.put("tooling", &self.tooling)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationTemplateResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationTemplateResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
