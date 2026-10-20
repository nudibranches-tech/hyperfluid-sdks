// this file is @generated
use serde::{Deserialize, Serialize};

use super::{instance_usage_dto::InstanceUsageDto, metric_point_dto::MetricPointDto};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ContainerAppUsageDto {
    pub app_id: uuid::Uuid,

    /// The vCPU sold per instance, in millicores: what a CPU percentage is
    /// read against. The instance may burst a little above it.
    pub cpu_allocation_millicores: i32,

    /// CPU in use, in millicores, summed over the app's instances. Every
    /// container of an instance counts, sidecars included, as on the app's
    /// own metrics panels.
    pub cpu_millicores: Vec<MetricPointDto>,

    /// Instances running at the end of the range, with their latest figures.
    pub instances: Vec<InstanceUsageDto>,

    /// The memory limit of each instance, in MiB. An instance that reaches it
    /// is killed and restarted.
    pub memory_limit_mib: i32,

    /// Memory working set, in MiB, summed over the app's instances (every
    /// container, sidecars included). Read against `memory_limit_mib`, the
    /// app container's own limit, it slightly overstates how close the app
    /// is to being killed when it runs a sidecar.
    pub memory_mib: Vec<MetricPointDto>,

    /// Container restarts over the range, replaced instances included.
    pub restarts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppUsageDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        app_id: uuid::Uuid,
        cpu_allocation_millicores: i32,
        cpu_millicores: Vec<MetricPointDto>,
        instances: Vec<InstanceUsageDto>,
        memory_limit_mib: i32,
        memory_mib: Vec<MetricPointDto>,
        restarts: i64,
    ) -> Self {
        Self {
            app_id,
            cpu_allocation_millicores,
            cpu_millicores,
            instances,
            memory_limit_mib,
            memory_mib,
            restarts,
            extra: serde_json::Map::new(),
        }
    }
}
