// this file is @generated
use super::service_account::ServiceAccount;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListServiceAccountsResponseData {
    pub service_accounts: Vec<ServiceAccount>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListServiceAccountsResponseData {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(service_accounts: Vec<ServiceAccount>) -> Self {
        Self {
            service_accounts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListServiceAccountsResponseData {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("service_accounts")?;
        let rest = fields.rest()?;
        Ok(Self {
            service_accounts: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListServiceAccountsResponseData {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("service_accounts", &self.service_accounts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListServiceAccountsResponseData {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListServiceAccountsResponseData {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
