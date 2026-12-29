// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CheckImageSourceResponse {
    /// Identifies the check request, compared with `lastObservedCheckRequestedAt` to know that it
    /// was handled.
    pub requested_at: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CheckImageSourceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(requested_at: impl Into<String>) -> Self {
        Self {
            requested_at: requested_at.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CheckImageSourceResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("requested_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            requested_at: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CheckImageSourceResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("requested_at", &self.requested_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CheckImageSourceResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CheckImageSourceResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
