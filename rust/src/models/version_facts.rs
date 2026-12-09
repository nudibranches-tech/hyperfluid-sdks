// this file is @generated
use super::{model_fact::ModelFact, resource_fact::ResourceFact};

/// What one version of an app touches, as the rules read it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VersionFacts {
    /// The parts exposed on their public route, as the deploy wires them (`wiring.expose`): the
    /// `web` parts of the version's `yggdrasil.yaml`. Reachable from outside the organization.
    pub exposed: Option<Vec<String>>,

    pub models: Vec<ModelFact>,

    /// The monthly ceiling of the app's model keys in Production, in credits (rounded up): the
    /// only cost the platform knows of an app before it runs.
    pub monthly_credits: i64,

    pub resources: Vec<ResourceFact>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VersionFacts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(models: Vec<ModelFact>, monthly_credits: i64, resources: Vec<ResourceFact>) -> Self {
        Self {
            exposed: None,
            models,
            monthly_credits,
            resources,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VersionFacts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("exposed")?;
        let field_1 = fields.required("models")?;
        let field_2 = fields.required("monthly_credits")?;
        let field_3 = fields.required("resources")?;
        let rest = fields.rest()?;
        Ok(Self {
            exposed: field_0,
            models: field_1,
            monthly_credits: field_2,
            resources: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VersionFacts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "exposed", &self.exposed)?;
        out.put("models", &self.models)?;
        out.put("monthly_credits", &self.monthly_credits)?;
        out.put("resources", &self.resources)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VersionFacts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VersionFacts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
