// this file is @generated
use super::code_network_access_dto::CodeNetworkAccessDto;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct CodeNetworkDto {
    pub access: Option<CodeNetworkAccessDto>,

    pub allowed_domains: Option<Vec<String>>,

    /// `limited` only; absent = on.
    pub package_managers: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeNetworkDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            access: None,
            allowed_domains: None,
            package_managers: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `access`.
    #[must_use]
    pub fn access(mut self, access: impl Into<CodeNetworkAccessDto>) -> Self {
        self.access = Some(access.into());
        self
    }

    /// Sets `allowed_domains`.
    #[must_use]
    pub fn allowed_domains(mut self, allowed_domains: impl Into<Vec<String>>) -> Self {
        self.allowed_domains = Some(allowed_domains.into());
        self
    }

    /// Sets `package_managers`.
    #[must_use]
    pub fn package_managers(mut self, package_managers: impl Into<bool>) -> Self {
        self.package_managers = Some(package_managers.into());
        self
    }
}

impl crate::models::codec::Decode for CodeNetworkDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("access")?;
        let field_1 = fields.optional("allowed_domains")?;
        let field_2 = fields.optional("package_managers")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            allowed_domains: field_1,
            package_managers: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeNetworkDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "access", &self.access)?;
        crate::models::codec::put_some(out, "allowed_domains", &self.allowed_domains)?;
        crate::models::codec::put_some(out, "package_managers", &self.package_managers)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeNetworkDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeNetworkDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
