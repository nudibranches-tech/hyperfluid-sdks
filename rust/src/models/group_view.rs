// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GroupView {
    pub added_by: Option<uuid::Uuid>,

    pub by_platform: bool,

    pub id: uuid::Uuid,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GroupView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(by_platform: bool, id: uuid::Uuid, name: impl Into<String>) -> Self {
        Self {
            added_by: None,
            by_platform,
            id,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GroupView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("added_by")?;
        let field_1 = fields.required("by_platform")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            added_by: field_0,
            by_platform: field_1,
            id: field_2,
            name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GroupView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "added_by", &self.added_by)?;
        out.put("by_platform", &self.by_platform)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GroupView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GroupView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
