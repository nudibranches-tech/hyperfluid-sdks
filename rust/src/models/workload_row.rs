// this file is @generated
use super::{
    fixable_counts::FixableCounts, image_ref::ImageRef, scan_state::ScanState,
    vulnerability_counts::VulnerabilityCounts, workload_kind::WorkloadKind,
};

/// One workload row — containers of a `(namespace, kind, name)` group rolled
/// up to the images they run and the worst-case posture across them.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkloadRow {
    pub containers: i64,

    pub counts: VulnerabilityCounts,

    pub egress_policy: bool,

    pub exposed: bool,

    pub exposure_hosts: Vec<String>,

    pub fixable: FixableCounts,

    pub harbor_id: Option<uuid::Uuid>,

    pub harbor_slug: Option<String>,

    pub images: Vec<ImageRef>,

    pub ingress_policy: bool,

    /// Every container of this workload is platform machinery (the per-org
    /// OPA, the DataDock's Trino, Strimzi's entity operator…). Only ever
    /// `true` in a cockpit ([`Audience::Platform`]) response — an
    /// organization never sees such a workload at all.
    pub internal: bool,

    pub kind: WorkloadKind,

    pub last_termination_reason: Option<String>,

    pub name: String,

    pub namespace: String,

    pub organization_id: Option<uuid::Uuid>,

    pub restart_count: i32,

    pub risk_tier: i32,

    pub scan_state: ScanState,

    pub severity_max: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadRow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        containers: i64,
        counts: VulnerabilityCounts,
        egress_policy: bool,
        exposed: bool,
        exposure_hosts: Vec<String>,
        fixable: FixableCounts,
        images: Vec<ImageRef>,
        ingress_policy: bool,
        internal: bool,
        kind: impl Into<WorkloadKind>,
        name: impl Into<String>,
        namespace: impl Into<String>,
        restart_count: i32,
        risk_tier: i32,
        scan_state: impl Into<ScanState>,
    ) -> Self {
        Self {
            containers,
            counts,
            egress_policy,
            exposed,
            exposure_hosts,
            fixable,
            harbor_id: None,
            harbor_slug: None,
            images,
            ingress_policy,
            internal,
            kind: kind.into(),
            last_termination_reason: None,
            name: name.into(),
            namespace: namespace.into(),
            organization_id: None,
            restart_count,
            risk_tier,
            scan_state: scan_state.into(),
            severity_max: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadRow {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("containers")?;
        let field_1 = fields.required("counts")?;
        let field_2 = fields.required("egress_policy")?;
        let field_3 = fields.required("exposed")?;
        let field_4 = fields.required("exposure_hosts")?;
        let field_5 = fields.required("fixable")?;
        let field_6 = fields.optional("harbor_id")?;
        let field_7 = fields.optional("harbor_slug")?;
        let field_8 = fields.required("images")?;
        let field_9 = fields.required("ingress_policy")?;
        let field_10 = fields.required("internal")?;
        let field_11 = fields.required("kind")?;
        let field_12 = fields.optional("last_termination_reason")?;
        let field_13 = fields.required("name")?;
        let field_14 = fields.required("namespace")?;
        let field_15 = fields.optional("organization_id")?;
        let field_16 = fields.required("restart_count")?;
        let field_17 = fields.required("risk_tier")?;
        let field_18 = fields.required("scan_state")?;
        let field_19 = fields.optional("severity_max")?;
        let rest = fields.rest()?;
        Ok(Self {
            containers: field_0,
            counts: field_1,
            egress_policy: field_2,
            exposed: field_3,
            exposure_hosts: field_4,
            fixable: field_5,
            harbor_id: field_6,
            harbor_slug: field_7,
            images: field_8,
            ingress_policy: field_9,
            internal: field_10,
            kind: field_11,
            last_termination_reason: field_12,
            name: field_13,
            namespace: field_14,
            organization_id: field_15,
            restart_count: field_16,
            risk_tier: field_17,
            scan_state: field_18,
            severity_max: field_19,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadRow {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("containers", &self.containers)?;
        out.put("counts", &self.counts)?;
        out.put("egress_policy", &self.egress_policy)?;
        out.put("exposed", &self.exposed)?;
        out.put("exposure_hosts", &self.exposure_hosts)?;
        out.put("fixable", &self.fixable)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "harbor_slug", &self.harbor_slug)?;
        out.put("images", &self.images)?;
        out.put("ingress_policy", &self.ingress_policy)?;
        out.put("internal", &self.internal)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(
            out,
            "last_termination_reason",
            &self.last_termination_reason,
        )?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        out.put("restart_count", &self.restart_count)?;
        out.put("risk_tier", &self.risk_tier)?;
        out.put("scan_state", &self.scan_state)?;
        crate::models::codec::put_some(out, "severity_max", &self.severity_max)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadRow {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadRow {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
