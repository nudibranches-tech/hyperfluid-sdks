// this file is @generated

/// Lifecycle status of the Forgejo runner, derived from `ForgejoRunnerStatus`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ForgejoRunnerStatusResponse {
    /// Every FQDN the runner's network policy currently allows: registry
    /// hosts, extra FQDNs and the resolved allow-lists.
    pub effective_egress_fqdns: Vec<String>,

    /// CR generation the network policy was last rendered from.
    pub egress_observed_generation: Option<i64>,

    /// Human-readable status message (last error or transition reason).
    pub message: Option<String>,

    /// Name of the Pod currently managed by the operator.  `null` before the
    /// Pod is created or after it is deleted.
    pub observed_pod: Option<String>,

    /// Current lifecycle phase string
    /// (`"Pending"`, `"Provisioning"`, `"Registering"`, `"Running"`, `"Failed"`).
    /// `null` before the operator acts on the CR.
    pub phase: Option<String>,

    /// Whether the runner has successfully registered with its Forgejo instance.
    pub registered: bool,

    /// Names from `allowlists` that could not be resolved on the most recent
    /// reconcile — a dangling reference (the `EgressAllowlist` was deleted or
    /// never existed in this harbor). Non-empty means the runner's egress
    /// policy is narrower than `allowlists` implies.
    pub unresolved_allowlists: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForgejoRunnerStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        effective_egress_fqdns: Vec<String>,
        registered: bool,
        unresolved_allowlists: Vec<String>,
    ) -> Self {
        Self {
            effective_egress_fqdns,
            egress_observed_generation: None,
            message: None,
            observed_pod: None,
            phase: None,
            registered,
            unresolved_allowlists,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ForgejoRunnerStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("effective_egress_fqdns")?;
        let field_1 = fields.optional("egress_observed_generation")?;
        let field_2 = fields.optional("message")?;
        let field_3 = fields.optional("observed_pod")?;
        let field_4 = fields.optional("phase")?;
        let field_5 = fields.required("registered")?;
        let field_6 = fields.required("unresolved_allowlists")?;
        let rest = fields.rest()?;
        Ok(Self {
            effective_egress_fqdns: field_0,
            egress_observed_generation: field_1,
            message: field_2,
            observed_pod: field_3,
            phase: field_4,
            registered: field_5,
            unresolved_allowlists: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForgejoRunnerStatusResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("effective_egress_fqdns", &self.effective_egress_fqdns)?;
        crate::models::codec::put_some(
            out,
            "egress_observed_generation",
            &self.egress_observed_generation,
        )?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "observed_pod", &self.observed_pod)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("registered", &self.registered)?;
        out.put("unresolved_allowlists", &self.unresolved_allowlists)?;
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
