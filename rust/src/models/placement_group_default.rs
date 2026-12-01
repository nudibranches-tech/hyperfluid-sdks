// this file is @generated
use super::placement_source::PlacementSource;

/// The default a new workload of a product gets, and the level it comes from.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlacementGroupDefault {
    /// The group id (`shared-pool` included).
    pub group: String,

    pub source: PlacementSource,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlacementGroupDefault {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(group: impl Into<String>, source: impl Into<PlacementSource>) -> Self {
        Self {
            group: group.into(),
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlacementGroupDefault {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("group")?;
        let field_1 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            group: field_0,
            source: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlacementGroupDefault {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("group", &self.group)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlacementGroupDefault {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlacementGroupDefault {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
