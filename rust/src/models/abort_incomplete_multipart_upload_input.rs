// this file is @generated

/// "Clean up unfinished uploads".
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AbortIncompleteMultipartUploadInput {
    pub days_after_initiation: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AbortIncompleteMultipartUploadInput {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            days_after_initiation: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `days_after_initiation`.
    #[must_use]
    pub fn days_after_initiation(mut self, days_after_initiation: impl Into<i32>) -> Self {
        self.days_after_initiation = Some(days_after_initiation.into());
        self
    }
}

impl crate::models::codec::Decode for AbortIncompleteMultipartUploadInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("days_after_initiation")?;
        let rest = fields.rest()?;
        Ok(Self {
            days_after_initiation: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AbortIncompleteMultipartUploadInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "days_after_initiation", &self.days_after_initiation)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AbortIncompleteMultipartUploadInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AbortIncompleteMultipartUploadInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
