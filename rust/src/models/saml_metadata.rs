// this file is @generated
use super::saml_name_id_format::SamlNameIdFormat;

/// What a SAML metadata document says about the provider, to prefill a form.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SamlMetadata {
    pub idp_entity_id: Option<String>,

    pub name_id_format: Option<SamlNameIdFormat>,

    /// Base64 DER bodies.
    pub signing_certificates: Vec<String>,

    pub single_logout_service_url: Option<String>,

    pub single_sign_on_service_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SamlMetadata {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(signing_certificates: Vec<String>) -> Self {
        Self {
            idp_entity_id: None,
            name_id_format: None,
            signing_certificates,
            single_logout_service_url: None,
            single_sign_on_service_url: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SamlMetadata {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("idp_entity_id")?;
        let field_1 = fields.optional("name_id_format")?;
        let field_2 = fields.required("signing_certificates")?;
        let field_3 = fields.optional("single_logout_service_url")?;
        let field_4 = fields.optional("single_sign_on_service_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            idp_entity_id: field_0,
            name_id_format: field_1,
            signing_certificates: field_2,
            single_logout_service_url: field_3,
            single_sign_on_service_url: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SamlMetadata {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "idp_entity_id", &self.idp_entity_id)?;
        crate::models::codec::put_some(out, "name_id_format", &self.name_id_format)?;
        out.put("signing_certificates", &self.signing_certificates)?;
        crate::models::codec::put_some(
            out,
            "single_logout_service_url",
            &self.single_logout_service_url,
        )?;
        crate::models::codec::put_some(
            out,
            "single_sign_on_service_url",
            &self.single_sign_on_service_url,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SamlMetadata {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SamlMetadata {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
