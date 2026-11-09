// this file is @generated
use super::{instance_usage_dto::InstanceUsageDto, metric_point_dto::MetricPointDto};

#[derive(Clone, Debug, PartialEq)]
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

impl crate::models::codec::Decode for ContainerAppUsageDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("app_id")?;
        let field_1 = fields.required("cpu_allocation_millicores")?;
        let field_2 = fields.required("cpu_millicores")?;
        let field_3 = fields.required("instances")?;
        let field_4 = fields.required("memory_limit_mib")?;
        let field_5 = fields.required("memory_mib")?;
        let field_6 = fields.required("restarts")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_id: field_0,
            cpu_allocation_millicores: field_1,
            cpu_millicores: field_2,
            instances: field_3,
            memory_limit_mib: field_4,
            memory_mib: field_5,
            restarts: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppUsageDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("app_id", &self.app_id)?;
        out.put("cpu_allocation_millicores", &self.cpu_allocation_millicores)?;
        out.put("cpu_millicores", &self.cpu_millicores)?;
        out.put("instances", &self.instances)?;
        out.put("memory_limit_mib", &self.memory_limit_mib)?;
        out.put("memory_mib", &self.memory_mib)?;
        out.put("restarts", &self.restarts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppUsageDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppUsageDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
