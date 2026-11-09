// this file is @generated
use super::data_verb_decision::DataVerbDecision;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EffectiveDataAccessResponse {
    pub catalog: String,

    pub data_dock_id: uuid::Uuid,

    pub schema: String,

    pub table: String,

    /// One decision per verb, in the order describe, select, insert, update,
    /// delete, annotate, alter, create, drop.
    pub verbs: Vec<DataVerbDecision>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EffectiveDataAccessResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog: impl Into<String>,
        data_dock_id: uuid::Uuid,
        schema: impl Into<String>,
        table: impl Into<String>,
        verbs: Vec<DataVerbDecision>,
    ) -> Self {
        Self {
            catalog: catalog.into(),
            data_dock_id,
            schema: schema.into(),
            table: table.into(),
            verbs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EffectiveDataAccessResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog")?;
        let field_1 = fields.required("data_dock_id")?;
        let field_2 = fields.required("schema")?;
        let field_3 = fields.required("table")?;
        let field_4 = fields.required("verbs")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog: field_0,
            data_dock_id: field_1,
            schema: field_2,
            table: field_3,
            verbs: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EffectiveDataAccessResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog", &self.catalog)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("schema", &self.schema)?;
        out.put("table", &self.table)?;
        out.put("verbs", &self.verbs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EffectiveDataAccessResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EffectiveDataAccessResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
