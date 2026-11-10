// this file is @generated
use super::resource_tier::ResourceTier;

/// One row of the tier catalog: everything `ResourceTier::to_resource_requirements`
/// would put on a new container app's CRD spec, plus the derived bonus,
/// spelled out for direct display rather than requiring the frontend to
/// parse `"312m"`-style quantity strings.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceTierCatalogEntry {
    /// The free burst given away above the sold envelope
    /// (`cpu_limit_millis - entitlement_cpu_millis`).
    pub bonus_cpu_millis: i64,

    /// The burst ceiling: `CaasTierConfig::limit_ratio` of
    /// `entitlement_cpu_millis`, floored at `CaasTierConfig::limit_floor_millis`.
    pub cpu_limit_millis: i64,

    /// What the scheduler actually reserves: `CaasTierConfig::reserved_ratio`
    /// of `entitlement_cpu_millis`.
    pub cpu_request_millis: i64,

    /// What the customer buys and is billed for (ADR-0012 `× replicas`).
    pub entitlement_cpu_millis: i64,

    /// Memory request and limit (equal — RAM does not get a burst ceiling).
    pub memory: String,

    pub tier: ResourceTier,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceTierCatalogEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bonus_cpu_millis: i64,
        cpu_limit_millis: i64,
        cpu_request_millis: i64,
        entitlement_cpu_millis: i64,
        memory: impl Into<String>,
        tier: impl Into<ResourceTier>,
    ) -> Self {
        Self {
            bonus_cpu_millis,
            cpu_limit_millis,
            cpu_request_millis,
            entitlement_cpu_millis,
            memory: memory.into(),
            tier: tier.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceTierCatalogEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bonus_cpu_millis")?;
        let field_1 = fields.required("cpu_limit_millis")?;
        let field_2 = fields.required("cpu_request_millis")?;
        let field_3 = fields.required("entitlement_cpu_millis")?;
        let field_4 = fields.required("memory")?;
        let field_5 = fields.required("tier")?;
        let rest = fields.rest()?;
        Ok(Self {
            bonus_cpu_millis: field_0,
            cpu_limit_millis: field_1,
            cpu_request_millis: field_2,
            entitlement_cpu_millis: field_3,
            memory: field_4,
            tier: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceTierCatalogEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bonus_cpu_millis", &self.bonus_cpu_millis)?;
        out.put("cpu_limit_millis", &self.cpu_limit_millis)?;
        out.put("cpu_request_millis", &self.cpu_request_millis)?;
        out.put("entitlement_cpu_millis", &self.entitlement_cpu_millis)?;
        out.put("memory", &self.memory)?;
        out.put("tier", &self.tier)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceTierCatalogEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceTierCatalogEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
