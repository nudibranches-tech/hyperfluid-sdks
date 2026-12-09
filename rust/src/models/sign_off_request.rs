// this file is @generated

/// `POST releases/{release_id}/sign-off`: the failing Examples the sign-off accepts; every one that
/// fails on Staging must be listed (409 `failing_not_accepted`). Every Example no Staging check ran
/// must be listed in `accepted_unchecked` (409 `unchecked_examples`, followed by their ids).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct SignOffRequest {
    pub accept_failing: Option<Vec<String>>,

    pub accepted_unchecked: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignOffRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            accept_failing: None,
            accepted_unchecked: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `accept_failing`.
    #[must_use]
    pub fn accept_failing(mut self, accept_failing: impl Into<Vec<String>>) -> Self {
        self.accept_failing = Some(accept_failing.into());
        self
    }

    /// Sets `accepted_unchecked`.
    #[must_use]
    pub fn accepted_unchecked(mut self, accepted_unchecked: impl Into<Vec<String>>) -> Self {
        self.accepted_unchecked = Some(accepted_unchecked.into());
        self
    }
}

impl crate::models::codec::Decode for SignOffRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("accept_failing")?;
        let field_1 = fields.optional("accepted_unchecked")?;
        let rest = fields.rest()?;
        Ok(Self {
            accept_failing: field_0,
            accepted_unchecked: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignOffRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accept_failing", &self.accept_failing)?;
        crate::models::codec::put_some(out, "accepted_unchecked", &self.accepted_unchecked)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignOffRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignOffRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
