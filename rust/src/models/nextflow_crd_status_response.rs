// this file is @generated

/// Operator-owned runtime state read straight off the `Nextflow` CR status -
/// the fields the console DB does not cache (granted buckets, unresolved
/// allowlists) travel through here.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NextflowCrdStatusResponse {
    pub granted_buckets: Vec<String>,

    pub message: Option<String>,

    /// `Pending` | `Provisioning` | `Ready` | `Error` | `Unknown`.
    pub phase: String,

    pub runtime_image: Option<String>,

    /// `status.observedGeneration == metadata.generation`. Without it a spec
    /// the operator has not looked at yet and one it has looked at and cannot
    /// satisfy render identically - mirrors `AirflowCrdStatusResponse`.
    pub spec_observed: bool,

    pub task_namespace: Option<String>,

    pub unresolved_allowlists: Vec<String>,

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
        unresolved_allowlists: Vec<String>,
    ) -> Self {
        Self {
            granted_buckets,
            message: None,
            phase: phase.into(),
            runtime_image: None,
            spec_observed,
            task_namespace: None,
            unresolved_allowlists,
            work_volume_capacity: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NextflowCrdStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("granted_buckets")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.required("phase")?;
        let field_3 = fields.optional("runtime_image")?;
        let field_4 = fields.required("spec_observed")?;
        let field_5 = fields.optional("task_namespace")?;
        let field_6 = fields.required("unresolved_allowlists")?;
        let field_7 = fields.optional("work_volume_capacity")?;
        let rest = fields.rest()?;
        Ok(Self {
            granted_buckets: field_0,
            message: field_1,
            phase: field_2,
            runtime_image: field_3,
            spec_observed: field_4,
            task_namespace: field_5,
            unresolved_allowlists: field_6,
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
        out.put("granted_buckets", &self.granted_buckets)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        out.put("spec_observed", &self.spec_observed)?;
        crate::models::codec::put_some(out, "task_namespace", &self.task_namespace)?;
        out.put("unresolved_allowlists", &self.unresolved_allowlists)?;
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
