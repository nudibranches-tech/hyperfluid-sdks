// this file is @generated
use super::{
    decision_surface::DecisionSurface, model_config::ModelConfig, model_resources::ModelResources,
    model_runtime::ModelRuntime, model_serving_phase::ModelServingPhase, model_type::ModelType,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelServingResponse {
    pub config: ModelConfig,

    /// The decision surfaces this serving exposes, as published by the
    /// operator (decision servings only; `None` otherwise).
    pub decision_surfaces: Option<Vec<DecisionSurface>>,

    /// Human-readable display name
    pub display_name: String,

    /// `false` when the workload has been stopped (#3712) — still listed,
    /// still deletable, holding no GPU.
    pub enabled: bool,

    /// OpenAI-compatible endpoint
    pub endpoint: Option<String>,

    /// The human sentence behind [`Self::phase`]. For an unschedulable pod
    /// this is the SCHEDULER's own message, carried verbatim so the console
    /// can show it without kubectl (#3711).
    pub message: Option<String>,

    /// Model identifier
    pub model_id: String,

    pub model_type: ModelType,

    /// CRD resource name
    pub name: String,

    pub phase: Option<ModelServingPhase>,

    /// Ready replicas
    pub ready_replicas: i32,

    /// Machine-readable reason behind [`Self::phase`] — `Unschedulable`,
    /// `GpuBudgetExceeded`, `NotEntitled`… `None` while nothing is wrong.
    pub reason: Option<String>,

    pub resources: ModelResources,

    pub runtime: ModelRuntime,

    /// Total desired replicas
    pub total_replicas: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelServingResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config: ModelConfig,
        display_name: impl Into<String>,
        enabled: bool,
        model_id: impl Into<String>,
        model_type: impl Into<ModelType>,
        name: impl Into<String>,
        ready_replicas: i32,
        resources: ModelResources,
        runtime: impl Into<ModelRuntime>,
        total_replicas: i32,
    ) -> Self {
        Self {
            config,
            decision_surfaces: None,
            display_name: display_name.into(),
            enabled,
            endpoint: None,
            message: None,
            model_id: model_id.into(),
            model_type: model_type.into(),
            name: name.into(),
            phase: None,
            ready_replicas,
            reason: None,
            resources,
            runtime: runtime.into(),
            total_replicas,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelServingResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("config")?;
        let field_1 = fields.optional("decision_surfaces")?;
        let field_2 = fields.required("display_name")?;
        let field_3 = fields.required("enabled")?;
        let field_4 = fields.optional("endpoint")?;
        let field_5 = fields.optional("message")?;
        let field_6 = fields.required("model_id")?;
        let field_7 = fields.required("model_type")?;
        let field_8 = fields.required("name")?;
        let field_9 = fields.optional("phase")?;
        let field_10 = fields.required("ready_replicas")?;
        let field_11 = fields.optional("reason")?;
        let field_12 = fields.required("resources")?;
        let field_13 = fields.required("runtime")?;
        let field_14 = fields.required("total_replicas")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            decision_surfaces: field_1,
            display_name: field_2,
            enabled: field_3,
            endpoint: field_4,
            message: field_5,
            model_id: field_6,
            model_type: field_7,
            name: field_8,
            phase: field_9,
            ready_replicas: field_10,
            reason: field_11,
            resources: field_12,
            runtime: field_13,
            total_replicas: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelServingResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("config", &self.config)?;
        crate::models::codec::put_some(out, "decision_surfaces", &self.decision_surfaces)?;
        out.put("display_name", &self.display_name)?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("model_id", &self.model_id)?;
        out.put("model_type", &self.model_type)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("ready_replicas", &self.ready_replicas)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("resources", &self.resources)?;
        out.put("runtime", &self.runtime)?;
        out.put("total_replicas", &self.total_replicas)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelServingResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelServingResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
