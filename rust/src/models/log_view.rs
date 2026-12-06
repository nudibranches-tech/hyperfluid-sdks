// this file is @generated

/// The window the user was looking at.
#[derive(Clone, Debug, PartialEq)]
pub struct LogView {
    pub end: chrono::DateTime<chrono::Utc>,

    pub start: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(end: chrono::DateTime<chrono::Utc>, start: chrono::DateTime<chrono::Utc>) -> Self {
        Self {
            end,
            start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("end")?;
        let field_1 = fields.required("start")?;
        let rest = fields.rest()?;
        Ok(Self {
            end: field_0,
            start: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("end", &self.end)?;
        out.put("start", &self.start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
