// this file is @generated

/// Body for `POST /ontology/generate` — points the copilot at a Data Dock
/// (and optionally narrows the grounding to one catalog/schema/table set).
#[derive(Clone, Debug, PartialEq)]
pub struct GenerateOntologyRequest {
    /// Narrow grounding to one catalog (defaults to every catalog visible
    /// through the dock).
    pub catalog: Option<Option<String>>,

    /// Data Dock whose schema grounds the generation (fetched with the
    /// caller's own JWT — same trust boundary as the dashboard copilot and
    /// the SQL editor).
    pub data_dock_id: uuid::Uuid,

    /// Free-form extra guidance appended to the system prompt ("skip the
    /// audit_* tables", "prefer plural display names in French"...).
    pub instructions: Option<Option<String>>,

    /// Model override; defaults to the platform's generation model.
    pub model: Option<Option<String>>,

    /// Narrow grounding to one schema within `catalog`.
    pub schema: Option<Option<String>>,

    /// Narrow grounding to specific tables (by name, any schema/catalog
    /// matched above). Empty means "every table in scope".
    pub tables: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GenerateOntologyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid) -> Self {
        Self {
            catalog: None,
            data_dock_id,
            instructions: None,
            model: None,
            schema: None,
            tables: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `catalog`.
    #[must_use]
    pub fn catalog(mut self, catalog: impl Into<String>) -> Self {
        self.catalog = Some(Some(catalog.into()));
        self
    }

    /// Sends `catalog` as `null`, clearing it.
    #[must_use]
    pub fn clear_catalog(mut self) -> Self {
        self.catalog = Some(None);
        self
    }

    /// Sets `instructions`.
    #[must_use]
    pub fn instructions(mut self, instructions: impl Into<String>) -> Self {
        self.instructions = Some(Some(instructions.into()));
        self
    }

    /// Sends `instructions` as `null`, clearing it.
    #[must_use]
    pub fn clear_instructions(mut self) -> Self {
        self.instructions = Some(None);
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(Some(model.into()));
        self
    }

    /// Sends `model` as `null`, clearing it.
    #[must_use]
    pub fn clear_model(mut self) -> Self {
        self.model = Some(None);
        self
    }

    /// Sets `schema`.
    #[must_use]
    pub fn schema(mut self, schema: impl Into<String>) -> Self {
        self.schema = Some(Some(schema.into()));
        self
    }

    /// Sends `schema` as `null`, clearing it.
    #[must_use]
    pub fn clear_schema(mut self) -> Self {
        self.schema = Some(None);
        self
    }

    /// Sets `tables`.
    #[must_use]
    pub fn tables(mut self, tables: impl Into<Vec<String>>) -> Self {
        self.tables = Some(tables.into());
        self
    }
}

impl crate::models::codec::Decode for GenerateOntologyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("catalog")?;
        let field_1 = fields.required("data_dock_id")?;
        let field_2 = fields.nullable("instructions")?;
        let field_3 = fields.nullable("model")?;
        let field_4 = fields.nullable("schema")?;
        let field_5 = fields.optional("tables")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog: field_0,
            data_dock_id: field_1,
            instructions: field_2,
            model: field_3,
            schema: field_4,
            tables: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GenerateOntologyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "catalog", &self.catalog)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "instructions", &self.instructions)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "schema", &self.schema)?;
        crate::models::codec::put_some(out, "tables", &self.tables)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GenerateOntologyRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GenerateOntologyRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
