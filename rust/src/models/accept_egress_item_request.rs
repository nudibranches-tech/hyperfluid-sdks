// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct AcceptEgressItemRequest {
    /// Write a reference to the platform rule that covers the item, instead
    /// of the item's own rule (the item's rule when none covers it whole).
    pub as_reference: Option<Option<bool>>,

    pub comment: Option<Option<String>>,

    /// RFC 3339, in the future.
    pub expires_at: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AcceptEgressItemRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            as_reference: None,
            comment: None,
            expires_at: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `as_reference`.
    #[must_use]
    pub fn as_reference(mut self, as_reference: impl Into<bool>) -> Self {
        self.as_reference = Some(Some(as_reference.into()));
        self
    }

    /// Sends `as_reference` as `null`, clearing it.
    #[must_use]
    pub fn clear_as_reference(mut self) -> Self {
        self.as_reference = Some(None);
        self
    }

    /// Sets `comment`.
    #[must_use]
    pub fn comment(mut self, comment: impl Into<String>) -> Self {
        self.comment = Some(Some(comment.into()));
        self
    }

    /// Sends `comment` as `null`, clearing it.
    #[must_use]
    pub fn clear_comment(mut self) -> Self {
        self.comment = Some(None);
        self
    }

    /// Sets `expires_at`.
    #[must_use]
    pub fn expires_at(mut self, expires_at: impl Into<String>) -> Self {
        self.expires_at = Some(Some(expires_at.into()));
        self
    }

    /// Sends `expires_at` as `null`, clearing it.
    #[must_use]
    pub fn clear_expires_at(mut self) -> Self {
        self.expires_at = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AcceptEgressItemRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("as_reference")?;
        let field_1 = fields.nullable("comment")?;
        let field_2 = fields.nullable("expires_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            as_reference: field_0,
            comment: field_1,
            expires_at: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AcceptEgressItemRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "as_reference", &self.as_reference)?;
        crate::models::codec::put_some(out, "comment", &self.comment)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AcceptEgressItemRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AcceptEgressItemRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
