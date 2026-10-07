// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    container_row::ContainerRow, declared_network::DeclaredNetwork,
    image_scan_detail::ImageScanDetail, observed_flows::ObservedFlows, workload_row::WorkloadRow,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkloadDetail {
    pub containers: Vec<ContainerRow>,

    pub images: Vec<ImageScanDetail>,

    pub network: DeclaredNetwork,

    pub observed: ObservedFlows,

    pub workload: WorkloadRow,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
