// this file is @generated
use super::{plan_task_status::PlanTaskStatus, task_executor::TaskExecutor};

/// Reassigns or moves a Task: not an edit of the Plan, so no approval is voided.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateTaskRequest {
    pub executor: Option<Option<TaskExecutor>>,

    pub status: Option<Option<PlanTaskStatus>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateTaskRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            executor: None,
            status: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `executor`.
    #[must_use]
    pub fn executor(mut self, executor: impl Into<TaskExecutor>) -> Self {
        self.executor = Some(Some(executor.into()));
        self
    }

    /// Sends `executor` as `null`, clearing it.
    #[must_use]
    pub fn clear_executor(mut self) -> Self {
        self.executor = Some(None);
        self
    }

    /// Sets `status`.
    #[must_use]
    pub fn status(mut self, status: impl Into<PlanTaskStatus>) -> Self {
        self.status = Some(Some(status.into()));
        self
    }

    /// Sends `status` as `null`, clearing it.
    #[must_use]
    pub fn clear_status(mut self) -> Self {
        self.status = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateTaskRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("executor")?;
        let field_1 = fields.nullable("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            executor: field_0,
            status: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateTaskRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "executor", &self.executor)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateTaskRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateTaskRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
