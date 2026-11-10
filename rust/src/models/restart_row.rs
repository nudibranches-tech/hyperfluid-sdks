// this file is @generated
use super::workload_kind::WorkloadKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RestartRow {
    pub container: String,

    pub exit_code: Option<i32>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub kind: WorkloadKind,

    pub last_termination_reason: Option<String>,

    pub name: String,

    pub namespace: String,

    pub pod: String,

    pub restart_count: i32,

    pub restarts_1h: Option<i64>,

    pub restarts_24h: Option<i64>,

    pub waiting_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RestartRow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        container: impl Into<String>,
        kind: impl Into<WorkloadKind>,
        name: impl Into<String>,
        namespace: impl Into<String>,
        pod: impl Into<String>,
        restart_count: i32,
    ) -> Self {
        Self {
            container: container.into(),
            exit_code: None,
            finished_at: None,
            kind: kind.into(),
            last_termination_reason: None,
            name: name.into(),
            namespace: namespace.into(),
            pod: pod.into(),
            restart_count,
            restarts_1h: None,
            restarts_24h: None,
            waiting_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RestartRow {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("container")?;
        let field_1 = fields.optional("exit_code")?;
        let field_2 = fields.optional("finished_at")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.optional("last_termination_reason")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("namespace")?;
        let field_7 = fields.required("pod")?;
        let field_8 = fields.required("restart_count")?;
        let field_9 = fields.optional("restarts_1h")?;
        let field_10 = fields.optional("restarts_24h")?;
        let field_11 = fields.optional("waiting_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            container: field_0,
            exit_code: field_1,
            finished_at: field_2,
            kind: field_3,
            last_termination_reason: field_4,
            name: field_5,
            namespace: field_6,
            pod: field_7,
            restart_count: field_8,
            restarts_1h: field_9,
            restarts_24h: field_10,
            waiting_reason: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RestartRow {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("container", &self.container)?;
        crate::models::codec::put_some(out, "exit_code", &self.exit_code)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(
            out,
            "last_termination_reason",
            &self.last_termination_reason,
        )?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        out.put("pod", &self.pod)?;
        out.put("restart_count", &self.restart_count)?;
        crate::models::codec::put_some(out, "restarts_1h", &self.restarts_1h)?;
        crate::models::codec::put_some(out, "restarts_24h", &self.restarts_24h)?;
        crate::models::codec::put_some(out, "waiting_reason", &self.waiting_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RestartRow {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RestartRow {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
