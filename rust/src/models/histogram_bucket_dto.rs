// this file is @generated

/// A single volume-histogram bucket — a line count for one fixed time bucket.
/// Powers the logs explorer's volume-over-time bar chart above the entries
/// (ADR-0020). Unlike the sources facet, the histogram DOES reflect the active
/// search/level/pod/container filters and the query window.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HistogramBucketDto {
    /// Number of matching log lines in this bucket.
    pub count: i64,

    /// Bucket start (unix epoch seconds).
    pub ts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HistogramBucketDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i64, ts: i64) -> Self {
        Self {
            count,
            ts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HistogramBucketDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("ts")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            ts: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HistogramBucketDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("ts", &self.ts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HistogramBucketDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HistogramBucketDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
