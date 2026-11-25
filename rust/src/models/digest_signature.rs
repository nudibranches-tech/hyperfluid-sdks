// this file is @generated

/// The status of one digest, for the registry and workload views.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DigestSignature {
    pub digest: String,

    pub signed: bool,

    pub signers: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DigestSignature {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(digest: impl Into<String>, signed: bool, signers: Vec<String>) -> Self {
        Self {
            digest: digest.into(),
            signed,
            signers,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DigestSignature {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("digest")?;
        let field_1 = fields.required("signed")?;
        let field_2 = fields.required("signers")?;
        let rest = fields.rest()?;
        Ok(Self {
            digest: field_0,
            signed: field_1,
            signers: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DigestSignature {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("digest", &self.digest)?;
        out.put("signed", &self.signed)?;
        out.put("signers", &self.signers)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DigestSignature {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DigestSignature {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
