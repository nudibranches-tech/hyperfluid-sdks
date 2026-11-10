// this file is @generated
use super::gpu_consumer_view::GpuConsumerView;

/// One GPU node's inventory + allocation, projected from `GpuNode.status`.
#[derive(Clone, Debug, PartialEq)]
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
    pub last_observed: Option<String>,

    /// Node name (== `GpuNode` CR name).
    pub node_name: String,

    /// GPU product model (from the `*.product-name` label).
    pub product_name: Option<String>,

    /// Node Ready & not cordoned / NoSchedule-tainted.
    pub schedulable: bool,

    /// Node taints, e.g. ["chimera-hdi=true:NoSchedule"].
    pub taints: Vec<String>,

    /// Vendor: "amd" | "nvidia".
    pub vendor: Option<String>,

    /// Per-device VRAM (from the `*.vram` label).
    pub vram_per_device: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for GpuNodeView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allocatable")?;
        let field_1 = fields.required("allocated")?;
        let field_2 = fields.required("capacity")?;
        let field_3 = fields.required("consumers")?;
        let field_4 = fields.required("free")?;
        let field_5 = fields.required("gpu_resource_key")?;
        let field_6 = fields.optional("last_observed")?;
        let field_7 = fields.required("node_name")?;
        let field_8 = fields.optional("product_name")?;
        let field_9 = fields.required("schedulable")?;
        let field_10 = fields.required("taints")?;
        let field_11 = fields.optional("vendor")?;
        let field_12 = fields.optional("vram_per_device")?;
        let rest = fields.rest()?;
        Ok(Self {
            allocatable: field_0,
            allocated: field_1,
            capacity: field_2,
            consumers: field_3,
            free: field_4,
            gpu_resource_key: field_5,
            last_observed: field_6,
            node_name: field_7,
            product_name: field_8,
            schedulable: field_9,
            taints: field_10,
            vendor: field_11,
            vram_per_device: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GpuNodeView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allocatable", &self.allocatable)?;
        out.put("allocated", &self.allocated)?;
        out.put("capacity", &self.capacity)?;
        out.put("consumers", &self.consumers)?;
        out.put("free", &self.free)?;
        out.put("gpu_resource_key", &self.gpu_resource_key)?;
        crate::models::codec::put_some(out, "last_observed", &self.last_observed)?;
        out.put("node_name", &self.node_name)?;
        crate::models::codec::put_some(out, "product_name", &self.product_name)?;
        out.put("schedulable", &self.schedulable)?;
        out.put("taints", &self.taints)?;
        crate::models::codec::put_some(out, "vendor", &self.vendor)?;
        crate::models::codec::put_some(out, "vram_per_device", &self.vram_per_device)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GpuNodeView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GpuNodeView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
