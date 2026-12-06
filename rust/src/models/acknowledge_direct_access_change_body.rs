// this file is @generated

/// Why a change of access stands.
#[derive(Clone, Debug, PartialEq)]
pub struct AcknowledgeDirectAccessChangeBody {
    /// What the member checked and why the change is right; 2000 characters at
    /// most. Untrusted text for whoever reads it back.
    pub note: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AcknowledgeDirectAccessChangeBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(note: impl Into<String>) -> Self {
        Self {
            note: note.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AcknowledgeDirectAccessChangeBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("note")?;
        let rest = fields.rest()?;
        Ok(Self {
            note: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AcknowledgeDirectAccessChangeBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("note", &self.note)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AcknowledgeDirectAccessChangeBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AcknowledgeDirectAccessChangeBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
