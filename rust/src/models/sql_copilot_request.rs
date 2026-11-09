// this file is @generated
use super::sql_copilot_repair_context::SqlCopilotRepairContext;

#[derive(Clone, Debug, PartialEq)]
pub struct SqlCopilotRequest {
    /// Data Dock whose schema grounds the generation.
    pub data_dock_id: uuid::Uuid,

    /// Model override; defaults to the platform's generation model.
    pub model: Option<Option<String>>,

    /// The user's natural-language ask ("insert a daily rollup of order
    /// totals into a new table"). May be empty when `repair` drives the
    /// request.
    pub prompt: Option<String>,

    pub repair: Option<Option<SqlCopilotRepairContext>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SqlCopilotRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid) -> Self {
        Self {
            data_dock_id,
            model: None,
            prompt: None,
            repair: None,
            extra: serde_json::Map::new(),
        }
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

    /// Sets `prompt`.
    #[must_use]
    pub fn prompt(mut self, prompt: impl Into<String>) -> Self {
        self.prompt = Some(prompt.into());
        self
    }

    /// Sets `repair`.
    #[must_use]
    pub fn repair(mut self, repair: impl Into<SqlCopilotRepairContext>) -> Self {
        self.repair = Some(Some(repair.into()));
        self
    }

    /// Sends `repair` as `null`, clearing it.
    #[must_use]
    pub fn clear_repair(mut self) -> Self {
        self.repair = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SqlCopilotRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_dock_id")?;
        let field_1 = fields.nullable("model")?;
        let field_2 = fields.optional("prompt")?;
        let field_3 = fields.nullable("repair")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_dock_id: field_0,
            model: field_1,
            prompt: field_2,
            repair: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SqlCopilotRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "prompt", &self.prompt)?;
        crate::models::codec::put_some(out, "repair", &self.repair)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SqlCopilotRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SqlCopilotRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
