// this file is @generated
use super::{
    container_row::ContainerRow, declared_network::DeclaredNetwork,
    image_scan_detail::ImageScanDetail, observed_flows::ObservedFlows, workload_row::WorkloadRow,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkloadDetail {
    pub containers: Vec<ContainerRow>,

    pub images: Vec<ImageScanDetail>,

    pub network: DeclaredNetwork,

    pub observed: ObservedFlows,

    pub workload: WorkloadRow,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        containers: Vec<ContainerRow>,
        images: Vec<ImageScanDetail>,
        network: DeclaredNetwork,
        observed: ObservedFlows,
        workload: WorkloadRow,
    ) -> Self {
        Self {
            containers,
            images,
            network,
            observed,
            workload,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadDetail {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("containers")?;
        let field_1 = fields.required("images")?;
        let field_2 = fields.required("network")?;
        let field_3 = fields.required("observed")?;
        let field_4 = fields.required("workload")?;
        let rest = fields.rest()?;
        Ok(Self {
            containers: field_0,
            images: field_1,
            network: field_2,
            observed: field_3,
            workload: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadDetail {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("containers", &self.containers)?;
        out.put("images", &self.images)?;
        out.put("network", &self.network)?;
        out.put("observed", &self.observed)?;
        out.put("workload", &self.workload)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadDetail {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadDetail {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
