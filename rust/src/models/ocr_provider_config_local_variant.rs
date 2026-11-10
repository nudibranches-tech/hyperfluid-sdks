// this file is @generated
use super::secret_ref::SecretRef;

/// Use a local vLLM OCR model (e.g. DeepSeek-OCR on GPU)
#[derive(Clone, Debug, PartialEq)]
pub struct OcrProviderConfigLocalVariant {
    pub api_key: Option<String>,

    pub api_key_secret: Option<SecretRef>,

    pub model: Option<String>,

    /// When true, extract the embedded PDF text layer per page and skip OCR
    /// for pages that already have enough text. Opt-in; defaults to false.
    pub text_layer_fastpath: Option<bool>,

    pub r#type: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OcrProviderConfigLocalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(url: impl Into<String>) -> Self {
        Self {
            api_key: None,
            api_key_secret: None,
            model: None,
            text_layer_fastpath: None,
            r#type: "local".into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `api_key`.
    #[must_use]
    pub fn api_key(mut self, api_key: impl Into<String>) -> Self {
        self.api_key = Some(api_key.into());
        self
    }

    /// Sets `api_key_secret`.
    #[must_use]
    pub fn api_key_secret(mut self, api_key_secret: impl Into<SecretRef>) -> Self {
        self.api_key_secret = Some(api_key_secret.into());
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(model.into());
        self
    }

    /// Sets `text_layer_fastpath`.
    #[must_use]
    pub fn text_layer_fastpath(mut self, text_layer_fastpath: impl Into<bool>) -> Self {
        self.text_layer_fastpath = Some(text_layer_fastpath.into());
        self
    }
}

impl crate::models::codec::Decode for OcrProviderConfigLocalVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("api_key")?;
        let field_1 = fields.optional("api_key_secret")?;
        let field_2 = fields.optional("model")?;
        let field_3 = fields.optional("text_layer_fastpath")?;
        let field_4 = fields.required("type")?;
        let field_5 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key: field_0,
            api_key_secret: field_1,
            model: field_2,
            text_layer_fastpath: field_3,
            r#type: field_4,
            url: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OcrProviderConfigLocalVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "api_key", &self.api_key)?;
        crate::models::codec::put_some(out, "api_key_secret", &self.api_key_secret)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "text_layer_fastpath", &self.text_layer_fastpath)?;
        out.put("type", &self.r#type)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OcrProviderConfigLocalVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OcrProviderConfigLocalVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
