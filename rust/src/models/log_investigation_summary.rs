// this file is @generated
use super::{
    investigation_subject_view::InvestigationSubjectView, run_outcome::RunOutcome,
    run_status::RunStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationSummary {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub feedback_useful: Option<bool>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    pub outcome: Option<RunOutcome>,

    pub question: Option<String>,

    pub status: RunStatus,

    pub steps_total: i32,

    pub subject: InvestigationSubjectView,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        status: impl Into<RunStatus>,
        steps_total: i32,
        subject: InvestigationSubjectView,
    ) -> Self {
        Self {
            created_at,
            feedback_useful: None,
            finished_at: None,
            id,
            outcome: None,
            question: None,
            status: status.into(),
            steps_total,
            subject,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("feedback_useful")?;
        let field_2 = fields.optional("finished_at")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.optional("outcome")?;
        let field_5 = fields.optional("question")?;
        let field_6 = fields.required("status")?;
        let field_7 = fields.required("steps_total")?;
        let field_8 = fields.required("subject")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            feedback_useful: field_1,
            finished_at: field_2,
            id: field_3,
            outcome: field_4,
            question: field_5,
            status: field_6,
            steps_total: field_7,
            subject: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "feedback_useful", &self.feedback_useful)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "question", &self.question)?;
        out.put("status", &self.status)?;
        out.put("steps_total", &self.steps_total)?;
        out.put("subject", &self.subject)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
