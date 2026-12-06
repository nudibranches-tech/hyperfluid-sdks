// this file is @generated

/// What a member wrote about a change. It is untrusted text: a client shows it
/// as text, never as markup, a link or an instruction, and it reaches neither
/// an email nor the audit log.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct DirectChangeText {
    pub acknowledgement_note: Option<String>,

    /// The reason the member gave when they made the change.
    pub reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DirectChangeText {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            acknowledgement_note: None,
            reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DirectChangeText {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("acknowledgement_note")?;
        let field_1 = fields.optional("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            acknowledgement_note: field_0,
            reason: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DirectChangeText {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "acknowledgement_note", &self.acknowledgement_note)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DirectChangeText {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DirectChangeText {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
