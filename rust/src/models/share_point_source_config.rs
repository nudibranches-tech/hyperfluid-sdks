// this file is @generated
use super::secret_ref::SecretRef;

/// SharePoint source configuration.
///
/// The connector authenticates as an Entra ID (Azure AD) **application**, not as
/// a user: the client-credentials grant against the tenant's token endpoint,
/// exchanged for a Microsoft Graph token. That is the only shape that survives
/// an unattended nightly run, since it involves no refresh token to expire and
/// no user whose password rotation stops the pipeline.
///
/// The app registration needs the `Sites.Read.All` application permission with
/// tenant admin consent — or, better scoped, `Sites.Selected` plus a per-site
/// grant on just the libraries being ingested.
#[derive(Clone, Debug, PartialEq)]
pub struct SharePointSourceConfig {
    /// Application (client) ID of the app registration.
    pub client_id: String,

    /// The application's client secret, as a literal.
    ///
    /// Optional, and mutually exclusive with `client_secret_secret`: exactly one
    /// of the two is required. Present at all only so a caller with no secret
    /// manager entry can still create a connector; the reference form is the one
    /// the console sends, and the only one that keeps the credential out of the
    /// pipeline document.
    pub client_secret: Option<String>,

    pub client_secret_secret: Option<SecretRef>,

    /// Document library to ingest, by its display name ("Documents", "Dossiers
    /// patients"). Omit it for the site's default library.
    pub drive_name: Option<String>,

    /// Folder path within the library, e.g. `"Imagerie/2026"`. Omit it for the
    /// whole library.
    pub prefix: Option<String>,

    /// The site to read, as its browser URL:
    /// `https://contoso.sharepoint.com/sites/Documents`.
    ///
    /// Taken as a URL rather than a Graph site id because the URL is what a user
    /// can copy out of their address bar, and the id is what no one can find.
    /// The connector resolves one to the other at run time.
    pub site_url: String,

    /// Entra ID tenant, as a GUID or a verified domain (`contoso.onmicrosoft.com`).
    pub tenant_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SharePointSourceConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        client_id: impl Into<String>,
        site_url: impl Into<String>,
        tenant_id: impl Into<String>,
    ) -> Self {
        Self {
            client_id: client_id.into(),
            client_secret: None,
            client_secret_secret: None,
            drive_name: None,
            prefix: None,
            site_url: site_url.into(),
            tenant_id: tenant_id.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `client_secret`.
    #[must_use]
    pub fn client_secret(mut self, client_secret: impl Into<String>) -> Self {
        self.client_secret = Some(client_secret.into());
        self
    }

    /// Sets `client_secret_secret`.
    #[must_use]
    pub fn client_secret_secret(mut self, client_secret_secret: impl Into<SecretRef>) -> Self {
        self.client_secret_secret = Some(client_secret_secret.into());
        self
    }

    /// Sets `drive_name`.
    #[must_use]
    pub fn drive_name(mut self, drive_name: impl Into<String>) -> Self {
        self.drive_name = Some(drive_name.into());
        self
    }

    /// Sets `prefix`.
    #[must_use]
    pub fn prefix(mut self, prefix: impl Into<String>) -> Self {
        self.prefix = Some(prefix.into());
        self
    }
}

impl crate::models::codec::Decode for SharePointSourceConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("client_id")?;
        let field_1 = fields.optional("client_secret")?;
        let field_2 = fields.optional("client_secret_secret")?;
        let field_3 = fields.optional("drive_name")?;
        let field_4 = fields.optional("prefix")?;
        let field_5 = fields.required("site_url")?;
        let field_6 = fields.required("tenant_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            client_secret: field_1,
            client_secret_secret: field_2,
            drive_name: field_3,
            prefix: field_4,
            site_url: field_5,
            tenant_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SharePointSourceConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("client_id", &self.client_id)?;
        crate::models::codec::put_some(out, "client_secret", &self.client_secret)?;
        crate::models::codec::put_some(out, "client_secret_secret", &self.client_secret_secret)?;
        crate::models::codec::put_some(out, "drive_name", &self.drive_name)?;
        crate::models::codec::put_some(out, "prefix", &self.prefix)?;
        out.put("site_url", &self.site_url)?;
        out.put("tenant_id", &self.tenant_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SharePointSourceConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SharePointSourceConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
