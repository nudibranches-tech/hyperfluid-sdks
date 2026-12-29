// this file is @generated
use super::workload_egress_status::WorkloadEgressStatus;

/// Lifecycle status of the Forgejo runner, derived from `ForgejoRunnerStatus`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ForgejoRunnerStatusResponse {
    pub egress: Option<WorkloadEgressStatus>,

    /// Human-readable status message (last error or transition reason).
    pub message: Option<String>,

    /// Name of the Pod currently managed by the platform.  `null` before the
    /// Pod is created or after it is deleted.
    pub observed_pod: Option<String>,

    /// Current lifecycle phase string (`"Pending"`, `"Provisioning"`, `"Registering"`, `"Running"`,
    /// `"Failed"`). `null` until the platform has reported it.
    pub phase: Option<String>,

    /// Whether the runner has successfully registered with its Forgejo instance.
    pub registered: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForgejoRunnerStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(registered: bool) -> Self {
        Self {
            egress: None,
            message: None,
            observed_pod: None,
            phase: None,
            registered,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ForgejoRunnerStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("egress")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.optional("observed_pod")?;
        let field_3 = fields.optional("phase")?;
        let field_4 = fields.required("registered")?;
        let rest = fields.rest()?;
        Ok(Self {
            egress: field_0,
            message: field_1,
            observed_pod: field_2,
            phase: field_3,
            registered: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForgejoRunnerStatusResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "observed_pod", &self.observed_pod)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("registered", &self.registered)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ForgejoRunnerStatusResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ForgejoRunnerStatusResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
