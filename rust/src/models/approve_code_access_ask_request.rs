// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct ApproveCodeAccessAskRequest {
    pub note: Option<Option<String>>,

    /// Narrower scopes than the one asked for, one grant each; absent keeps
    /// the scope asked for.
    pub scopes: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApproveCodeAccessAskRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            note: None,
            scopes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `note`.
    #[must_use]
    pub fn note(mut self, note: impl Into<String>) -> Self {
        self.note = Some(Some(note.into()));
        self
    }

    /// Sends `note` as `null`, clearing it.
    #[must_use]
    pub fn clear_note(mut self) -> Self {
        self.note = Some(None);
        self
    }

    /// Sets `scopes`.
    #[must_use]
    pub fn scopes(mut self, scopes: impl Into<Vec<String>>) -> Self {
        self.scopes = Some(Some(scopes.into()));
        self
    }

    /// Sends `scopes` as `null`, clearing it.
    #[must_use]
    pub fn clear_scopes(mut self) -> Self {
        self.scopes = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ApproveCodeAccessAskRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("note")?;
        let field_1 = fields.nullable("scopes")?;
        let rest = fields.rest()?;
        Ok(Self {
            note: field_0,
            scopes: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApproveCodeAccessAskRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "note", &self.note)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApproveCodeAccessAskRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApproveCodeAccessAskRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
