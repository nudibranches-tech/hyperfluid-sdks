// this file is @generated
use super::{model_check::ModelCheck, readiness_item::ReadinessItem};

/// What `GET …/yggdrasil/readiness` returns: what the environment still needs, empty when an app
/// can go from a need to a running build.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SetupReadiness {
    pub items: Vec<ReadinessItem>,

    pub model: Option<ModelCheck>,

    /// Nothing blocks: Start is offered.
    pub ready: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetupReadiness {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<ReadinessItem>, ready: bool) -> Self {
        Self {
            items,
            model: None,
            ready,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetupReadiness {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("items")?;
        let field_1 = fields.optional("model")?;
        let field_2 = fields.required("ready")?;
        let rest = fields.rest()?;
        Ok(Self {
            items: field_0,
            model: field_1,
            ready: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetupReadiness {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetupReadiness {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetupReadiness {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
