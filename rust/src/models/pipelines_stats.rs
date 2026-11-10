// this file is @generated
use super::{pipeline_response_data::PipelineResponseData, pipeline_type_count::PipelineTypeCount};

/// Response for `GET /organizations/{organization_id}/pipelines/stats` — every
/// number the pipelines overview page needs, aggregated in SQL rather than
/// derived client-side from a fetched page of rows (which silently undercounts
/// past the list endpoint's page-size ceiling).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelinesStats {
    /// Pipelines currently scheduling runs (`suspended = false`).
    pub active: i64,

    /// Per-type counts, most common type first.
    pub by_type: Vec<PipelineTypeCount>,

    /// The most recently created pipelines, newest first. Capped at 6 to match
    /// `RECENT_LIMIT` in the console's `pipelines/overview.tsx`.
    pub recent: Vec<PipelineResponseData>,

    /// Pipelines with no new scheduled runs (`suspended = true`).
    pub suspended: i64,

    /// Total pipelines matching the request's scope, across every type and
    /// suspend state.
    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelinesStats {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        active: i64,
        by_type: Vec<PipelineTypeCount>,
        recent: Vec<PipelineResponseData>,
        suspended: i64,
        total: i64,
    ) -> Self {
        Self {
            active,
            by_type,
            recent,
            suspended,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelinesStats {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("active")?;
        let field_1 = fields.required("by_type")?;
        let field_2 = fields.required("recent")?;
        let field_3 = fields.required("suspended")?;
        let field_4 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            active: field_0,
            by_type: field_1,
            recent: field_2,
            suspended: field_3,
            total: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelinesStats {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("active", &self.active)?;
        out.put("by_type", &self.by_type)?;
        out.put("recent", &self.recent)?;
        out.put("suspended", &self.suspended)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelinesStats {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelinesStats {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
