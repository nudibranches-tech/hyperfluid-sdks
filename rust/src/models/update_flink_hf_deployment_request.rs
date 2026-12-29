// this file is @generated
use super::{
    flink_autoscaler_dto::FlinkAutoscalerDto, flink_iceberg_catalog_dto::FlinkIcebergCatalogDto,
    flink_job_dto::FlinkJobDto, flink_kafka_client_dto::FlinkKafkaClientDto,
    flink_postgres_dto::FlinkPostgresDto, flink_resources_dto::FlinkResourcesDto,
    flink_savepoint_policy_dto::FlinkSavepointPolicyDto,
    flink_task_manager_dto::FlinkTaskManagerDto,
};

/// A change to a deployment. Every field that is present replaces the stored one, and an
/// explicit `null` on `autoscaler` or `savepoints` removes it; `mode`,
/// the Flink version and the image cannot change (a new version goes through the
/// `upgrade_version` action, H32).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateFlinkHfDeploymentRequest {
    pub autoscaler: Option<Option<FlinkAutoscalerDto>>,

    pub iceberg_catalogs: Option<Option<Vec<FlinkIcebergCatalogDto>>>,

    pub job: Option<Option<FlinkJobDto>>,

    pub job_manager: Option<Option<FlinkResourcesDto>>,

    pub kafka_clients: Option<Option<Vec<FlinkKafkaClientDto>>>,

    pub postgres: Option<Option<Vec<FlinkPostgresDto>>>,

    pub savepoints: Option<Option<FlinkSavepointPolicyDto>>,

    pub task_manager: Option<Option<FlinkTaskManagerDto>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateFlinkHfDeploymentRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            autoscaler: None,
            iceberg_catalogs: None,
            job: None,
            job_manager: None,
            kafka_clients: None,
            postgres: None,
            savepoints: None,
            task_manager: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `autoscaler`.
    #[must_use]
    pub fn autoscaler(mut self, autoscaler: impl Into<FlinkAutoscalerDto>) -> Self {
        self.autoscaler = Some(Some(autoscaler.into()));
        self
    }

    /// Sends `autoscaler` as `null`, clearing it.
    #[must_use]
    pub fn clear_autoscaler(mut self) -> Self {
        self.autoscaler = Some(None);
        self
    }

    /// Sets `iceberg_catalogs`.
    #[must_use]
    pub fn iceberg_catalogs(
        mut self,
        iceberg_catalogs: impl Into<Vec<FlinkIcebergCatalogDto>>,
    ) -> Self {
        self.iceberg_catalogs = Some(Some(iceberg_catalogs.into()));
        self
    }

    /// Sends `iceberg_catalogs` as `null`, clearing it.
    #[must_use]
    pub fn clear_iceberg_catalogs(mut self) -> Self {
        self.iceberg_catalogs = Some(None);
        self
    }

    /// Sets `job`.
    #[must_use]
    pub fn job(mut self, job: impl Into<FlinkJobDto>) -> Self {
        self.job = Some(Some(job.into()));
        self
    }

    /// Sends `job` as `null`, clearing it.
    #[must_use]
    pub fn clear_job(mut self) -> Self {
        self.job = Some(None);
        self
    }

    /// Sets `job_manager`.
    #[must_use]
    pub fn job_manager(mut self, job_manager: impl Into<FlinkResourcesDto>) -> Self {
        self.job_manager = Some(Some(job_manager.into()));
        self
    }

    /// Sends `job_manager` as `null`, clearing it.
    #[must_use]
    pub fn clear_job_manager(mut self) -> Self {
        self.job_manager = Some(None);
        self
    }

    /// Sets `kafka_clients`.
    #[must_use]
    pub fn kafka_clients(mut self, kafka_clients: impl Into<Vec<FlinkKafkaClientDto>>) -> Self {
        self.kafka_clients = Some(Some(kafka_clients.into()));
        self
    }

    /// Sends `kafka_clients` as `null`, clearing it.
    #[must_use]
    pub fn clear_kafka_clients(mut self) -> Self {
        self.kafka_clients = Some(None);
        self
    }

    /// Sets `postgres`.
    #[must_use]
    pub fn postgres(mut self, postgres: impl Into<Vec<FlinkPostgresDto>>) -> Self {
        self.postgres = Some(Some(postgres.into()));
        self
    }

    /// Sends `postgres` as `null`, clearing it.
    #[must_use]
    pub fn clear_postgres(mut self) -> Self {
        self.postgres = Some(None);
        self
    }

    /// Sets `savepoints`.
    #[must_use]
    pub fn savepoints(mut self, savepoints: impl Into<FlinkSavepointPolicyDto>) -> Self {
        self.savepoints = Some(Some(savepoints.into()));
        self
    }

    /// Sends `savepoints` as `null`, clearing it.
    #[must_use]
    pub fn clear_savepoints(mut self) -> Self {
        self.savepoints = Some(None);
        self
    }

    /// Sets `task_manager`.
    #[must_use]
    pub fn task_manager(mut self, task_manager: impl Into<FlinkTaskManagerDto>) -> Self {
        self.task_manager = Some(Some(task_manager.into()));
        self
    }

    /// Sends `task_manager` as `null`, clearing it.
    #[must_use]
    pub fn clear_task_manager(mut self) -> Self {
        self.task_manager = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateFlinkHfDeploymentRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("autoscaler")?;
        let field_1 = fields.nullable("iceberg_catalogs")?;
        let field_2 = fields.nullable("job")?;
        let field_3 = fields.nullable("job_manager")?;
        let field_4 = fields.nullable("kafka_clients")?;
        let field_5 = fields.nullable("postgres")?;
        let field_6 = fields.nullable("savepoints")?;
        let field_7 = fields.nullable("task_manager")?;
        let rest = fields.rest()?;
        Ok(Self {
            autoscaler: field_0,
            iceberg_catalogs: field_1,
            job: field_2,
            job_manager: field_3,
            kafka_clients: field_4,
            postgres: field_5,
            savepoints: field_6,
            task_manager: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateFlinkHfDeploymentRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "autoscaler", &self.autoscaler)?;
        crate::models::codec::put_some(out, "iceberg_catalogs", &self.iceberg_catalogs)?;
        crate::models::codec::put_some(out, "job", &self.job)?;
        crate::models::codec::put_some(out, "job_manager", &self.job_manager)?;
        crate::models::codec::put_some(out, "kafka_clients", &self.kafka_clients)?;
        crate::models::codec::put_some(out, "postgres", &self.postgres)?;
        crate::models::codec::put_some(out, "savepoints", &self.savepoints)?;
        crate::models::codec::put_some(out, "task_manager", &self.task_manager)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateFlinkHfDeploymentRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateFlinkHfDeploymentRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
