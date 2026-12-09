// this file is @generated
use super::{fact_origin::FactOrigin, ygg_resource_kind::YggResourceKind};

/// Infrastructure the Spec declares that is not a database: a bucket, a secret.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchResource {
    pub declared_in: FactOrigin,

    pub id: String,

    pub kind: YggResourceKind,

    pub name: String,

    pub part: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchResource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        declared_in: FactOrigin,
        id: impl Into<String>,
        kind: impl Into<YggResourceKind>,
        name: impl Into<String>,
        part: impl Into<String>,
    ) -> Self {
        Self {
            declared_in,
            id: id.into(),
            kind: kind.into(),
            name: name.into(),
            part: part.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchResource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("declared_in")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("part")?;
        let rest = fields.rest()?;
        Ok(Self {
            declared_in: field_0,
            id: field_1,
            kind: field_2,
            name: field_3,
            part: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchResource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("declared_in", &self.declared_in)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("part", &self.part)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchResource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchResource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
