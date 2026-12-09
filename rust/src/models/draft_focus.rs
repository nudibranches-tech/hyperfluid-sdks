// this file is @generated

/// The screen (and the element of it) a comment points at; neither for a comment on the whole app
/// ("add a success screen", "make the buttons green").
#[derive(Clone, Debug, Default, PartialEq)]
pub struct DraftFocus {
    /// The element of the screen as the sketch names it (`field:freezer`, `action:create`).
    pub element: Option<Option<String>>,

    /// The id of a Screen of the current draft (`s2`); absent for the whole app.
    pub screen: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftFocus {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            element: None,
            screen: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `element`.
    #[must_use]
    pub fn element(mut self, element: impl Into<String>) -> Self {
        self.element = Some(Some(element.into()));
        self
    }

    /// Sends `element` as `null`, clearing it.
    #[must_use]
    pub fn clear_element(mut self) -> Self {
        self.element = Some(None);
        self
    }

    /// Sets `screen`.
    #[must_use]
    pub fn screen(mut self, screen: impl Into<String>) -> Self {
        self.screen = Some(Some(screen.into()));
        self
    }

    /// Sends `screen` as `null`, clearing it.
    #[must_use]
    pub fn clear_screen(mut self) -> Self {
        self.screen = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DraftFocus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("element")?;
        let field_1 = fields.nullable("screen")?;
        let rest = fields.rest()?;
        Ok(Self {
            element: field_0,
            screen: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftFocus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "element", &self.element)?;
        crate::models::codec::put_some(out, "screen", &self.screen)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftFocus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftFocus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
