// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateDomainVerificationRequestBody {
    /// Apex domain to verify ownership of, e.g. `acme.com`. Must be a lowercase
    /// fully-qualified domain name; immutable after creation.
    pub apex: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDomainVerificationRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(apex: impl Into<String>) -> Self {
        Self {
            apex: apex.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateDomainVerificationRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("apex")?;
        let rest = fields.rest()?;
        Ok(Self {
            apex: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateDomainVerificationRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("apex", &self.apex)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateDomainVerificationRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateDomainVerificationRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
