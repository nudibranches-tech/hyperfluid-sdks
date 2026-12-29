// this file is @generated
use super::{
    flink_autoscaler_dto::FlinkAutoscalerDto, flink_deployment_mode_dto::FlinkDeploymentModeDto,
    flink_iceberg_catalog_dto::FlinkIcebergCatalogDto, flink_job_dto::FlinkJobDto,
    flink_kafka_client_dto::FlinkKafkaClientDto, flink_postgres_dto::FlinkPostgresDto,
    flink_resources_dto::FlinkResourcesDto, flink_savepoint_policy_dto::FlinkSavepointPolicyDto,
    flink_task_manager_dto::FlinkTaskManagerDto,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateFlinkHfDeploymentRequest {
    pub autoscaler: Option<Option<FlinkAutoscalerDto>>,

    /// A Flink version (`v2_2`). Absent: the platform's, resolved by the platform and then
    /// kept for the life of the deployment.
    pub flink_version: Option<Option<String>>,

    pub iceberg_catalogs: Option<Vec<FlinkIcebergCatalogDto>>,

    /// Needs `flink_version`. Absent: the platform's image of the version.
    pub image: Option<Option<String>>,

    pub job: Option<Option<FlinkJobDto>>,

    pub job_manager: FlinkResourcesDto,

    pub kafka_clients: Option<Vec<FlinkKafkaClientDto>>,

    pub mode: FlinkDeploymentModeDto,

    pub postgres: Option<Vec<FlinkPostgresDto>>,

    pub savepoints: Option<Option<FlinkSavepointPolicyDto>>,

    /// A `session` deployment only.
    pub sql_gateway: Option<Option<bool>>,

    pub task_manager: FlinkTaskManagerDto,

    /// Lowercase letters, digits and `-`, at most 40 characters; may not start with `hf-`.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateFlinkHfDeploymentRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        job_manager: FlinkResourcesDto,
        mode: impl Into<FlinkDeploymentModeDto>,
        task_manager: FlinkTaskManagerDto,
        name: impl Into<String>,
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
            name: name.into(),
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

    /// Sets `flink_version`.
    #[must_use]
    pub fn flink_version(mut self, flink_version: impl Into<String>) -> Self {
        self.flink_version = Some(Some(flink_version.into()));
        self
    }

    /// Sends `flink_version` as `null`, clearing it.
    #[must_use]
    pub fn clear_flink_version(mut self) -> Self {
        self.flink_version = Some(None);
        self
    }

    /// Sets `iceberg_catalogs`.
    #[must_use]
    pub fn iceberg_catalogs(
        mut self,
        iceberg_catalogs: impl Into<Vec<FlinkIcebergCatalogDto>>,
    ) -> Self {
        self.iceberg_catalogs = Some(iceberg_catalogs.into());
        self
    }

    /// Sets `image`.
    #[must_use]
    pub fn image(mut self, image: impl Into<String>) -> Self {
        self.image = Some(Some(image.into()));
        self
    }

    /// Sends `image` as `null`, clearing it.
    #[must_use]
    pub fn clear_image(mut self) -> Self {
        self.image = Some(None);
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

    /// Sets `kafka_clients`.
    #[must_use]
    pub fn kafka_clients(mut self, kafka_clients: impl Into<Vec<FlinkKafkaClientDto>>) -> Self {
        self.kafka_clients = Some(kafka_clients.into());
        self
    }

    /// Sets `postgres`.
    #[must_use]
    pub fn postgres(mut self, postgres: impl Into<Vec<FlinkPostgresDto>>) -> Self {
        self.postgres = Some(postgres.into());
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

    /// Sets `sql_gateway`.
    #[must_use]
    pub fn sql_gateway(mut self, sql_gateway: impl Into<bool>) -> Self {
        self.sql_gateway = Some(Some(sql_gateway.into()));
        self
    }

    /// Sends `sql_gateway` as `null`, clearing it.
    #[must_use]
    pub fn clear_sql_gateway(mut self) -> Self {
        self.sql_gateway = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateFlinkHfDeploymentRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("autoscaler")?;
        let field_1 = fields.nullable("flink_version")?;
        let field_2 = fields.optional("iceberg_catalogs")?;
        let field_3 = fields.nullable("image")?;
        let field_4 = fields.nullable("job")?;
        let field_5 = fields.required("job_manager")?;
        let field_6 = fields.optional("kafka_clients")?;
        let field_7 = fields.required("mode")?;
        let field_8 = fields.optional("postgres")?;
        let field_9 = fields.nullable("savepoints")?;
        let field_10 = fields.nullable("sql_gateway")?;
        let field_11 = fields.required("task_manager")?;
        let field_12 = fields.required("name")?;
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
            name: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateFlinkHfDeploymentRequest {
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
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateFlinkHfDeploymentRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateFlinkHfDeploymentRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
