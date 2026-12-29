// this file is @generated

/// A data dock the agent may read.
#[derive(Clone, Debug, PartialEq)]
pub struct AiAgentDataSourceDto {
    /// A data dock of the agent's own environment.
    pub data_dock_id: uuid::Uuid,

    /// The data dock's slug. Read from the data dock: the value sent in a request
    /// is ignored.
    pub slug: String,

    /// Fully-qualified tables (`catalog.schema.table`) the agent may read in
    /// this dock. Omitted or empty means the whole dock, which is what every
    /// agent created before this field gets.
    pub tables: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentDataSourceDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid, slug: impl Into<String>) -> Self {
        Self {
            data_dock_id,
            slug: slug.into(),
            tables: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `tables`.
    #[must_use]
    pub fn tables(mut self, tables: impl Into<Vec<String>>) -> Self {
        self.tables = Some(tables.into());
        self
    }
}

impl crate::models::codec::Decode for AiAgentDataSourceDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_dock_id")?;
        let field_1 = fields.required("slug")?;
        let field_2 = fields.optional("tables")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_dock_id: field_0,
            slug: field_1,
            tables: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentDataSourceDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "tables", &self.tables)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentDataSourceDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentDataSourceDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
