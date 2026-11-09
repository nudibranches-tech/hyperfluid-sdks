// this file is @generated
use super::copilot_widget_proposal::CopilotWidgetProposal;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CopilotGenerateResponse {
    /// Model that produced the proposals.
    pub model: String,

    /// Copilot commentary shown in the chat (assumptions, caveats).
    pub notes: Option<String>,

    pub widgets: Vec<CopilotWidgetProposal>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotGenerateResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(model: impl Into<String>, widgets: Vec<CopilotWidgetProposal>) -> Self {
        Self {
            model: model.into(),
            notes: None,
            widgets,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CopilotGenerateResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("model")?;
        let field_1 = fields.optional("notes")?;
        let field_2 = fields.required("widgets")?;
        let rest = fields.rest()?;
        Ok(Self {
            model: field_0,
            notes: field_1,
            widgets: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CopilotGenerateResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("model", &self.model)?;
        crate::models::codec::put_some(out, "notes", &self.notes)?;
        out.put("widgets", &self.widgets)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CopilotGenerateResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CopilotGenerateResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
