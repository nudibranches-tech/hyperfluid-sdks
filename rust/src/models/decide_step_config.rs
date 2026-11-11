// this file is @generated
use super::system_one_question::SystemOneQuestion;

/// A rows-mode decide step added after a document pipeline's text extraction.
#[derive(Clone, Debug, PartialEq)]
pub struct DecideStepConfig {
    /// Cap on the row content sent as the decision state, in characters.
    pub max_content_chars: Option<i64>,

    /// System One questions keyed by question id `[a-z0-9_]{1,32}`.
    pub questions: std::collections::HashMap<String, SystemOneQuestion>,

    /// Id of a `choice` question whose label becomes the row's category, so a
    /// category router downstream files the document by it.
    pub route_by: Option<String>,

    /// Per-model gateway URL `<gw>/v1/organizations/<org>/(models|shared-models)/<model>`.
    /// The operator mints the pipeline's gateway key for it.
    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecideStepConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        questions: std::collections::HashMap<String, SystemOneQuestion>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            max_content_chars: None,
            questions,
            route_by: None,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `max_content_chars`.
    #[must_use]
    pub fn max_content_chars(mut self, max_content_chars: impl Into<i64>) -> Self {
        self.max_content_chars = Some(max_content_chars.into());
        self
    }

    /// Sets `route_by`.
    #[must_use]
    pub fn route_by(mut self, route_by: impl Into<String>) -> Self {
        self.route_by = Some(route_by.into());
        self
    }
}

impl crate::models::codec::Decode for DecideStepConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("max_content_chars")?;
        let field_1 = fields.required("questions")?;
        let field_2 = fields.optional("route_by")?;
        let field_3 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            max_content_chars: field_0,
            questions: field_1,
            route_by: field_2,
            url: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecideStepConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "max_content_chars", &self.max_content_chars)?;
        out.put("questions", &self.questions)?;
        crate::models::codec::put_some(out, "route_by", &self.route_by)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecideStepConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecideStepConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
