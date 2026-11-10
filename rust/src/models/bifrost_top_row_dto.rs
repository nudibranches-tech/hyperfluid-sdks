// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostTopRowDto {
    /// The dimension's key. For `dimension=table`/`tier`, a blank/"unclassified"
    /// key means the underlying events had no captured `table` (raw-SQL paths
    /// — ADR-0022 non-goal, no SQL parser yet).
    pub key: String,

    pub queries: i64,

    pub rows: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostTopRowDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, queries: i64) -> Self {
        Self {
            key: key.into(),
            queries,
            rows: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BifrostTopRowDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.required("queries")?;
        let field_2 = fields.optional("rows")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            queries: field_1,
            rows: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostTopRowDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        out.put("queries", &self.queries)?;
        crate::models::codec::put_some(out, "rows", &self.rows)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BifrostTopRowDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BifrostTopRowDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
