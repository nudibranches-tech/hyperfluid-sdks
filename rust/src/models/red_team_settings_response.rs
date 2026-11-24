// this file is @generated

/// What decides the model of an environment's audits.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamSettingsResponse {
    /// The model this environment's audits use when a run names none.
    /// Absent: the platform default applies.
    pub default_model: Option<String>,

    /// The models the organization's `red_team_allowed_models` rule lets an
    /// audit reach outside the cluster. Any other model is only reached
    /// while it is served in the cluster.
    pub external_models: Vec<String>,

    /// The platform's default model. Absent: the platform sets none, so an
    /// audit needs a model from the environment or from the run itself.
    pub platform_default_model: Option<String>,

    /// When the environment's model was last set or cleared.
    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamSettingsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(external_models: Vec<String>) -> Self {
        Self {
            default_model: None,
            external_models,
            platform_default_model: None,
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamSettingsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("default_model")?;
        let field_1 = fields.required("external_models")?;
        let field_2 = fields.optional("platform_default_model")?;
        let field_3 = fields.optional("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_model: field_0,
            external_models: field_1,
            platform_default_model: field_2,
            updated_at: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamSettingsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "default_model", &self.default_model)?;
        out.put("external_models", &self.external_models)?;
        crate::models::codec::put_some(
            out,
            "platform_default_model",
            &self.platform_default_model,
        )?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamSettingsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamSettingsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
