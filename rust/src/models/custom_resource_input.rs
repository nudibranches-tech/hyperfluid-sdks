// this file is @generated

/// Explicit CPU + memory for a "custom" flavor (#4275) — the alternative to
/// `resource_tier` for a customer whose workload sits between two catalog
/// tiers. Mutually exclusive with `resource_tier` on the request body: a
/// request setting both is rejected by [`resolve_resource_requirements`].
#[derive(Clone, Debug, PartialEq)]
pub struct CustomResourceInput {
    /// Sold/billed CPU entitlement, in millicores. Bounded by
    /// [`CUSTOM_CPU_MILLIS_MIN`]..=[`CUSTOM_CPU_MILLIS_MAX`] — the same span
    /// the tier catalog itself covers. Request and limit are derived from
    /// this value exactly like a tier's sold number (see
    /// [`custom_resource_requirements`]).
    pub cpu_millis: i64,

    /// Memory, in MiB. Bounded by
    /// [`CUSTOM_MEMORY_MIB_MIN`]..=[`CUSTOM_MEMORY_MIB_MAX`]. Request and
    /// limit are both set to this value — memory never gets a burst ceiling,
    /// the same rule every tier follows.
    pub memory_mib: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomResourceInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cpu_millis: i64, memory_mib: i64) -> Self {
        Self {
            cpu_millis,
            memory_mib,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CustomResourceInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cpu_millis")?;
        let field_1 = fields.required("memory_mib")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu_millis: field_0,
            memory_mib: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomResourceInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cpu_millis", &self.cpu_millis)?;
        out.put("memory_mib", &self.memory_mib)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomResourceInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomResourceInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
