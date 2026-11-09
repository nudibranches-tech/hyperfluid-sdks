// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateFakerTableRequest {
    pub name: String,

    pub sql_request: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateFakerTableRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, sql_request: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            sql_request: sql_request.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateFakerTableRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("sql_request")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            sql_request: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateFakerTableRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("sql_request", &self.sql_request)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateFakerTableRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateFakerTableRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
