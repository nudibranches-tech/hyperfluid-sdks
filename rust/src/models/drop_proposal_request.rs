// this file is @generated

/// "Drop": some proposed edits, or the whole proposal with its instruction.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct DropProposalRequest {
    /// The edits to drop; the whole proposal when absent.
    pub ids: Option<Option<Vec<String>>>,

    /// The items to drop, by the key their delta names; added to `ids`.
    pub keys: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DropProposalRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            ids: None,
            keys: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `ids`.
    #[must_use]
    pub fn ids(mut self, ids: impl Into<Vec<String>>) -> Self {
        self.ids = Some(Some(ids.into()));
        self
    }

    /// Sends `ids` as `null`, clearing it.
    #[must_use]
    pub fn clear_ids(mut self) -> Self {
        self.ids = Some(None);
        self
    }

    /// Sets `keys`.
    #[must_use]
    pub fn keys(mut self, keys: impl Into<Vec<String>>) -> Self {
        self.keys = Some(Some(keys.into()));
        self
    }

    /// Sends `keys` as `null`, clearing it.
    #[must_use]
    pub fn clear_keys(mut self) -> Self {
        self.keys = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DropProposalRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("ids")?;
        let field_1 = fields.nullable("keys")?;
        let rest = fields.rest()?;
        Ok(Self {
            ids: field_0,
            keys: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DropProposalRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ids", &self.ids)?;
        crate::models::codec::put_some(out, "keys", &self.keys)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DropProposalRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DropProposalRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
