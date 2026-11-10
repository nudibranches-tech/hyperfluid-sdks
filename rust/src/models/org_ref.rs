// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgRef {
    pub organization_id: uuid::Uuid,

    pub slug: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(organization_id: uuid::Uuid) -> Self {
        Self {
            organization_id,
            slug: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("organization_id")?;
        let field_1 = fields.optional("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            organization_id: field_0,
            slug: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
