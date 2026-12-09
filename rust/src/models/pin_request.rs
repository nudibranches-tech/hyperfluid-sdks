// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct PinRequest {
    /// Why, in the person's words: asked on a Return, kept in the pin ledger.
    pub reason: Option<Option<String>>,

    pub release_id: uuid::Uuid,

    /// Production only: the `content_hash` of the release the reviewer read.
    pub reviewed_hash: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PinRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(release_id: uuid::Uuid) -> Self {
        Self {
            reason: None,
            release_id,
            reviewed_hash: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `reason`.
    #[must_use]
    pub fn reason(mut self, reason: impl Into<String>) -> Self {
        self.reason = Some(Some(reason.into()));
        self
    }

    /// Sends `reason` as `null`, clearing it.
    #[must_use]
    pub fn clear_reason(mut self) -> Self {
        self.reason = Some(None);
        self
    }

    /// Sets `reviewed_hash`.
    #[must_use]
    pub fn reviewed_hash(mut self, reviewed_hash: impl Into<String>) -> Self {
        self.reviewed_hash = Some(Some(reviewed_hash.into()));
        self
    }

    /// Sends `reviewed_hash` as `null`, clearing it.
    #[must_use]
    pub fn clear_reviewed_hash(mut self) -> Self {
        self.reviewed_hash = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PinRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("reason")?;
        let field_1 = fields.required("release_id")?;
        let field_2 = fields.nullable("reviewed_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            reason: field_0,
            release_id: field_1,
            reviewed_hash: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PinRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("release_id", &self.release_id)?;
        crate::models::codec::put_some(out, "reviewed_hash", &self.reviewed_hash)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PinRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PinRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
