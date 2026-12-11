// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct OrganizationPolicies {
    pub mfa_required: bool,

    /// Members at the organization's verified domains must use its connection.
    pub sso_required: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationPolicies {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mfa_required: bool, sso_required: bool) -> Self {
        Self {
            mfa_required,
            sso_required,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrganizationPolicies {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("mfa_required")?;
        let field_1 = fields.required("sso_required")?;
        let rest = fields.rest()?;
        Ok(Self {
            mfa_required: field_0,
            sso_required: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationPolicies {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("mfa_required", &self.mfa_required)?;
        out.put("sso_required", &self.sso_required)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationPolicies {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationPolicies {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
