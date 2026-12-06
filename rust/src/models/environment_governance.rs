// this file is @generated
use super::environment_label::EnvironmentLabel;

/// What an organization says about an environment.
#[derive(Clone, Debug, PartialEq)]
pub struct EnvironmentGovernance {
    pub classification: Option<EnvironmentLabel>,

    /// Whether members of the organization may find the environment by name in
    /// the directory, to ask for access to it.
    pub discoverable: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnvironmentGovernance {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(discoverable: bool) -> Self {
        Self {
            classification: None,
            discoverable,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `classification`.
    #[must_use]
    pub fn classification(mut self, classification: impl Into<EnvironmentLabel>) -> Self {
        self.classification = Some(classification.into());
        self
    }
}

impl crate::models::codec::Decode for EnvironmentGovernance {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("classification")?;
        let field_1 = fields.required("discoverable")?;
        let rest = fields.rest()?;
        Ok(Self {
            classification: field_0,
            discoverable: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnvironmentGovernance {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "classification", &self.classification)?;
        out.put("discoverable", &self.discoverable)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnvironmentGovernance {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnvironmentGovernance {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
