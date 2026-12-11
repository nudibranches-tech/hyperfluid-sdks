// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrganizationDomain {
    pub name: String,

    /// DNS TXT record proving the domain: name and value to publish.
    pub verification_record_name: String,

    pub verification_record_value: String,

    pub verified: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationDomain {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        verification_record_name: impl Into<String>,
        verification_record_value: impl Into<String>,
        verified: bool,
    ) -> Self {
        Self {
            name: name.into(),
            verification_record_name: verification_record_name.into(),
            verification_record_value: verification_record_value.into(),
            verified,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrganizationDomain {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("verification_record_name")?;
        let field_2 = fields.required("verification_record_value")?;
        let field_3 = fields.required("verified")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            verification_record_name: field_1,
            verification_record_value: field_2,
            verified: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationDomain {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("verification_record_name", &self.verification_record_name)?;
        out.put("verification_record_value", &self.verification_record_value)?;
        out.put("verified", &self.verified)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationDomain {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationDomain {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
