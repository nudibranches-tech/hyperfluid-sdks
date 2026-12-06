// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionSettingsUpdatedLog {
    pub harbor_id: uuid::Uuid,

    /// `openRouterKey` or `hyperfluidModel` (`anthropicApiKey` and `claudeOauthToken` in entries written before they were retired).
    pub inference_key_kind: Option<String>,

    pub inference_key_secret_id: Option<uuid::Uuid>,

    pub model: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionSettingsUpdatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(harbor_id: uuid::Uuid) -> Self {
        Self {
            harbor_id,
            inference_key_kind: None,
            inference_key_secret_id: None,
            model: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionSettingsUpdatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbor_id")?;
        let field_1 = fields.optional("inference_key_kind")?;
        let field_2 = fields.optional("inference_key_secret_id")?;
        let field_3 = fields.optional("model")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            inference_key_kind: field_1,
            inference_key_secret_id: field_2,
            model: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionSettingsUpdatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "inference_key_kind", &self.inference_key_kind)?;
        crate::models::codec::put_some(
            out,
            "inference_key_secret_id",
            &self.inference_key_secret_id,
        )?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionSettingsUpdatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionSettingsUpdatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
