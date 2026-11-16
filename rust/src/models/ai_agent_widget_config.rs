// this file is @generated

/// A widget configuration. Unset optional fields stay unset on the agent: their
/// defaults are applied where they are used, never stored.
#[derive(Clone, Debug, PartialEq)]
pub struct AiAgentWidgetConfig {
    /// Accept any origin. Deliberately explicit; the console flags it.
    pub allow_any_origin: Option<bool>,

    /// Origins allowed to embed the widget, each `https://host[:port]`
    /// (`http://` only for localhost). Required unless `allow_any_origin`.
    pub allowed_origins: Option<Vec<String>>,

    /// `#rrggbb`. Refused when neither dark nor white text reaches WCAG AA on it.
    pub colour: Option<Option<String>>,

    pub greeting: Option<Option<String>>,

    /// `fr` or `en`.
    pub lang: Option<Option<String>>,

    /// Longest visitor question, 1-4000 characters. Unset: 800.
    pub max_question_length: Option<Option<i32>>,

    /// The customer's privacy notice, `https://`. Required.
    pub privacy_url: String,

    /// Idle widget conversations are kept this long, 1-720 hours. Unset: 24.
    pub session_retention_hours: Option<Option<i32>>,

    /// Up to 6 suggestion chips, 200 characters each.
    pub suggestions: Option<Vec<String>>,

    pub title: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentWidgetConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(privacy_url: impl Into<String>) -> Self {
        Self {
            allow_any_origin: None,
            allowed_origins: None,
            colour: None,
            greeting: None,
            lang: None,
            max_question_length: None,
            privacy_url: privacy_url.into(),
            session_retention_hours: None,
            suggestions: None,
            title: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allow_any_origin`.
    #[must_use]
    pub fn allow_any_origin(mut self, allow_any_origin: impl Into<bool>) -> Self {
        self.allow_any_origin = Some(allow_any_origin.into());
        self
    }

    /// Sets `allowed_origins`.
    #[must_use]
    pub fn allowed_origins(mut self, allowed_origins: impl Into<Vec<String>>) -> Self {
        self.allowed_origins = Some(allowed_origins.into());
        self
    }

    /// Sets `colour`.
    #[must_use]
    pub fn colour(mut self, colour: impl Into<String>) -> Self {
        self.colour = Some(Some(colour.into()));
        self
    }

    /// Sends `colour` as `null`, clearing it.
    #[must_use]
    pub fn clear_colour(mut self) -> Self {
        self.colour = Some(None);
        self
    }

    /// Sets `greeting`.
    #[must_use]
    pub fn greeting(mut self, greeting: impl Into<String>) -> Self {
        self.greeting = Some(Some(greeting.into()));
        self
    }

    /// Sends `greeting` as `null`, clearing it.
    #[must_use]
    pub fn clear_greeting(mut self) -> Self {
        self.greeting = Some(None);
        self
    }

    /// Sets `lang`.
    #[must_use]
    pub fn lang(mut self, lang: impl Into<String>) -> Self {
        self.lang = Some(Some(lang.into()));
        self
    }

    /// Sends `lang` as `null`, clearing it.
    #[must_use]
    pub fn clear_lang(mut self) -> Self {
        self.lang = Some(None);
        self
    }

    /// Sets `max_question_length`.
    #[must_use]
    pub fn max_question_length(mut self, max_question_length: impl Into<i32>) -> Self {
        self.max_question_length = Some(Some(max_question_length.into()));
        self
    }

    /// Sends `max_question_length` as `null`, clearing it.
    #[must_use]
    pub fn clear_max_question_length(mut self) -> Self {
        self.max_question_length = Some(None);
        self
    }

    /// Sets `session_retention_hours`.
    #[must_use]
    pub fn session_retention_hours(mut self, session_retention_hours: impl Into<i32>) -> Self {
        self.session_retention_hours = Some(Some(session_retention_hours.into()));
        self
    }

    /// Sends `session_retention_hours` as `null`, clearing it.
    #[must_use]
    pub fn clear_session_retention_hours(mut self) -> Self {
        self.session_retention_hours = Some(None);
        self
    }

    /// Sets `suggestions`.
    #[must_use]
    pub fn suggestions(mut self, suggestions: impl Into<Vec<String>>) -> Self {
        self.suggestions = Some(suggestions.into());
        self
    }

    /// Sets `title`.
    #[must_use]
    pub fn title(mut self, title: impl Into<String>) -> Self {
        self.title = Some(Some(title.into()));
        self
    }

    /// Sends `title` as `null`, clearing it.
    #[must_use]
    pub fn clear_title(mut self) -> Self {
        self.title = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AiAgentWidgetConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allow_any_origin")?;
        let field_1 = fields.optional("allowed_origins")?;
        let field_2 = fields.nullable("colour")?;
        let field_3 = fields.nullable("greeting")?;
        let field_4 = fields.nullable("lang")?;
        let field_5 = fields.nullable("max_question_length")?;
        let field_6 = fields.required("privacy_url")?;
        let field_7 = fields.nullable("session_retention_hours")?;
        let field_8 = fields.optional("suggestions")?;
        let field_9 = fields.nullable("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_any_origin: field_0,
            allowed_origins: field_1,
            colour: field_2,
            greeting: field_3,
            lang: field_4,
            max_question_length: field_5,
            privacy_url: field_6,
            session_retention_hours: field_7,
            suggestions: field_8,
            title: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentWidgetConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allow_any_origin", &self.allow_any_origin)?;
        crate::models::codec::put_some(out, "allowed_origins", &self.allowed_origins)?;
        crate::models::codec::put_some(out, "colour", &self.colour)?;
        crate::models::codec::put_some(out, "greeting", &self.greeting)?;
        crate::models::codec::put_some(out, "lang", &self.lang)?;
        crate::models::codec::put_some(out, "max_question_length", &self.max_question_length)?;
        out.put("privacy_url", &self.privacy_url)?;
        crate::models::codec::put_some(
            out,
            "session_retention_hours",
            &self.session_retention_hours,
        )?;
        crate::models::codec::put_some(out, "suggestions", &self.suggestions)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentWidgetConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentWidgetConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
