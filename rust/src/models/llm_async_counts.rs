// this file is @generated

/// How many batches, async requests and files an organization has: the totals of the three
/// lists of the Deferred page, which show every row still stored (a row whose content is
/// deleted stays as metadata until the metadata retention ends, and still counts).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LlmAsyncCounts {
    pub batches: i64,

    pub files: i64,

    pub requests: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmAsyncCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(batches: i64, files: i64, requests: i64) -> Self {
        Self {
            batches,
            files,
            requests,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmAsyncCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("batches")?;
        let field_1 = fields.required("files")?;
        let field_2 = fields.required("requests")?;
        let rest = fields.rest()?;
        Ok(Self {
            batches: field_0,
            files: field_1,
            requests: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmAsyncCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("batches", &self.batches)?;
        out.put("files", &self.files)?;
        out.put("requests", &self.requests)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmAsyncCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmAsyncCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
