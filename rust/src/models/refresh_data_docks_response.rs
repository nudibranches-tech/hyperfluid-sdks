// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RefreshDataDocksResponse {
    pub message: String,

    pub refreshed_count: i32,

    pub total_count: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RefreshDataDocksResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, refreshed_count: i32, total_count: i32) -> Self {
        Self {
            message: message.into(),
            refreshed_count,
            total_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RefreshDataDocksResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("message")?;
        let field_1 = fields.required("refreshed_count")?;
        let field_2 = fields.required("total_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            refreshed_count: field_1,
            total_count: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RefreshDataDocksResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("message", &self.message)?;
        out.put("refreshed_count", &self.refreshed_count)?;
        out.put("total_count", &self.total_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RefreshDataDocksResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RefreshDataDocksResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
