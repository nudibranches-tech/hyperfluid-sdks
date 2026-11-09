// this file is @generated

/// Aggregate run counts on a `NextflowResponse` - always from the same
/// `LEFT JOIN`/subquery the row itself came from, never a follow-up query.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NextflowRunCountsResponse {
    /// Runs in `Pending` or `Running`.
    pub active: i64,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowRunCountsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(active: i64, total: i64) -> Self {
        Self {
            active,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NextflowRunCountsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("active")?;
        let field_1 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            active: field_0,
            total: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowRunCountsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("active", &self.active)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowRunCountsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowRunCountsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
