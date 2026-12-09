// this file is @generated

/// How a Screen looks in one situation, and how that situation is reached.
#[derive(Clone, Debug, PartialEq)]
pub struct ScreenState {
    /// The Role id it is seen as (`read_only`).
    pub r#as: Option<String>,

    /// The API path that fails in this state.
    pub fail: Option<String>,

    /// The data it is shown with.
    pub given: Option<String>,

    /// `default`, `empty`, `loading`, `error`, `read_only` or a snake_case name.
    pub state: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScreenState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<String>) -> Self {
        Self {
            r#as: None,
            fail: None,
            given: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `as`.
    #[must_use]
    pub fn r#as(mut self, r#as: impl Into<String>) -> Self {
        self.r#as = Some(r#as.into());
        self
    }

    /// Sets `fail`.
    #[must_use]
    pub fn fail(mut self, fail: impl Into<String>) -> Self {
        self.fail = Some(fail.into());
        self
    }

    /// Sets `given`.
    #[must_use]
    pub fn given(mut self, given: impl Into<String>) -> Self {
        self.given = Some(given.into());
        self
    }
}

impl crate::models::codec::Decode for ScreenState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("as")?;
        let field_1 = fields.optional("fail")?;
        let field_2 = fields.optional("given")?;
        let field_3 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            r#as: field_0,
            fail: field_1,
            given: field_2,
            state: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScreenState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "as", &self.r#as)?;
        crate::models::codec::put_some(out, "fail", &self.fail)?;
        crate::models::codec::put_some(out, "given", &self.given)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScreenState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScreenState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
