// this file is @generated

/// A release named by its number, as a Change's "Live in Release N" links it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ReleaseRef {
    pub id: uuid::Uuid,

    pub number: Option<i32>,

    pub patch: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReleaseRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: uuid::Uuid, patch: i32) -> Self {
        Self {
            id,
            number: None,
            patch,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ReleaseRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.optional("number")?;
        let field_2 = fields.required("patch")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            number: field_1,
            patch: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReleaseRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "number", &self.number)?;
        out.put("patch", &self.patch)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReleaseRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReleaseRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
