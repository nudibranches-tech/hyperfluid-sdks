// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct VerifySignupRequestBody {
    pub code: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VerifySignupRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(code: impl Into<String>) -> Self {
        Self {
            code: code.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VerifySignupRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("code")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VerifySignupRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("code", &self.code)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VerifySignupRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VerifySignupRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
