// this file is @generated

/// Audit payload for a change of an environment's Red Team settings.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamSettingsChangedLog {
    /// The environment's audit model after the change; absent: the platform
    /// default applies again.
    pub default_model: Option<String>,

    pub harbor_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamSettingsChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(harbor_id: uuid::Uuid) -> Self {
        Self {
            default_model: None,
            harbor_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamSettingsChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("default_model")?;
        let field_1 = fields.required("harbor_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_model: field_0,
            harbor_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamSettingsChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "default_model", &self.default_model)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamSettingsChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamSettingsChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
