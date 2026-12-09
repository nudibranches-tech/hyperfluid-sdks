// this file is @generated
use super::edge::Edge;

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct EdgeSpec {
    pub provides: Option<Vec<Edge>>,

    pub stores_in: Option<Vec<Edge>>,

    pub uses: Option<Vec<Edge>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EdgeSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            provides: None,
            stores_in: None,
            uses: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EdgeSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("provides")?;
        let field_1 = fields.optional("stores_in")?;
        let field_2 = fields.optional("uses")?;
        let rest = fields.rest()?;
        Ok(Self {
            provides: field_0,
            stores_in: field_1,
            uses: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EdgeSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "provides", &self.provides)?;
        crate::models::codec::put_some(out, "stores_in", &self.stores_in)?;
        crate::models::codec::put_some(out, "uses", &self.uses)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EdgeSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EdgeSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
