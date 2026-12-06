// this file is @generated
use super::{
    investigation_subject::InvestigationSubject, log_view::LogView,
    selected_log_line::SelectedLogLine,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateLogInvestigationRequest {
    /// 1 to 50 lines, at most 2000 characters each.
    pub lines: Vec<SelectedLogLine>,

    /// `sapience-logs` (the default) or `sapience-logs@next`; anything else is
    /// refused with `MODEL_NOT_ALLOWED_FOR_LOGS`.
    pub model: Option<Option<String>>,

    /// At most 2000 characters.
    pub question: Option<Option<String>>,

    pub subject: InvestigationSubject,

    pub view: LogView,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateLogInvestigationRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        lines: Vec<SelectedLogLine>,
        subject: impl Into<InvestigationSubject>,
        view: LogView,
    ) -> Self {
        Self {
            lines,
            model: None,
            question: None,
            subject: subject.into(),
            view,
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

    /// Sets `question`.
    #[must_use]
    pub fn question(mut self, question: impl Into<String>) -> Self {
        self.question = Some(Some(question.into()));
        self
    }

    /// Sends `question` as `null`, clearing it.
    #[must_use]
    pub fn clear_question(mut self) -> Self {
        self.question = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateLogInvestigationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("lines")?;
        let field_1 = fields.nullable("model")?;
        let field_2 = fields.nullable("question")?;
        let field_3 = fields.required("subject")?;
        let field_4 = fields.required("view")?;
        let rest = fields.rest()?;
        Ok(Self {
            lines: field_0,
            model: field_1,
            question: field_2,
            subject: field_3,
            view: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateLogInvestigationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("lines", &self.lines)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "question", &self.question)?;
        out.put("subject", &self.subject)?;
        out.put("view", &self.view)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateLogInvestigationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateLogInvestigationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
