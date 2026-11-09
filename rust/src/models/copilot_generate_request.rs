// this file is @generated
use super::{
    copilot_repair_context::CopilotRepairContext, copilot_turn::CopilotTurn,
    dashboard_widget::DashboardWidget,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CopilotGenerateRequest {
    pub current_widget: Option<Option<DashboardWidget>>,

    /// Data Dock whose schema grounds the generation.
    pub data_dock_id: uuid::Uuid,

    /// Titles of widgets already on the dashboard, so the copilot avoids
    /// duplicates and builds complementary ones (issue #2955).
    pub existing_widget_titles: Option<Vec<String>>,

    /// Prior conversation turns for context (issue #2955). Bounded server-side.
    pub history: Option<Vec<CopilotTurn>>,

    /// Model override; defaults to the platform's generation model.
    pub model: Option<Option<String>>,

    /// The user's natural-language ask ("bed occupancy by service, monthly").
    /// May be empty when `repair` drives the request.
    pub prompt: Option<String>,

    pub repair: Option<Option<CopilotRepairContext>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotGenerateRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid) -> Self {
        Self {
            current_widget: None,
            data_dock_id,
            existing_widget_titles: None,
            history: None,
            model: None,
            prompt: None,
            repair: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `current_widget`.
    #[must_use]
    pub fn current_widget(mut self, current_widget: impl Into<DashboardWidget>) -> Self {
        self.current_widget = Some(Some(current_widget.into()));
        self
    }

    /// Sends `current_widget` as `null`, clearing it.
    #[must_use]
    pub fn clear_current_widget(mut self) -> Self {
        self.current_widget = Some(None);
        self
    }

    /// Sets `existing_widget_titles`.
    #[must_use]
    pub fn existing_widget_titles(
        mut self,
        existing_widget_titles: impl Into<Vec<String>>,
    ) -> Self {
        self.existing_widget_titles = Some(existing_widget_titles.into());
        self
    }

    /// Sets `history`.
    #[must_use]
    pub fn history(mut self, history: impl Into<Vec<CopilotTurn>>) -> Self {
        self.history = Some(history.into());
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

    /// Sets `prompt`.
    #[must_use]
    pub fn prompt(mut self, prompt: impl Into<String>) -> Self {
        self.prompt = Some(prompt.into());
        self
    }

    /// Sets `repair`.
    #[must_use]
    pub fn repair(mut self, repair: impl Into<CopilotRepairContext>) -> Self {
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

impl crate::models::codec::Decode for CopilotGenerateRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("current_widget")?;
        let field_1 = fields.required("data_dock_id")?;
        let field_2 = fields.optional("existing_widget_titles")?;
        let field_3 = fields.optional("history")?;
        let field_4 = fields.nullable("model")?;
        let field_5 = fields.optional("prompt")?;
        let field_6 = fields.nullable("repair")?;
        let rest = fields.rest()?;
        Ok(Self {
            current_widget: field_0,
            data_dock_id: field_1,
            existing_widget_titles: field_2,
            history: field_3,
            model: field_4,
            prompt: field_5,
            repair: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CopilotGenerateRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "current_widget", &self.current_widget)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(
            out,
            "existing_widget_titles",
            &self.existing_widget_titles,
        )?;
        crate::models::codec::put_some(out, "history", &self.history)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "prompt", &self.prompt)?;
        crate::models::codec::put_some(out, "repair", &self.repair)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CopilotGenerateRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CopilotGenerateRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
