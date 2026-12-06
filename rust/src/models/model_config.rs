// this file is @generated
use super::{decision_serving_config::DecisionServingConfig, scheduling_policy::SchedulingPolicy};

/// Extra configuration for the model serving instance.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct ModelConfig {
    pub decision: Option<DecisionServingConfig>,

    /// Extra CLI arguments passed to the runtime
    pub extra_args: Option<Vec<String>>,

    /// Container image override (decision and transcription servings). Absent means the
    /// platform default, resolved at reconcile time and never written here,
    /// so an image bump reaches existing servings.
    pub image: Option<String>,

    /// Maximum model context length (vLLM --max-model-len)
    pub max_model_len: Option<i32>,

    pub scheduling_policy: Option<SchedulingPolicy>,

    /// Served model name override
    pub served_model_name: Option<String>,

    /// Custom storage URI (e.g. s3:// or pvc://)
    pub storage_uri: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            decision: None,
            extra_args: None,
            image: None,
            max_model_len: None,
            scheduling_policy: None,
            served_model_name: None,
            storage_uri: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("decision")?;
        let field_1 = fields.optional("extraArgs")?;
        let field_2 = fields.optional("image")?;
        let field_3 = fields.optional("maxModelLen")?;
        let field_4 = fields.optional("schedulingPolicy")?;
        let field_5 = fields.optional("servedModelName")?;
        let field_6 = fields.optional("storageUri")?;
        let rest = fields.rest()?;
        Ok(Self {
            decision: field_0,
            extra_args: field_1,
            image: field_2,
            max_model_len: field_3,
            scheduling_policy: field_4,
            served_model_name: field_5,
            storage_uri: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "decision", &self.decision)?;
        crate::models::codec::put_some(out, "extraArgs", &self.extra_args)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        crate::models::codec::put_some(out, "maxModelLen", &self.max_model_len)?;
        crate::models::codec::put_some(out, "schedulingPolicy", &self.scheduling_policy)?;
        crate::models::codec::put_some(out, "servedModelName", &self.served_model_name)?;
        crate::models::codec::put_some(out, "storageUri", &self.storage_uri)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
