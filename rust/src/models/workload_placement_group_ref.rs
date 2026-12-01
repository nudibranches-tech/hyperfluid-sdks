// this file is @generated
use super::placement_source::PlacementSource;

/// One end of a placement: a group, named for the tenant.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkloadPlacementGroupRef {
    /// The group's name, as the platform administrator wrote it. `None` for
    /// the shared pool (the console names it from its translations) and for a
    /// group that no longer exists.
    pub display_name: Option<String>,

    /// The group id; `shared-pool` for the shared pool.
    pub group: String,

    /// Whether this is the built-in shared pool (D7).
    pub shared_pool: bool,

    pub source: PlacementSource,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadPlacementGroupRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        group: impl Into<String>,
        shared_pool: bool,
        source: impl Into<PlacementSource>,
    ) -> Self {
        Self {
            display_name: None,
            group: group.into(),
            shared_pool,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadPlacementGroupRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("display_name")?;
        let field_1 = fields.required("group")?;
        let field_2 = fields.required("shared_pool")?;
        let field_3 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            display_name: field_0,
            group: field_1,
            shared_pool: field_2,
            source: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadPlacementGroupRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("group", &self.group)?;
        out.put("shared_pool", &self.shared_pool)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadPlacementGroupRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadPlacementGroupRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
