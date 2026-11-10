// this file is @generated
use super::secret_ref::SecretRef;

/// GDrive source configuration
#[derive(Clone, Debug, PartialEq)]
pub struct GDriveSourceConfig {
    /// Optional folder prefix within the bucket
    pub prefix: Option<String>,

    /// The service account's PEM-encoded private key, as a literal.
    ///
    /// Optional since #4002: a caller may send `private_key_secret` instead, and
    /// exactly one of the two is required. It stays a plain string so every
    /// client written before the secret form keeps working unchanged — and it
    /// remains the only form an already-created pipeline has.
    pub private_key: Option<String>,

    pub private_key_secret: Option<SecretRef>,

    /// Service account email for GDrive connector authentication
    pub service_account_email: String,

    pub shared_drive_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GDriveSourceConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(service_account_email: impl Into<String>) -> Self {
        Self {
            prefix: None,
            private_key: None,
            private_key_secret: None,
            service_account_email: service_account_email.into(),
            shared_drive_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }

    /// Sets `private_key`.
    #[must_use]
    pub fn private_key(mut self, private_key: impl Into<String>) -> Self {
        self.private_key = Some(private_key.into());
        self
    }

    /// Sets `private_key_secret`.
    #[must_use]
    pub fn private_key_secret(mut self, private_key_secret: impl Into<SecretRef>) -> Self {
        self.private_key_secret = Some(private_key_secret.into());
        self
    }

    /// Sets `shared_drive_id`.
    #[must_use]
    pub fn shared_drive_id(mut self, shared_drive_id: impl Into<String>) -> Self {
        self.shared_drive_id = Some(shared_drive_id.into());
        self
    }
}

impl crate::models::codec::Decode for GDriveSourceConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("prefix")?;
        let field_1 = fields.optional("private_key")?;
        let field_2 = fields.optional("private_key_secret")?;
        let field_3 = fields.required("service_account_email")?;
        let field_4 = fields.optional("shared_drive_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            prefix: field_0,
            private_key: field_1,
            private_key_secret: field_2,
            service_account_email: field_3,
            shared_drive_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GDriveSourceConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        crate::models::codec::put_some(out, "private_key", &self.private_key)?;
        crate::models::codec::put_some(out, "private_key_secret", &self.private_key_secret)?;
        out.put("service_account_email", &self.service_account_email)?;
        crate::models::codec::put_some(out, "shared_drive_id", &self.shared_drive_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GDriveSourceConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GDriveSourceConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
