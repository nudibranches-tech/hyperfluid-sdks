// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressManagerDto {
    pub display_name: String,

    /// `user` | `group` | `service_account`.
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressManagerDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(display_name: impl Into<String>, kind: impl Into<String>) -> Self {
        Self {
            display_name: display_name.into(),
            kind: kind.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressManagerDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("display_name")?;
        let field_1 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            display_name: field_0,
            kind: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressManagerDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("display_name", &self.display_name)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressManagerDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressManagerDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
