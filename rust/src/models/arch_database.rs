// this file is @generated
use super::{database_engine::DatabaseEngine, db_table::DbTable, fact_origin::FactOrigin};

/// Where a part keeps its data, with the tables its migrations create.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchDatabase {
    pub declared_in: FactOrigin,

    pub engine: DatabaseEngine,

    pub engine_from: FactOrigin,

    pub id: String,

    /// The directory of its migrations, from the repository root.
    pub migrations_dir: Option<String>,

    /// `app.db`, or the resource's name.
    pub name: String,

    pub part: String,

    /// The file of a SQLite database.
    pub path: Option<String>,

    pub tables: Vec<DbTable>,

    /// The volume it lives on.
    pub volume: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchDatabase {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        declared_in: FactOrigin,
        engine: impl Into<DatabaseEngine>,
        engine_from: FactOrigin,
        id: impl Into<String>,
        name: impl Into<String>,
        part: impl Into<String>,
        tables: Vec<DbTable>,
    ) -> Self {
        Self {
            declared_in,
            engine: engine.into(),
            engine_from,
            id: id.into(),
            migrations_dir: None,
            name: name.into(),
            part: part.into(),
            path: None,
            tables,
            volume: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchDatabase {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("declared_in")?;
        let field_1 = fields.required("engine")?;
        let field_2 = fields.required("engine_from")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.optional("migrations_dir")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("part")?;
        let field_7 = fields.optional("path")?;
        let field_8 = fields.required("tables")?;
        let field_9 = fields.optional("volume")?;
        let rest = fields.rest()?;
        Ok(Self {
            declared_in: field_0,
            engine: field_1,
            engine_from: field_2,
            id: field_3,
            migrations_dir: field_4,
            name: field_5,
            part: field_6,
            path: field_7,
            tables: field_8,
            volume: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchDatabase {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("declared_in", &self.declared_in)?;
        out.put("engine", &self.engine)?;
        out.put("engine_from", &self.engine_from)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "migrations_dir", &self.migrations_dir)?;
        out.put("name", &self.name)?;
        out.put("part", &self.part)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        out.put("tables", &self.tables)?;
        crate::models::codec::put_some(out, "volume", &self.volume)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchDatabase {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchDatabase {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
