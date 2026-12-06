// this file is @generated

/// Who a write is for.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PrincipalRef {
    pub display: String,

    pub id: uuid::Uuid,

    /// `user`: requests are made by, and grant to, people.
    pub principal_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrincipalRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        display: impl Into<String>,
        id: uuid::Uuid,
        principal_type: impl Into<String>,
    ) -> Self {
        Self {
            display: display.into(),
            id,
            principal_type: principal_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrincipalRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("display")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("principal_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            display: field_0,
            id: field_1,
            principal_type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrincipalRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("display", &self.display)?;
        out.put("id", &self.id)?;
        out.put("principal_type", &self.principal_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrincipalRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrincipalRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
