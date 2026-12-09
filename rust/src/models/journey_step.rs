// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct JourneyStep {
    /// `create`, `update` or a transition of the Screen's entity.
    pub action: Option<String>,

    /// The Example that proves the step.
    pub example: Option<String>,

    pub need: Option<String>,

    pub screen: Option<String>,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl JourneyStep {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(text: impl Into<String>) -> Self {
        Self {
            action: None,
            example: None,
            need: None,
            screen: None,
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `action`.
    #[must_use]
    pub fn action(mut self, action: impl Into<String>) -> Self {
        self.action = Some(action.into());
        self
    }

    /// Sets `example`.
    #[must_use]
    pub fn example(mut self, example: impl Into<String>) -> Self {
        self.example = Some(example.into());
        self
    }

    /// Sets `need`.
    #[must_use]
    pub fn need(mut self, need: impl Into<String>) -> Self {
        self.need = Some(need.into());
        self
    }

    /// Sets `screen`.
    #[must_use]
    pub fn screen(mut self, screen: impl Into<String>) -> Self {
        self.screen = Some(screen.into());
        self
    }
}

impl crate::models::codec::Decode for JourneyStep {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("action")?;
        let field_1 = fields.optional("example")?;
        let field_2 = fields.optional("need")?;
        let field_3 = fields.optional("screen")?;
        let field_4 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            example: field_1,
            need: field_2,
            screen: field_3,
            text: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for JourneyStep {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "action", &self.action)?;
        crate::models::codec::put_some(out, "example", &self.example)?;
        crate::models::codec::put_some(out, "need", &self.need)?;
        crate::models::codec::put_some(out, "screen", &self.screen)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for JourneyStep {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for JourneyStep {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
