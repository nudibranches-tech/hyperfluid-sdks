// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateRedTeamSettingsRequest {
    /// The model this environment's audits use when a run names none. Absent
    /// or empty: back to the platform default.
    pub default_model: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateRedTeamSettingsRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            default_model: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `default_model`.
    #[must_use]
    pub fn default_model(mut self, default_model: impl Into<String>) -> Self {
        self.default_model = Some(Some(default_model.into()));
        self
    }

    /// Sends `default_model` as `null`, clearing it.
    #[must_use]
    pub fn clear_default_model(mut self) -> Self {
        self.default_model = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateRedTeamSettingsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("default_model")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_model: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateRedTeamSettingsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "default_model", &self.default_model)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateRedTeamSettingsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateRedTeamSettingsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
