// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    fixable_counts::FixableCounts, image_ref::ImageRef, scan_state::ScanState,
    vulnerability_counts::VulnerabilityCounts, workload_kind::WorkloadKind,
};

/// One workload row — containers of a `(namespace, kind, name)` group rolled
/// up to the images they run and the worst-case posture across them.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkloadRow {
    pub containers: i64,

    pub counts: VulnerabilityCounts,

    pub egress_policy: bool,

    pub exposed: bool,

    pub exposure_hosts: Vec<String>,

    pub fixable: FixableCounts,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_slug: Option<String>,

    pub images: Vec<ImageRef>,

    pub ingress_policy: bool,

    /// Every container of this workload is platform machinery (the per-org
    /// OPA, the DataDock's Trino, Strimzi's entity operator…). Only ever
    /// `true` in a cockpit ([`Audience::Platform`]) response — an
    /// organization never sees such a workload at all.
    pub internal: bool,

    pub kind: WorkloadKind,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_termination_reason: Option<String>,

    pub name: String,

    pub namespace: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub organization_id: Option<uuid::Uuid>,

    pub restart_count: i32,

    pub risk_tier: i32,

    pub scan_state: ScanState,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub severity_max: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
        kind: WorkloadKind,
        name: impl Into<String>,
        namespace: impl Into<String>,
        restart_count: i32,
        risk_tier: i32,
        scan_state: ScanState,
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
            kind,
            last_termination_reason: None,
            name: name.into(),
            namespace: namespace.into(),
            organization_id: None,
            restart_count,
            risk_tier,
            scan_state,
            severity_max: None,
            extra: serde_json::Map::new(),
        }
    }
}
