// this file is @generated
use super::workload_egress_status::WorkloadEgressStatus;

/// Runtime state of a Nextflow environment: its granted buckets, its unresolved allowlists.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NextflowCrdStatusResponse {
    pub egress: Option<WorkloadEgressStatus>,

    pub granted_buckets: Vec<String>,

    pub message: Option<String>,

    /// `Pending` | `Provisioning` | `Ready` | `Error` | `Unknown`.
    pub phase: String,

    pub runtime_image: Option<String>,

    /// `status.observedGeneration == metadata.generation`. Without it a spec
    /// the platform has not looked at yet and one it has looked at and cannot
    /// satisfy render identically - mirrors `AirflowCrdStatusResponse`.
    pub spec_observed: bool,

    pub task_namespace: Option<String>,

    pub work_volume_capacity: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowCrdStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        granted_buckets: Vec<String>,
        phase: impl Into<String>,
        spec_observed: bool,
    ) -> Self {
        Self {
            egress: None,
            granted_buckets,
            message: None,
            phase: phase.into(),
            runtime_image: None,
            spec_observed,
            task_namespace: None,
            work_volume_capacity: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NextflowCrdStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("egress")?;
        let field_1 = fields.required("granted_buckets")?;
        let field_2 = fields.optional("message")?;
        let field_3 = fields.required("phase")?;
        let field_4 = fields.optional("runtime_image")?;
        let field_5 = fields.required("spec_observed")?;
        let field_6 = fields.optional("task_namespace")?;
        let field_7 = fields.optional("work_volume_capacity")?;
        let rest = fields.rest()?;
        Ok(Self {
            egress: field_0,
            granted_buckets: field_1,
            message: field_2,
            phase: field_3,
            runtime_image: field_4,
            spec_observed: field_5,
            task_namespace: field_6,
            work_volume_capacity: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowCrdStatusResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        out.put("granted_buckets", &self.granted_buckets)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        out.put("spec_observed", &self.spec_observed)?;
        crate::models::codec::put_some(out, "task_namespace", &self.task_namespace)?;
        crate::models::codec::put_some(out, "work_volume_capacity", &self.work_volume_capacity)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowCrdStatusResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowCrdStatusResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
