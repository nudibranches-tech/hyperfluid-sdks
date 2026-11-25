// this file is @generated
use super::digest_signature::DigestSignature;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DigestSignaturesResponse {
    pub signatures: Vec<DigestSignature>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DigestSignaturesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(signatures: Vec<DigestSignature>) -> Self {
        Self {
            signatures,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DigestSignaturesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("signatures")?;
        let rest = fields.rest()?;
        Ok(Self {
            signatures: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DigestSignaturesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("signatures", &self.signatures)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DigestSignaturesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DigestSignaturesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
