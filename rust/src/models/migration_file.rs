// this file is @generated

/// A migration file of the product's repository (`migrations/<YYYYMMDDHHMMSS>_<what>.sql`), as the
/// app applies it: by name order.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MigrationFile {
    /// The file name, what the app records in `schema_migrations`.
    pub name: String,

    /// From the repository root.
    pub path: String,

    pub sql: String,

    /// The tables it creates, alters or drops, each once, in order.
    pub tables: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MigrationFile {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        path: impl Into<String>,
        sql: impl Into<String>,
        tables: Vec<String>,
    ) -> Self {
        Self {
            name: name.into(),
            path: path.into(),
            sql: sql.into(),
            tables,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MigrationFile {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("path")?;
        let field_2 = fields.required("sql")?;
        let field_3 = fields.required("tables")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            path: field_1,
            sql: field_2,
            tables: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MigrationFile {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("path", &self.path)?;
        out.put("sql", &self.sql)?;
        out.put("tables", &self.tables)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MigrationFile {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MigrationFile {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
