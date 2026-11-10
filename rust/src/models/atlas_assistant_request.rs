// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct AtlasAssistantRequest {
    pub article_id: Option<Option<String>>,

    pub locale: Option<Option<String>>,

    pub question: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasAssistantRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(question: impl Into<String>) -> Self {
        Self {
            article_id: None,
            locale: None,
            question: question.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `article_id`.
    #[must_use]
    pub fn article_id(mut self, article_id: impl Into<String>) -> Self {
        self.article_id = Some(Some(article_id.into()));
        self
    }

    /// Sends `article_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_article_id(mut self) -> Self {
        self.article_id = Some(None);
        self
    }

    /// Sets `locale`.
    #[must_use]
    pub fn locale(mut self, locale: impl Into<String>) -> Self {
        self.locale = Some(Some(locale.into()));
        self
    }

    /// Sends `locale` as `null`, clearing it.
    #[must_use]
    pub fn clear_locale(mut self) -> Self {
        self.locale = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AtlasAssistantRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("article_id")?;
        let field_1 = fields.nullable("locale")?;
        let field_2 = fields.required("question")?;
        let rest = fields.rest()?;
        Ok(Self {
            article_id: field_0,
            locale: field_1,
            question: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasAssistantRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "article_id", &self.article_id)?;
        crate::models::codec::put_some(out, "locale", &self.locale)?;
        out.put("question", &self.question)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasAssistantRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasAssistantRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
