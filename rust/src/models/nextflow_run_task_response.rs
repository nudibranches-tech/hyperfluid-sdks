// this file is @generated

/// One task pod of a `NextflowRun` - a pod `nf-k8s` created for one process
/// invocation, labelled with the run (ADR-0050 §3).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NextflowRunTaskResponse {
    /// Exit status of the task's container, once it has terminated.
    pub exit_code: Option<i32>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Termination message, same fallback as `reason` (for `Unschedulable`,
    /// the scheduler's own message), capped at [`MAX_TASK_MESSAGE_BYTES`].
    pub message: Option<String>,

    pub name: String,

    pub node: Option<String>,

    /// Pod phase, or `Terminating` while a deletion is pending.
    pub phase: String,

    /// `nextflow.io/processName`, when the pod carries it.
    pub process: Option<String>,

    /// Brief termination reason (`OOMKilled`, `Error`, …) from the
    /// container's own terminated state, or - when the container never ran
    /// at all - from the pod's own status (`DeadlineExceeded`, `Evicted`).
    /// A Pending pod the scheduler cannot place reports `Unschedulable`.
    pub reason: Option<String>,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    /// `nextflow.io/taskName`, when the pod carries it.
    pub task_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowRunTaskResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, phase: impl Into<String>) -> Self {
        Self {
            exit_code: None,
            finished_at: None,
            message: None,
            name: name.into(),
            node: None,
            phase: phase.into(),
            process: None,
            reason: None,
            started_at: None,
            task_name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NextflowRunTaskResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("exit_code")?;
        let field_1 = fields.optional("finished_at")?;
        let field_2 = fields.optional("message")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.optional("node")?;
        let field_5 = fields.required("phase")?;
        let field_6 = fields.optional("process")?;
        let field_7 = fields.optional("reason")?;
        let field_8 = fields.optional("started_at")?;
        let field_9 = fields.optional("task_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            exit_code: field_0,
            finished_at: field_1,
            message: field_2,
            name: field_3,
            node: field_4,
            phase: field_5,
            process: field_6,
            reason: field_7,
            started_at: field_8,
            task_name: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowRunTaskResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "exit_code", &self.exit_code)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "node", &self.node)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "process", &self.process)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        crate::models::codec::put_some(out, "task_name", &self.task_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowRunTaskResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowRunTaskResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
