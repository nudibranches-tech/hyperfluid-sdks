// this file is @generated
use super::secret_metadata_response::SecretMetadataResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListSecretsResponse {
    /// Immediate sub-directory names under `current_path` (single-level listings only).
    pub common_prefixes: Option<Vec<String>>,

    /// The prefix the server used to compute this listing (echoed back for the UI).
    pub current_path: String,

    pub secrets: Vec<SecretMetadataResponse>,

    /// Total number of secrets matching the filter, ignoring pagination.
    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListSecretsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current_path: impl Into<String>,
        secrets: Vec<SecretMetadataResponse>,
        total: i64,
    ) -> Self {
        Self {
            common_prefixes: None,
            current_path: current_path.into(),
            secrets,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListSecretsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("common_prefixes")?;
        let field_1 = fields.required("current_path")?;
        let field_2 = fields.required("secrets")?;
        let field_3 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            common_prefixes: field_0,
            current_path: field_1,
            secrets: field_2,
            total: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListSecretsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "common_prefixes", &self.common_prefixes)?;
        out.put("current_path", &self.current_path)?;
        out.put("secrets", &self.secrets)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListSecretsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListSecretsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
