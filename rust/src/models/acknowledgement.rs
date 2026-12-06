// this file is @generated

/// Who acknowledged a change, and when.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Acknowledgement {
    pub at: chrono::DateTime<chrono::Utc>,

    pub by: Option<uuid::Uuid>,

    pub display: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Acknowledgement {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(at: chrono::DateTime<chrono::Utc>, display: impl Into<String>) -> Self {
        Self {
            at,
            by: None,
            display: display.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Acknowledgement {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.optional("by")?;
        let field_2 = fields.required("display")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            by: field_1,
            display: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Acknowledgement {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "by", &self.by)?;
        out.put("display", &self.display)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Acknowledgement {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Acknowledgement {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
