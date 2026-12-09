// this file is @generated
use super::origin_source::OriginSource;

/// The origin chip of a proposal: "yggdrasil.yaml l.4", "migrations/…_batches.sql l.3",
/// "Template Internal web app (Python) 1", "A-2 role 'QC lead'", "Crawled /batches · Build b-…",
/// "AI · app/routes.py l.12–40".
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DescribeOrigin {
    /// The Build a crawled page was rendered from.
    pub build_id: Option<uuid::Uuid>,

    /// What the source says: the role's words, the crawled page, the template's name.
    pub detail: Option<String>,

    /// The item it was read from (`a2`).
    pub item: Option<String>,

    /// The first line (1-based).
    pub line: Option<i32>,

    /// The last line, when it spans several.
    pub line_end: Option<i32>,

    /// The file (from the repository root), or the template's id.
    pub path: Option<String>,

    pub source: OriginSource,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DescribeOrigin {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(source: impl Into<OriginSource>) -> Self {
        Self {
            build_id: None,
            detail: None,
            item: None,
            line: None,
            line_end: None,
            path: None,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DescribeOrigin {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build_id")?;
        let field_1 = fields.optional("detail")?;
        let field_2 = fields.optional("item")?;
        let field_3 = fields.optional("line")?;
        let field_4 = fields.optional("line_end")?;
        let field_5 = fields.optional("path")?;
        let field_6 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            build_id: field_0,
            detail: field_1,
            item: field_2,
            line: field_3,
            line_end: field_4,
            path: field_5,
            source: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DescribeOrigin {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build_id", &self.build_id)?;
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        crate::models::codec::put_some(out, "item", &self.item)?;
        crate::models::codec::put_some(out, "line", &self.line)?;
        crate::models::codec::put_some(out, "line_end", &self.line_end)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DescribeOrigin {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DescribeOrigin {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
