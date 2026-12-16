// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct PublishStyle {
    pub note: Option<Option<String>>,

    pub revision: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PublishStyle {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(revision: i32) -> Self {
        Self {
            note: None,
            revision,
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
}

impl crate::models::codec::Decode for PublishStyle {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("note")?;
        let field_1 = fields.required("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            note: field_0,
            revision: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PublishStyle {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "note", &self.note)?;
        out.put("revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PublishStyle {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PublishStyle {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
