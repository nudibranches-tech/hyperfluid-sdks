// this file is @generated
use super::check_method::CheckMethod;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LocalCheck {
    pub agent_id: String,

    /// Always `null` in v1 (`method: "source"`); serialized as `null`.
    pub artifact: Option<String>,

    pub invariant: String,

    pub method: CheckMethod,

    pub result: String,

    pub reviewed_paths: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LocalCheck {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        agent_id: impl Into<String>,
        invariant: impl Into<String>,
        method: impl Into<CheckMethod>,
        result: impl Into<String>,
        reviewed_paths: Vec<String>,
    ) -> Self {
        Self {
            agent_id: agent_id.into(),
            artifact: None,
            invariant: invariant.into(),
            method: method.into(),
            result: result.into(),
            reviewed_paths,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LocalCheck {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("agent_id")?;
        let field_1 = fields.optional("artifact")?;
        let field_2 = fields.required("invariant")?;
        let field_3 = fields.required("method")?;
        let field_4 = fields.required("result")?;
        let field_5 = fields.required("reviewed_paths")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent_id: field_0,
            artifact: field_1,
            invariant: field_2,
            method: field_3,
            result: field_4,
            reviewed_paths: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LocalCheck {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("agent_id", &self.agent_id)?;
        crate::models::codec::put_some(out, "artifact", &self.artifact)?;
        out.put("invariant", &self.invariant)?;
        out.put("method", &self.method)?;
        out.put("result", &self.result)?;
        out.put("reviewed_paths", &self.reviewed_paths)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LocalCheck {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LocalCheck {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
