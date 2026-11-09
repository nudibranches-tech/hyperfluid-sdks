// this file is @generated

/// A `(schema, table)` pair in a catalog's exposure allowlist.
#[derive(Clone, Debug, PartialEq)]
pub struct ExposedTableRef {
    pub schema_name: String,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExposedTableRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(schema_name: impl Into<String>, table_name: impl Into<String>) -> Self {
        Self {
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExposedTableRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("schema_name")?;
        let field_1 = fields.required("table_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            schema_name: field_0,
            table_name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExposedTableRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("schema_name", &self.schema_name)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExposedTableRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExposedTableRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
