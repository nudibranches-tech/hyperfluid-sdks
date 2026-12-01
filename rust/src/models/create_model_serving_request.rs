// this file is @generated
use super::{
    decision_serving_config::DecisionServingConfig, model_runtime::ModelRuntime,
    model_type::ModelType,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateModelServingRequest {
    /// CPU request as a Kubernetes quantity (e.g. "4" or "500m"). Absent
    /// requests 2 cores. A transcription model on CPU takes its thread count
    /// from it.
    pub cpu: Option<Option<String>>,

    pub decision: Option<Option<DecisionServingConfig>>,

    /// Human-readable display name
    pub display_name: String,

    /// GPU count
    pub gpu: Option<i32>,

    /// Maximum model context length (optional, for generation models)
    pub max_model_len: Option<Option<i32>>,

    /// Memory request (e.g. "8Gi")
    pub memory: Option<String>,

    /// Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")
    pub model_id: String,

    pub model_type: ModelType,

    pub runtime: ModelRuntime,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateModelServingRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        display_name: impl Into<String>,
        model_id: impl Into<String>,
        model_type: impl Into<ModelType>,
        runtime: impl Into<ModelRuntime>,
    ) -> Self {
        Self {
            cpu: None,
            decision: None,
            display_name: display_name.into(),
            gpu: None,
            max_model_len: None,
            memory: None,
            model_id: model_id.into(),
            model_type: model_type.into(),
            runtime: runtime.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cpu`.
    #[must_use]
    pub fn cpu(mut self, cpu: impl Into<String>) -> Self {
        self.cpu = Some(Some(cpu.into()));
        self
    }

    /// Sends `cpu` as `null`, clearing it.
    #[must_use]
    pub fn clear_cpu(mut self) -> Self {
        self.cpu = Some(None);
        self
    }

    /// Sets `decision`.
    #[must_use]
    pub fn decision(mut self, decision: impl Into<DecisionServingConfig>) -> Self {
        self.decision = Some(Some(decision.into()));
        self
    }

    /// Sends `decision` as `null`, clearing it.
    #[must_use]
    pub fn clear_decision(mut self) -> Self {
        self.decision = Some(None);
        self
    }

    /// Sets `gpu`.
    #[must_use]
    pub fn gpu(mut self, gpu: impl Into<i32>) -> Self {
        self.gpu = Some(gpu.into());
        self
    }

    /// Sets `max_model_len`.
    #[must_use]
    pub fn max_model_len(mut self, max_model_len: impl Into<i32>) -> Self {
        self.max_model_len = Some(Some(max_model_len.into()));
        self
    }

    /// Sends `max_model_len` as `null`, clearing it.
    #[must_use]
    pub fn clear_max_model_len(mut self) -> Self {
        self.max_model_len = Some(None);
        self
    }

    /// Sets `memory`.
    #[must_use]
    pub fn memory(mut self, memory: impl Into<String>) -> Self {
        self.memory = Some(memory.into());
        self
    }
}

impl crate::models::codec::Decode for CreateModelServingRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("cpu")?;
        let field_1 = fields.nullable("decision")?;
        let field_2 = fields.required("display_name")?;
        let field_3 = fields.optional("gpu")?;
        let field_4 = fields.nullable("max_model_len")?;
        let field_5 = fields.optional("memory")?;
        let field_6 = fields.required("model_id")?;
        let field_7 = fields.required("model_type")?;
        let field_8 = fields.required("runtime")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu: field_0,
            decision: field_1,
            display_name: field_2,
            gpu: field_3,
            max_model_len: field_4,
            memory: field_5,
            model_id: field_6,
            model_type: field_7,
            runtime: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateModelServingRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cpu", &self.cpu)?;
        crate::models::codec::put_some(out, "decision", &self.decision)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "gpu", &self.gpu)?;
        crate::models::codec::put_some(out, "max_model_len", &self.max_model_len)?;
        crate::models::codec::put_some(out, "memory", &self.memory)?;
        out.put("model_id", &self.model_id)?;
        out.put("model_type", &self.model_type)?;
        out.put("runtime", &self.runtime)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateModelServingRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateModelServingRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
