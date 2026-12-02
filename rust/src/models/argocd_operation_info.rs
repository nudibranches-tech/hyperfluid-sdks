// this file is @generated
use super::argocd_operation_phase::ArgocdOperationPhase;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdOperationInfo {
    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Argo CD's text, sanitized.
    pub message: Option<String>,

    pub phase: ArgocdOperationPhase,

    pub resources_done: Option<i32>,

    pub resources_total: Option<i32>,

    pub revision: Option<String>,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdOperationInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<ArgocdOperationPhase>) -> Self {
        Self {
            finished_at: None,
            message: None,
            phase: phase.into(),
            resources_done: None,
            resources_total: None,
            revision: None,
            started_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdOperationInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("finished_at")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.required("phase")?;
        let field_3 = fields.optional("resources_done")?;
        let field_4 = fields.optional("resources_total")?;
        let field_5 = fields.optional("revision")?;
        let field_6 = fields.optional("started_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            finished_at: field_0,
            message: field_1,
            phase: field_2,
            resources_done: field_3,
            resources_total: field_4,
            revision: field_5,
            started_at: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdOperationInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "resources_done", &self.resources_done)?;
        crate::models::codec::put_some(out, "resources_total", &self.resources_total)?;
        crate::models::codec::put_some(out, "revision", &self.revision)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdOperationInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdOperationInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
