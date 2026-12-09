// this file is @generated
use super::db_column::DbColumn;

/// A table of the database as the migrations leave it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DbTable {
    pub columns: Vec<DbColumn>,

    /// The migration file that created it.
    pub created_in: String,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DbTable {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        columns: Vec<DbColumn>,
        created_in: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            columns,
            created_in: created_in.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DbTable {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("columns")?;
        let field_1 = fields.required("created_in")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            columns: field_0,
            created_in: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DbTable {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("columns", &self.columns)?;
        out.put("created_in", &self.created_in)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DbTable {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DbTable {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
