// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct AtlasSearchRequest {
    /// Filter before ranking and limiting results.
    pub kind: Option<Option<String>>,

    pub limit: Option<Option<i64>>,

    pub locale: Option<Option<String>>,

    pub persona: Option<Option<String>>,

    pub query: String,

    pub service: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasSearchRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(query: impl Into<String>) -> Self {
        Self {
            kind: None,
            limit: None,
            locale: None,
            persona: None,
            query: query.into(),
            service: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `kind`.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<String>) -> Self {
        self.kind = Some(Some(kind.into()));
        self
    }

    /// Sends `kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_kind(mut self) -> Self {
        self.kind = Some(None);
        self
    }

    /// Sets `limit`.
    #[must_use]
    pub fn limit(mut self, limit: impl Into<i64>) -> Self {
        self.limit = Some(Some(limit.into()));
        self
    }

    /// Sends `limit` as `null`, clearing it.
    #[must_use]
    pub fn clear_limit(mut self) -> Self {
        self.limit = Some(None);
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

    /// Sets `persona`.
    #[must_use]
    pub fn persona(mut self, persona: impl Into<String>) -> Self {
        self.persona = Some(Some(persona.into()));
        self
    }

    /// Sends `persona` as `null`, clearing it.
    #[must_use]
    pub fn clear_persona(mut self) -> Self {
        self.persona = Some(None);
        self
    }

    /// Sets `service`.
    #[must_use]
    pub fn service(mut self, service: impl Into<String>) -> Self {
        self.service = Some(Some(service.into()));
        self
    }

    /// Sends `service` as `null`, clearing it.
    #[must_use]
    pub fn clear_service(mut self) -> Self {
        self.service = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AtlasSearchRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("kind")?;
        let field_1 = fields.nullable("limit")?;
        let field_2 = fields.nullable("locale")?;
        let field_3 = fields.nullable("persona")?;
        let field_4 = fields.required("query")?;
        let field_5 = fields.nullable("service")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            limit: field_1,
            locale: field_2,
            persona: field_3,
            query: field_4,
            service: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasSearchRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::put_some(out, "limit", &self.limit)?;
        crate::models::codec::put_some(out, "locale", &self.locale)?;
        crate::models::codec::put_some(out, "persona", &self.persona)?;
        out.put("query", &self.query)?;
        crate::models::codec::put_some(out, "service", &self.service)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasSearchRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasSearchRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
