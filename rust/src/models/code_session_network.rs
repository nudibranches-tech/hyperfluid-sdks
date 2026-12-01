// this file is @generated
use super::{
    code_always_allowed_dto::CodeAlwaysAllowedDto,
    code_blocked_destination::CodeBlockedDestination,
    code_network_access_dto::CodeNetworkAccessDto,
};

/// The sandbox's network: what its profile opens and what was refused.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSessionNetwork {
    pub access: CodeNetworkAccessDto,

    /// Internet hosts the policy allows, as the operator applied it.
    pub allowed: Vec<String>,

    pub always_allowed: Vec<CodeAlwaysAllowedDto>,

    /// Refused destinations over the last `window_secs`, most recent first.
    pub blocked: Vec<CodeBlockedDestination>,

    /// `false` when flow visibility (Cilium Hubble) is off or did not
    /// answer: `blocked` is then empty without meaning nothing was refused.
    pub blocked_available: bool,

    /// The curated package registries are reachable.
    pub package_managers: bool,

    pub window_secs: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSessionNetwork {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access: impl Into<CodeNetworkAccessDto>,
        allowed: Vec<String>,
        always_allowed: Vec<CodeAlwaysAllowedDto>,
        blocked: Vec<CodeBlockedDestination>,
        blocked_available: bool,
        package_managers: bool,
        window_secs: i64,
    ) -> Self {
        Self {
            access: access.into(),
            allowed,
            always_allowed,
            blocked,
            blocked_available,
            package_managers,
            window_secs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSessionNetwork {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access")?;
        let field_1 = fields.required("allowed")?;
        let field_2 = fields.required("always_allowed")?;
        let field_3 = fields.required("blocked")?;
        let field_4 = fields.required("blocked_available")?;
        let field_5 = fields.required("package_managers")?;
        let field_6 = fields.required("window_secs")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            allowed: field_1,
            always_allowed: field_2,
            blocked: field_3,
            blocked_available: field_4,
            package_managers: field_5,
            window_secs: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSessionNetwork {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access", &self.access)?;
        out.put("allowed", &self.allowed)?;
        out.put("always_allowed", &self.always_allowed)?;
        out.put("blocked", &self.blocked)?;
        out.put("blocked_available", &self.blocked_available)?;
        out.put("package_managers", &self.package_managers)?;
        out.put("window_secs", &self.window_secs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSessionNetwork {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSessionNetwork {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
