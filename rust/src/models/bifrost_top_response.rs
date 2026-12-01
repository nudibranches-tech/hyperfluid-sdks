// this file is @generated
use super::{bifrost_top_row_dto::BifrostTopRowDto, top_dimension::TopDimension};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostTopResponse {
    pub dimension: TopDimension,

    pub end: i64,

    /// The preset read (`1h`…), or `custom` for an explicit `from`/`to`.
    pub range: String,

    pub rows: Vec<BifrostTopRowDto>,

    pub start: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostTopResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        dimension: impl Into<TopDimension>,
        end: i64,
        range: impl Into<String>,
        rows: Vec<BifrostTopRowDto>,
        start: i64,
    ) -> Self {
        Self {
            dimension: dimension.into(),
            end,
            range: range.into(),
            rows,
            start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BifrostTopResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dimension")?;
        let field_1 = fields.required("end")?;
        let field_2 = fields.required("range")?;
        let field_3 = fields.required("rows")?;
        let field_4 = fields.required("start")?;
        let rest = fields.rest()?;
        Ok(Self {
            dimension: field_0,
            end: field_1,
            range: field_2,
            rows: field_3,
            start: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostTopResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dimension", &self.dimension)?;
        out.put("end", &self.end)?;
        out.put("range", &self.range)?;
        out.put("rows", &self.rows)?;
        out.put("start", &self.start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BifrostTopResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BifrostTopResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
