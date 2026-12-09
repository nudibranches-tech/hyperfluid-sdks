// this file is @generated
use super::{ai_model::AiModel, preset::Preset, run_limits::RunLimits};

/// The preset of a catalog, its AI model, its run limits and the forge organization that holds its
/// repositories.
/// The catalog's harbor is the one whose forge and registry it uses (ADR-0060 D12): it is the
/// route's, never a setting.
#[derive(Clone, Debug, PartialEq)]
pub struct CatalogSettings {
    /// The organization on the forge that holds its repositories.
    pub forge_org: Option<String>,

    pub model: Option<AiModel>,

    pub preset: Preset,

    pub run_limits: Option<RunLimits>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogSettings {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(preset: impl Into<Preset>) -> Self {
        Self {
            forge_org: None,
            model: None,
            preset: preset.into(),
            run_limits: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `forge_org`.
    #[must_use]
    pub fn forge_org(mut self, forge_org: impl Into<String>) -> Self {
        self.forge_org = Some(forge_org.into());
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<AiModel>) -> Self {
        self.model = Some(model.into());
        self
    }

    /// Sets `run_limits`.
    #[must_use]
    pub fn run_limits(mut self, run_limits: impl Into<RunLimits>) -> Self {
        self.run_limits = Some(run_limits.into());
        self
    }
}

impl crate::models::codec::Decode for CatalogSettings {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("forge_org")?;
        let field_1 = fields.optional("model")?;
        let field_2 = fields.required("preset")?;
        let field_3 = fields.optional("run_limits")?;
        let rest = fields.rest()?;
        Ok(Self {
            forge_org: field_0,
            model: field_1,
            preset: field_2,
            run_limits: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CatalogSettings {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "forge_org", &self.forge_org)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("preset", &self.preset)?;
        crate::models::codec::put_some(out, "run_limits", &self.run_limits)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CatalogSettings {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CatalogSettings {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
