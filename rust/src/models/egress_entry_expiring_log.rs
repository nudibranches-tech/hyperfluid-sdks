// this file is @generated

/// An entry of the organization's egress list expires soon; the list's
/// managers were told.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressEntryExpiringLog {
    /// Display form of the entry (`example.com:443/TCP`, or the platform rule's name).
    pub destination: String,

    /// `platform-rule:<name>` for a reference, else the item key of the rule.
    pub entry_key: String,

    /// RFC 3339.
    pub expires_at: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressEntryExpiringLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: impl Into<String>,
        entry_key: impl Into<String>,
        expires_at: impl Into<String>,
    ) -> Self {
        Self {
            destination: destination.into(),
            entry_key: entry_key.into(),
            expires_at: expires_at.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressEntryExpiringLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination")?;
        let field_1 = fields.required("entry_key")?;
        let field_2 = fields.required("expires_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination: field_0,
            entry_key: field_1,
            expires_at: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressEntryExpiringLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination", &self.destination)?;
        out.put("entry_key", &self.entry_key)?;
        out.put("expires_at", &self.expires_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressEntryExpiringLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressEntryExpiringLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
