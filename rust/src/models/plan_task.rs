// this file is @generated
use super::{plan_task_status::PlanTaskStatus, task_executor::TaskExecutor};

/// A Task of the current Plan with who does it and where it stands. These change without editing the Plan.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlanTask {
    pub executor: TaskExecutor,

    /// The row that holds the executor and the status.
    pub id: uuid::Uuid,

    pub key: String,

    pub status: PlanTaskStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlanTask {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        executor: TaskExecutor,
        id: uuid::Uuid,
        key: impl Into<String>,
        status: impl Into<PlanTaskStatus>,
    ) -> Self {
        Self {
            executor,
            id,
            key: key.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlanTask {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("executor")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            executor: field_0,
            id: field_1,
            key: field_2,
            status: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlanTask {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("executor", &self.executor)?;
        out.put("id", &self.id)?;
        out.put("key", &self.key)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlanTask {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlanTask {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
