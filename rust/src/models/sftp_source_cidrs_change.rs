// this file is @generated

/// An account's source restriction, before and after a change. `null` is no
/// restriction, `[]` no source allowed.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct SftpSourceCidrsChange {
    pub current: Option<Vec<String>>,

    pub previous: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpSourceCidrsChange {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            current: None,
            previous: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpSourceCidrsChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("current")?;
        let field_1 = fields.optional("previous")?;
        let rest = fields.rest()?;
        Ok(Self {
            current: field_0,
            previous: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpSourceCidrsChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "current", &self.current)?;
        crate::models::codec::put_some(out, "previous", &self.previous)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpSourceCidrsChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpSourceCidrsChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
