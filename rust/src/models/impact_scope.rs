// this file is @generated
use super::environment_ref::EnvironmentRef;

/// Where the access would reach.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ImpactScope {
    pub environment: Option<EnvironmentRef>,

    /// The whole organization, environments created later included.
    pub everywhere: bool,

    pub scope_path: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImpactScope {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(everywhere: bool) -> Self {
        Self {
            environment: None,
            everywhere,
            scope_path: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImpactScope {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("environment")?;
        let field_1 = fields.required("everywhere")?;
        let field_2 = fields.optional("scope_path")?;
        let rest = fields.rest()?;
        Ok(Self {
            environment: field_0,
            everywhere: field_1,
            scope_path: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImpactScope {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "environment", &self.environment)?;
        out.put("everywhere", &self.everywhere)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImpactScope {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImpactScope {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
