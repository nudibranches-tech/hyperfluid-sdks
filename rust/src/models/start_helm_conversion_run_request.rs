// this file is @generated
use super::{helm_conversion_engine::HelmConversionEngine, workload_egress::WorkloadEgress};

/// `POST /runs`. `model` is not on it: the environment's settings choose it.
#[derive(Clone, Debug, PartialEq)]
pub struct StartHelmConversionRunRequest {
    /// The chart's directory, repository-relative; `.` is the root.
    pub chart_path: String,

    pub egress: Option<Option<WorkloadEgress>>,

    pub engine: HelmConversionEngine,

    /// What is converted, never what is pushed. Absent: the repository's
    /// default ref.
    pub r#ref: Option<Option<String>>,

    pub repository_id: uuid::Uuid,

    /// A values file, relative to the repository root.
    pub values_file: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StartHelmConversionRunRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        chart_path: impl Into<String>,
        engine: impl Into<HelmConversionEngine>,
        repository_id: uuid::Uuid,
    ) -> Self {
        Self {
            chart_path: chart_path.into(),
            egress: None,
            engine: engine.into(),
            r#ref: None,
            repository_id,
            values_file: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `ref`.
    #[must_use]
    pub fn r#ref(mut self, r#ref: impl Into<String>) -> Self {
        self.r#ref = Some(Some(r#ref.into()));
        self
    }

    /// Sends `ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_ref(mut self) -> Self {
        self.r#ref = Some(None);
        self
    }

    /// Sets `values_file`.
    #[must_use]
    pub fn values_file(mut self, values_file: impl Into<String>) -> Self {
        self.values_file = Some(Some(values_file.into()));
        self
    }

    /// Sends `values_file` as `null`, clearing it.
    #[must_use]
    pub fn clear_values_file(mut self) -> Self {
        self.values_file = Some(None);
        self
    }
}

impl crate::models::codec::Decode for StartHelmConversionRunRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("chart_path")?;
        let field_1 = fields.nullable("egress")?;
        let field_2 = fields.required("engine")?;
        let field_3 = fields.nullable("ref")?;
        let field_4 = fields.required("repository_id")?;
        let field_5 = fields.nullable("values_file")?;
        let rest = fields.rest()?;
        Ok(Self {
            chart_path: field_0,
            egress: field_1,
            engine: field_2,
            r#ref: field_3,
            repository_id: field_4,
            values_file: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StartHelmConversionRunRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("chart_path", &self.chart_path)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        out.put("engine", &self.engine)?;
        crate::models::codec::put_some(out, "ref", &self.r#ref)?;
        out.put("repository_id", &self.repository_id)?;
        crate::models::codec::put_some(out, "values_file", &self.values_file)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StartHelmConversionRunRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StartHelmConversionRunRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
