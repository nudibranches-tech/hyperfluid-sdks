// this file is @generated
use super::helm_conversion_inference_key_kind::HelmConversionInferenceKeyKind;

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionSettingsResponse {
    pub inference_key_kind: Option<HelmConversionInferenceKeyKind>,

    pub inference_key_secret_id: Option<uuid::Uuid>,

    pub model: Option<String>,

    /// The platform default model; absent: the platform sets none.
    pub platform_default_model: Option<String>,

    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    pub updated_by: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionSettingsResponse {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            inference_key_kind: None,
            inference_key_secret_id: None,
            model: None,
            platform_default_model: None,
            updated_at: None,
            updated_by: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionSettingsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("inference_key_kind")?;
        let field_1 = fields.optional("inference_key_secret_id")?;
        let field_2 = fields.optional("model")?;
        let field_3 = fields.optional("platform_default_model")?;
        let field_4 = fields.optional("updated_at")?;
        let field_5 = fields.optional("updated_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            inference_key_kind: field_0,
            inference_key_secret_id: field_1,
            model: field_2,
            platform_default_model: field_3,
            updated_at: field_4,
            updated_by: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionSettingsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "inference_key_kind", &self.inference_key_kind)?;
        crate::models::codec::put_some(
            out,
            "inference_key_secret_id",
            &self.inference_key_secret_id,
        )?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(
            out,
            "platform_default_model",
            &self.platform_default_model,
        )?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "updated_by", &self.updated_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionSettingsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionSettingsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
