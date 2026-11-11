// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDockSearchResultItem {
    /// The matching record, narrowed to `return_columns` (`columns` by default).
    pub record: serde_json::Value,

    /// Fused relevance score (higher = more relevant).
    pub score: f32,

    /// Which search legs contributed (e.g. ["fts", "vector"]).
    pub sources: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockSearchResultItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(record: serde_json::Value, score: f32, sources: Vec<String>) -> Self {
        Self {
            record,
            score,
            sources,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDockSearchResultItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("record")?;
        let field_1 = fields.required("score")?;
        let field_2 = fields.required("sources")?;
        let rest = fields.rest()?;
        Ok(Self {
            record: field_0,
            score: field_1,
            sources: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockSearchResultItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("record", &self.record)?;
        out.put("score", &self.score)?;
        out.put("sources", &self.sources)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDockSearchResultItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDockSearchResultItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
