// this file is @generated
use super::flink_deployment_action::FlinkDeploymentAction;

#[derive(Clone, Debug, PartialEq)]
pub struct FlinkDeploymentActionRequest {
    pub action: FlinkDeploymentAction,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkDeploymentActionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: impl Into<FlinkDeploymentAction>) -> Self {
        Self {
            action: action.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkDeploymentActionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkDeploymentActionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkDeploymentActionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkDeploymentActionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
