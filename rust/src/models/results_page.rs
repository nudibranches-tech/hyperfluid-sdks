// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResultsPage {
    pub has_more: bool,

    pub rows: Vec<Vec<serde_json::Value>>,

    pub total_rows: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResultsPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(has_more: bool, rows: Vec<Vec<serde_json::Value>>, total_rows: i64) -> Self {
        Self {
            has_more,
            rows,
            total_rows,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResultsPage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("has_more")?;
        let field_1 = fields.required("rows")?;
        let field_2 = fields.required("total_rows")?;
        let rest = fields.rest()?;
        Ok(Self {
            has_more: field_0,
            rows: field_1,
            total_rows: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResultsPage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("has_more", &self.has_more)?;
        out.put("rows", &self.rows)?;
        out.put("total_rows", &self.total_rows)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResultsPage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResultsPage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
