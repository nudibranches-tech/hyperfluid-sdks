// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct DigestSignaturesRequest {
    /// Image manifest digests (`sha256:…`), at most 200.
    pub digests: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DigestSignaturesRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(digests: Vec<String>) -> Self {
        Self {
            digests,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DigestSignaturesRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("digests")?;
        let rest = fields.rest()?;
        Ok(Self {
            digests: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DigestSignaturesRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("digests", &self.digests)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DigestSignaturesRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DigestSignaturesRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
