// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RescanResponse {
    pub queued: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RescanResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(queued: i64) -> Self {
        Self {
            queued,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RescanResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("queued")?;
        let rest = fields.rest()?;
        Ok(Self {
            queued: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RescanResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("queued", &self.queued)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RescanResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RescanResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
