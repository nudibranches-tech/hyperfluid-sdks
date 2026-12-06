// this file is @generated
use super::log_investigation_action::LogInvestigationAction;

/// One audited step of a log investigation run.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationLog {
    pub action: LogInvestigationAction,

    /// Runs deleted by a purge; steps or lines for the other actions.
    pub count: Option<i32>,

    /// The outcome of a `finished` run, the filters of a purge, the target of a
    /// model call: a short machine key, never free text from a log.
    pub detail: Option<String>,

    pub organization_id: uuid::Uuid,

    /// `users.id` or OIDC subject of whoever acted, as the audit entry's
    /// `oauth_id` names them; the run's owner for a run-scoped action.
    pub owner_id: Option<String>,

    /// `None` for a purge, which names no single run.
    pub run_id: Option<uuid::Uuid>,

    /// `container_app`, `managed_postgresql`, `organization`.
    pub subject_kind: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: impl Into<LogInvestigationAction>, organization_id: uuid::Uuid) -> Self {
        Self {
            action: action.into(),
            count: None,
            detail: None,
            organization_id,
            owner_id: None,
            run_id: None,
            subject_kind: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("count")?;
        let field_2 = fields.optional("detail")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.optional("owner_id")?;
        let field_5 = fields.optional("run_id")?;
        let field_6 = fields.optional("subject_kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            count: field_1,
            detail: field_2,
            organization_id: field_3,
            owner_id: field_4,
            run_id: field_5,
            subject_kind: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "count", &self.count)?;
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "owner_id", &self.owner_id)?;
        crate::models::codec::put_some(out, "run_id", &self.run_id)?;
        crate::models::codec::put_some(out, "subject_kind", &self.subject_kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
