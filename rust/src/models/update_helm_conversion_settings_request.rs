// this file is @generated
use super::helm_conversion_inference_key_kind::HelmConversionInferenceKeyKind;

/// `PUT /settings`. A key and its kind go together: both or neither. A
/// Hyperfluid model (`hyperfluidModel`) is the one kind that names no secret,
/// and needs a `model`.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateHelmConversionSettingsRequest {
    pub inference_key_kind: Option<Option<HelmConversionInferenceKeyKind>>,

    /// An organization-scoped plaintext secret holding the environment's key
    /// for the engine's provider. Absent for a Hyperfluid model.
    pub inference_key_secret_id: Option<Option<uuid::Uuid>>,

    /// The model runs use; absent: the platform default for an OpenRouter
    /// key. For a Hyperfluid model, the gateway model's reference
    /// (`sapience:shared/<name>` or `sapience:flavor/<name>`), required.
    pub model: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateHelmConversionSettingsRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            inference_key_kind: None,
            inference_key_secret_id: None,
            model: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `inference_key_kind`.
    #[must_use]
    pub fn inference_key_kind(
        mut self,
        inference_key_kind: impl Into<HelmConversionInferenceKeyKind>,
    ) -> Self {
        self.inference_key_kind = Some(Some(inference_key_kind.into()));
        self
    }

    /// Sends `inference_key_kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_inference_key_kind(mut self) -> Self {
        self.inference_key_kind = Some(None);
        self
    }

    /// Sets `inference_key_secret_id`.
    #[must_use]
    pub fn inference_key_secret_id(
        mut self,
        inference_key_secret_id: impl Into<uuid::Uuid>,
    ) -> Self {
        self.inference_key_secret_id = Some(Some(inference_key_secret_id.into()));
        self
    }

    /// Sends `inference_key_secret_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_inference_key_secret_id(mut self) -> Self {
        self.inference_key_secret_id = Some(None);
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(Some(model.into()));
        self
    }

    /// Sends `model` as `null`, clearing it.
    #[must_use]
    pub fn clear_model(mut self) -> Self {
        self.model = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateHelmConversionSettingsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("inference_key_kind")?;
        let field_1 = fields.nullable("inference_key_secret_id")?;
        let field_2 = fields.nullable("model")?;
        let rest = fields.rest()?;
        Ok(Self {
            inference_key_kind: field_0,
            inference_key_secret_id: field_1,
            model: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateHelmConversionSettingsRequest {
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
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateHelmConversionSettingsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateHelmConversionSettingsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
