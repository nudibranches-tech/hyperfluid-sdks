// this file is @generated
use super::{
    describe_area::DescribeArea, describe_origin::DescribeOrigin,
    describe_proposal::DescribeProposal, page_render::PageRender, row_status::RowStatus,
};

/// One proposal of a describe Change, as stored and as shown.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DescribeRow {
    pub area: DescribeArea,

    /// The Assistant wrote it (or named it, for a crawled page).
    pub by_ai: bool,

    /// "6 fields", "web · :8000".
    pub detail: Option<String>,

    /// `d1`, `d2`… in the order they were proposed.
    pub id: String,

    /// Why it cannot be kept as it is (it does not apply to the branch).
    pub issue: Option<String>,

    pub origin: DescribeOrigin,

    /// The page template a crawl found (`/batches/{id}`): what the Assistant names.
    pub page: Option<String>,

    pub proposal: DescribeProposal,

    pub render: Option<PageRender>,

    pub status: RowStatus,

    /// "Part app", "Entity batch", "QC lead", "/batches".
    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DescribeRow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        area: impl Into<DescribeArea>,
        by_ai: bool,
        id: impl Into<String>,
        origin: DescribeOrigin,
        proposal: impl Into<DescribeProposal>,
        status: impl Into<RowStatus>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            area: area.into(),
            by_ai,
            detail: None,
            id: id.into(),
            issue: None,
            origin,
            page: None,
            proposal: proposal.into(),
            render: None,
            status: status.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DescribeRow {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("area")?;
        let field_1 = fields.required("by_ai")?;
        let field_2 = fields.optional("detail")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.optional("issue")?;
        let field_5 = fields.required("origin")?;
        let field_6 = fields.optional("page")?;
        let field_7 = fields.required("proposal")?;
        let field_8 = fields.optional("render")?;
        let field_9 = fields.required("status")?;
        let field_10 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            area: field_0,
            by_ai: field_1,
            detail: field_2,
            id: field_3,
            issue: field_4,
            origin: field_5,
            page: field_6,
            proposal: field_7,
            render: field_8,
            status: field_9,
            title: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DescribeRow {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("area", &self.area)?;
        out.put("by_ai", &self.by_ai)?;
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "issue", &self.issue)?;
        out.put("origin", &self.origin)?;
        crate::models::codec::put_some(out, "page", &self.page)?;
        out.put("proposal", &self.proposal)?;
        crate::models::codec::put_some(out, "render", &self.render)?;
        out.put("status", &self.status)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DescribeRow {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DescribeRow {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
