// this file is @generated
use serde::{Deserialize, Serialize};

use super::gpu_consumer_view::GpuConsumerView;

/// One GPU node's inventory + allocation, projected from `GpuNode.status`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GpuNodeView {
    /// Allocatable GPUs (`Node.status.allocatable[key]`).
    pub allocatable: i32,

    /// GPUs claimed by scheduled workloads on this node.
    pub allocated: i32,

    /// Total GPUs on the node (`Node.status.capacity[key]`).
    pub capacity: i32,

    /// Workloads consuming GPUs on this node, tenancy-redacted (see
    /// [`GpuConsumerView`]).
    pub consumers: Vec<GpuConsumerView>,

    /// Free GPUs (`allocatable − allocated`).
    pub free: i32,

    /// GPU extended-resource key, e.g. "amd.com/gpu".
    pub gpu_resource_key: String,

    /// When the operator last observed this node (RFC3339).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_observed: Option<String>,

    /// Node name (== `GpuNode` CR name).
    pub node_name: String,

    /// GPU product model (from the `*.product-name` label).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub product_name: Option<String>,

    /// Node Ready & not cordoned / NoSchedule-tainted.
    pub schedulable: bool,

    /// Node taints, e.g. ["chimera-hdi=true:NoSchedule"].
    pub taints: Vec<String>,

    /// Vendor: "amd" | "nvidia".
    #[serde(skip_serializing_if = "Option::is_none")]
    pub vendor: Option<String>,

    /// Per-device VRAM (from the `*.vram` label).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub vram_per_device: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpuNodeView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allocatable: i32,
        allocated: i32,
        capacity: i32,
        consumers: Vec<GpuConsumerView>,
        free: i32,
        gpu_resource_key: impl Into<String>,
        node_name: impl Into<String>,
        schedulable: bool,
        taints: Vec<String>,
    ) -> Self {
        Self {
            allocatable,
            allocated,
            capacity,
            consumers,
            free,
            gpu_resource_key: gpu_resource_key.into(),
            last_observed: None,
            node_name: node_name.into(),
            product_name: None,
            schedulable,
            taints,
            vendor: None,
            vram_per_device: None,
            extra: serde_json::Map::new(),
        }
    }
}
