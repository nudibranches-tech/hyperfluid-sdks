// this file is @generated
use super::{
    assistant_state::AssistantState, crawl_state::CrawlState, describe_counts::DescribeCounts,
    describe_row::DescribeRow,
};

/// A describe Change's proposals as the Spec tab reads them (`GET …/changes/{id}/describe`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DescribeView {
    pub assistant: AssistantState,

    pub change_id: uuid::Uuid,

    pub counts: DescribeCounts,

    pub crawl: CrawlState,

    pub rows: Vec<DescribeRow>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DescribeView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        assistant: AssistantState,
        change_id: uuid::Uuid,
        counts: DescribeCounts,
        crawl: CrawlState,
        rows: Vec<DescribeRow>,
    ) -> Self {
        Self {
            assistant,
            change_id,
            counts,
            crawl,
            rows,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DescribeView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("assistant")?;
        let field_1 = fields.required("change_id")?;
        let field_2 = fields.required("counts")?;
        let field_3 = fields.required("crawl")?;
        let field_4 = fields.required("rows")?;
        let rest = fields.rest()?;
        Ok(Self {
            assistant: field_0,
            change_id: field_1,
            counts: field_2,
            crawl: field_3,
            rows: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DescribeView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("assistant", &self.assistant)?;
        out.put("change_id", &self.change_id)?;
        out.put("counts", &self.counts)?;
        out.put("crawl", &self.crawl)?;
        out.put("rows", &self.rows)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DescribeView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DescribeView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
