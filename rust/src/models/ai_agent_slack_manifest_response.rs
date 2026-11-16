// this file is @generated

/// What a Slack workspace needs to host this agent's app.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentSlackManifestResponse {
    /// The scope of the app-level token to create by hand (a manifest cannot).
    pub app_token_scope: String,

    /// The app manifest, YAML, named after the agent: paste it in "Create New App →
    /// From a manifest".
    pub manifest: String,

    /// What the workspace admin should know before installing it.
    pub notes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentSlackManifestResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        app_token_scope: impl Into<String>,
        manifest: impl Into<String>,
        notes: Vec<String>,
    ) -> Self {
        Self {
            app_token_scope: app_token_scope.into(),
            manifest: manifest.into(),
            notes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentSlackManifestResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("app_token_scope")?;
        let field_1 = fields.required("manifest")?;
        let field_2 = fields.required("notes")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_token_scope: field_0,
            manifest: field_1,
            notes: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentSlackManifestResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("app_token_scope", &self.app_token_scope)?;
        out.put("manifest", &self.manifest)?;
        out.put("notes", &self.notes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentSlackManifestResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentSlackManifestResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
