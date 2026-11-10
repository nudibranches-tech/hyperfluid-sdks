// this file is @generated

/// A single scanned container in a `WorkloadDetail`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerRow {
    pub container: String,

    pub image_digest: Option<String>,

    pub image_ref: String,

    pub init_container: bool,

    /// Platform machinery rather than the organization's own container.
    /// Always `false` in an organization-facing response (those rows are
    /// filtered out, see [`Audience`]); the cockpit renders it as a badge.
    pub internal: bool,

    pub last_termination_exit_code: Option<i32>,

    pub last_termination_reason: Option<String>,

    pub node: Option<String>,

    pub pod: String,

    pub pod_phase: String,

    pub pod_reason: Option<String>,

    pub ready: bool,

    pub restart_count: i32,

    pub runtime_class: Option<String>,

    pub waiting_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerRow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        container: impl Into<String>,
        image_ref: impl Into<String>,
        init_container: bool,
        internal: bool,
        pod: impl Into<String>,
        pod_phase: impl Into<String>,
        ready: bool,
        restart_count: i32,
    ) -> Self {
        Self {
            container: container.into(),
            image_digest: None,
            image_ref: image_ref.into(),
            init_container,
            internal,
            last_termination_exit_code: None,
            last_termination_reason: None,
            node: None,
            pod: pod.into(),
            pod_phase: pod_phase.into(),
            pod_reason: None,
            ready,
            restart_count,
            runtime_class: None,
            waiting_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerRow {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("container")?;
        let field_1 = fields.optional("image_digest")?;
        let field_2 = fields.required("image_ref")?;
        let field_3 = fields.required("init_container")?;
        let field_4 = fields.required("internal")?;
        let field_5 = fields.optional("last_termination_exit_code")?;
        let field_6 = fields.optional("last_termination_reason")?;
        let field_7 = fields.optional("node")?;
        let field_8 = fields.required("pod")?;
        let field_9 = fields.required("pod_phase")?;
        let field_10 = fields.optional("pod_reason")?;
        let field_11 = fields.required("ready")?;
        let field_12 = fields.required("restart_count")?;
        let field_13 = fields.optional("runtime_class")?;
        let field_14 = fields.optional("waiting_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            container: field_0,
            image_digest: field_1,
            image_ref: field_2,
            init_container: field_3,
            internal: field_4,
            last_termination_exit_code: field_5,
            last_termination_reason: field_6,
            node: field_7,
            pod: field_8,
            pod_phase: field_9,
            pod_reason: field_10,
            ready: field_11,
            restart_count: field_12,
            runtime_class: field_13,
            waiting_reason: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerRow {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("container", &self.container)?;
        crate::models::codec::put_some(out, "image_digest", &self.image_digest)?;
        out.put("image_ref", &self.image_ref)?;
        out.put("init_container", &self.init_container)?;
        out.put("internal", &self.internal)?;
        crate::models::codec::put_some(
            out,
            "last_termination_exit_code",
            &self.last_termination_exit_code,
        )?;
        crate::models::codec::put_some(
            out,
            "last_termination_reason",
            &self.last_termination_reason,
        )?;
        crate::models::codec::put_some(out, "node", &self.node)?;
        out.put("pod", &self.pod)?;
        out.put("pod_phase", &self.pod_phase)?;
        crate::models::codec::put_some(out, "pod_reason", &self.pod_reason)?;
        out.put("ready", &self.ready)?;
        out.put("restart_count", &self.restart_count)?;
        crate::models::codec::put_some(out, "runtime_class", &self.runtime_class)?;
        crate::models::codec::put_some(out, "waiting_reason", &self.waiting_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerRow {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerRow {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
