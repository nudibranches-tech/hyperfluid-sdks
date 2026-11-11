// this file is @generated
use super::saml_name_id_format::SamlNameIdFormat;

/// A SAML 2.0 upstream provider (Microsoft Entra ID, ADFS, Okta…).
#[derive(Clone, Debug, PartialEq)]
pub struct SamlSettings {
    /// Assertion attribute imported as the user's email.
    pub email_attribute: Option<String>,

    pub first_name_attribute: Option<String>,

    /// The upstream provider's entity ID (Entra: `https://sts.windows.net/<tenant>/`).
    pub idp_entity_id: String,

    pub last_name_attribute: Option<String>,

    pub name_id_format: Option<SamlNameIdFormat>,

    /// Assertion attribute identifying the user. Absent means the Subject NameID.
    pub principal_attribute: Option<String>,

    /// X.509 certificates the assertions are signed with, as PEM or base64 DER.
    /// At least one: unsigned assertions are refused. Read back as base64 DER.
    pub signing_certificates: Vec<String>,

    pub single_logout_service_url: Option<String>,

    pub single_sign_on_service_url: String,

    /// Entity ID presented to the provider. Absent means the organization realm's
    /// issuer URL (`<keycloak>/realms/<organization>`).
    pub sp_entity_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SamlSettings {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        idp_entity_id: impl Into<String>,
        signing_certificates: Vec<String>,
        single_sign_on_service_url: impl Into<String>,
    ) -> Self {
        Self {
            email_attribute: None,
            first_name_attribute: None,
            idp_entity_id: idp_entity_id.into(),
            last_name_attribute: None,
            name_id_format: None,
            principal_attribute: None,
            signing_certificates,
            single_logout_service_url: None,
            single_sign_on_service_url: single_sign_on_service_url.into(),
            sp_entity_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `email_attribute`.
    #[must_use]
    pub fn email_attribute(mut self, email_attribute: impl Into<String>) -> Self {
        self.email_attribute = Some(email_attribute.into());
        self
    }

    /// Sets `first_name_attribute`.
    #[must_use]
    pub fn first_name_attribute(mut self, first_name_attribute: impl Into<String>) -> Self {
        self.first_name_attribute = Some(first_name_attribute.into());
        self
    }

    /// Sets `last_name_attribute`.
    #[must_use]
    pub fn last_name_attribute(mut self, last_name_attribute: impl Into<String>) -> Self {
        self.last_name_attribute = Some(last_name_attribute.into());
        self
    }

    /// Sets `name_id_format`.
    #[must_use]
    pub fn name_id_format(mut self, name_id_format: impl Into<SamlNameIdFormat>) -> Self {
        self.name_id_format = Some(name_id_format.into());
        self
    }

    /// Sets `principal_attribute`.
    #[must_use]
    pub fn principal_attribute(mut self, principal_attribute: impl Into<String>) -> Self {
        self.principal_attribute = Some(principal_attribute.into());
        self
    }

    /// Sets `single_logout_service_url`.
    #[must_use]
    pub fn single_logout_service_url(
        mut self,
        single_logout_service_url: impl Into<String>,
    ) -> Self {
        self.single_logout_service_url = Some(single_logout_service_url.into());
        self
    }

    /// Sets `sp_entity_id`.
    #[must_use]
    pub fn sp_entity_id(mut self, sp_entity_id: impl Into<String>) -> Self {
        self.sp_entity_id = Some(sp_entity_id.into());
        self
    }
}

impl crate::models::codec::Decode for SamlSettings {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("email_attribute")?;
        let field_1 = fields.optional("first_name_attribute")?;
        let field_2 = fields.required("idp_entity_id")?;
        let field_3 = fields.optional("last_name_attribute")?;
        let field_4 = fields.optional("name_id_format")?;
        let field_5 = fields.optional("principal_attribute")?;
        let field_6 = fields.required("signing_certificates")?;
        let field_7 = fields.optional("single_logout_service_url")?;
        let field_8 = fields.required("single_sign_on_service_url")?;
        let field_9 = fields.optional("sp_entity_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            email_attribute: field_0,
            first_name_attribute: field_1,
            idp_entity_id: field_2,
            last_name_attribute: field_3,
            name_id_format: field_4,
            principal_attribute: field_5,
            signing_certificates: field_6,
            single_logout_service_url: field_7,
            single_sign_on_service_url: field_8,
            sp_entity_id: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SamlSettings {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "email_attribute", &self.email_attribute)?;
        crate::models::codec::put_some(out, "first_name_attribute", &self.first_name_attribute)?;
        out.put("idp_entity_id", &self.idp_entity_id)?;
        crate::models::codec::put_some(out, "last_name_attribute", &self.last_name_attribute)?;
        crate::models::codec::put_some(out, "name_id_format", &self.name_id_format)?;
        crate::models::codec::put_some(out, "principal_attribute", &self.principal_attribute)?;
        out.put("signing_certificates", &self.signing_certificates)?;
        crate::models::codec::put_some(
            out,
            "single_logout_service_url",
            &self.single_logout_service_url,
        )?;
        out.put(
            "single_sign_on_service_url",
            &self.single_sign_on_service_url,
        )?;
        crate::models::codec::put_some(out, "sp_entity_id", &self.sp_entity_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SamlSettings {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SamlSettings {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
