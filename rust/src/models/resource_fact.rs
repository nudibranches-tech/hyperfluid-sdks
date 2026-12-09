// this file is @generated
use super::ygg_resource_kind::YggResourceKind;

/// A resource of the app, by kind and id.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceFact {
    pub id: String,

    pub kind: YggResourceKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceFact {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, kind: impl Into<YggResourceKind>) -> Self {
        Self {
            id: id.into(),
            kind: kind.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceFact {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            kind: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceFact {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceFact {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceFact {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
