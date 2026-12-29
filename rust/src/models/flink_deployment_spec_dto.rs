// this file is @generated
use super::{
    flink_autoscaler_dto::FlinkAutoscalerDto, flink_deployment_mode_dto::FlinkDeploymentModeDto,
    flink_iceberg_catalog_dto::FlinkIcebergCatalogDto, flink_job_dto::FlinkJobDto,
    flink_kafka_client_dto::FlinkKafkaClientDto, flink_postgres_dto::FlinkPostgresDto,
    flink_resources_dto::FlinkResourcesDto, flink_savepoint_policy_dto::FlinkSavepointPolicyDto,
    flink_task_manager_dto::FlinkTaskManagerDto,
};

/// What a deployment asks for. Stored verbatim as the row's `spec`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkDeploymentSpecDto {
    pub autoscaler: Option<FlinkAutoscalerDto>,

    /// A Flink version (`v2_2`). Absent: the platform's, resolved by the platform and then
    /// kept for the life of the deployment.
    pub flink_version: Option<String>,

    pub iceberg_catalogs: Option<Vec<FlinkIcebergCatalogDto>>,

    /// Needs `flink_version`. Absent: the platform's image of the version.
    pub image: Option<String>,

    pub job: Option<FlinkJobDto>,

    pub job_manager: FlinkResourcesDto,

    pub kafka_clients: Option<Vec<FlinkKafkaClientDto>>,

    pub mode: FlinkDeploymentModeDto,

    pub postgres: Option<Vec<FlinkPostgresDto>>,

    pub savepoints: Option<FlinkSavepointPolicyDto>,

    /// A `session` deployment only.
    pub sql_gateway: Option<bool>,

    pub task_manager: FlinkTaskManagerDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkDeploymentSpecDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        job_manager: FlinkResourcesDto,
        mode: impl Into<FlinkDeploymentModeDto>,
        task_manager: FlinkTaskManagerDto,
    ) -> Self {
        Self {
            autoscaler: None,
            flink_version: None,
            iceberg_catalogs: None,
            image: None,
            job: None,
            job_manager,
            kafka_clients: None,
            mode: mode.into(),
            postgres: None,
            savepoints: None,
            sql_gateway: None,
            task_manager,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkDeploymentSpecDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("autoscaler")?;
        let field_1 = fields.optional("flink_version")?;
        let field_2 = fields.optional("iceberg_catalogs")?;
        let field_3 = fields.optional("image")?;
        let field_4 = fields.optional("job")?;
        let field_5 = fields.required("job_manager")?;
        let field_6 = fields.optional("kafka_clients")?;
        let field_7 = fields.required("mode")?;
        let field_8 = fields.optional("postgres")?;
        let field_9 = fields.optional("savepoints")?;
        let field_10 = fields.optional("sql_gateway")?;
        let field_11 = fields.required("task_manager")?;
        let rest = fields.rest()?;
        Ok(Self {
            autoscaler: field_0,
            flink_version: field_1,
            iceberg_catalogs: field_2,
            image: field_3,
            job: field_4,
            job_manager: field_5,
            kafka_clients: field_6,
            mode: field_7,
            postgres: field_8,
            savepoints: field_9,
            sql_gateway: field_10,
            task_manager: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkDeploymentSpecDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "autoscaler", &self.autoscaler)?;
        crate::models::codec::put_some(out, "flink_version", &self.flink_version)?;
        crate::models::codec::put_some(out, "iceberg_catalogs", &self.iceberg_catalogs)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        crate::models::codec::put_some(out, "job", &self.job)?;
        out.put("job_manager", &self.job_manager)?;
        crate::models::codec::put_some(out, "kafka_clients", &self.kafka_clients)?;
        out.put("mode", &self.mode)?;
        crate::models::codec::put_some(out, "postgres", &self.postgres)?;
        crate::models::codec::put_some(out, "savepoints", &self.savepoints)?;
        crate::models::codec::put_some(out, "sql_gateway", &self.sql_gateway)?;
        out.put("task_manager", &self.task_manager)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkDeploymentSpecDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkDeploymentSpecDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
