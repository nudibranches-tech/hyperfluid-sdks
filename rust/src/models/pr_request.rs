// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct PrRequest {
    /// Push even though the clone's `origin` is not the repository registered
    /// for this directory (a reused folder, or a deliberate repoint such as a
    /// fork). Without it such a push answers 409 `origin_mismatch`, with the real
    /// origin in `fields[1]`; resend with `true` only after the user confirmed
    /// that origin. Local commits never need it.
    pub allow_origin_mismatch: Option<Option<bool>>,

    pub body: Option<String>,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(title: impl Into<String>) -> Self {
        Self {
            allow_origin_mismatch: None,
            body: None,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allow_origin_mismatch`.
    #[must_use]
    pub fn allow_origin_mismatch(mut self, allow_origin_mismatch: impl Into<bool>) -> Self {
        self.allow_origin_mismatch = Some(Some(allow_origin_mismatch.into()));
        self
    }

    /// Sends `allow_origin_mismatch` as `null`, clearing it.
    #[must_use]
    pub fn clear_allow_origin_mismatch(mut self) -> Self {
        self.allow_origin_mismatch = Some(None);
        self
    }

    /// Sets `body`.
    #[must_use]
    pub fn body(mut self, body: impl Into<String>) -> Self {
        self.body = Some(body.into());
        self
    }
}

impl crate::models::codec::Decode for PrRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("allow_origin_mismatch")?;
        let field_1 = fields.optional("body")?;
        let field_2 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_origin_mismatch: field_0,
            body: field_1,
            title: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allow_origin_mismatch", &self.allow_origin_mismatch)?;
        crate::models::codec::put_some(out, "body", &self.body)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
