// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct TokenLifetimesSpec {
    pub access_token_seconds: Option<i32>,

    /// A session ends after this much inactivity.
    pub session_idle_seconds: Option<i32>,

    /// A session ends after this long, active or not.
    pub session_max_seconds: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TokenLifetimesSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            access_token_seconds: None,
            session_idle_seconds: None,
            session_max_seconds: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `access_token_seconds`.
    #[must_use]
    pub fn access_token_seconds(mut self, access_token_seconds: impl Into<i32>) -> Self {
        self.access_token_seconds = Some(access_token_seconds.into());
        self
    }

    /// Sets `session_idle_seconds`.
    #[must_use]
    pub fn session_idle_seconds(mut self, session_idle_seconds: impl Into<i32>) -> Self {
        self.session_idle_seconds = Some(session_idle_seconds.into());
        self
    }

    /// Sets `session_max_seconds`.
    #[must_use]
    pub fn session_max_seconds(mut self, session_max_seconds: impl Into<i32>) -> Self {
        self.session_max_seconds = Some(session_max_seconds.into());
        self
    }
}

impl crate::models::codec::Decode for TokenLifetimesSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("accessTokenSeconds")?;
        let field_1 = fields.optional("sessionIdleSeconds")?;
        let field_2 = fields.optional("sessionMaxSeconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_token_seconds: field_0,
            session_idle_seconds: field_1,
            session_max_seconds: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TokenLifetimesSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accessTokenSeconds", &self.access_token_seconds)?;
        crate::models::codec::put_some(out, "sessionIdleSeconds", &self.session_idle_seconds)?;
        crate::models::codec::put_some(out, "sessionMaxSeconds", &self.session_max_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TokenLifetimesSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TokenLifetimesSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
