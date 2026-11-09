// this file is @generated
use super::{
    git_provider::GitProvider, git_ref::GitRef, secret_manager_ref::SecretManagerRef,
    sync_policy::SyncPolicy,
};

/// A repository file (`hyperfluid.toml`) that declares the app's image.
///
/// Every optional field is a platform default when absent, resolved at
/// reconcile and never written into the spec.
#[derive(Clone, Debug, PartialEq)]
pub struct GitImageSource {
    /// API base URL of a self-hosted provider (GitHub Enterprise, self-managed
    /// GitLab, external Forgejo). Absent means the provider's public host, or
    /// the organization's own Forgejo.
    pub base_url: Option<String>,

    /// Key of the `[containers.<key>]` entry this app reads. Absent means the
    /// ContainerApp's name.
    pub container: Option<String>,

    pub credential: SecretManagerRef,

    /// Seconds between two checks, at least 300. Absent means 300.
    pub interval_seconds: Option<i32>,

    /// Path of the file in the repository. Absent means `hyperfluid.toml`.
    pub path: Option<String>,

    pub provider: GitProvider,

    pub r#ref: Option<GitRef>,

    /// Repository path on the provider, e.g. `acme/orders-api` (GitLab: the
    /// full group path).
    pub repository: String,

    pub sync_policy: Option<SyncPolicy>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GitImageSource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        credential: SecretManagerRef,
        provider: impl Into<GitProvider>,
        repository: impl Into<String>,
    ) -> Self {
        Self {
            base_url: None,
            container: None,
            credential,
            interval_seconds: None,
            path: None,
            provider: provider.into(),
            r#ref: None,
            repository: repository.into(),
            sync_policy: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_url`.
    #[must_use]
    pub fn base_url(mut self, base_url: impl Into<String>) -> Self {
        self.base_url = Some(base_url.into());
        self
    }

    /// Sets `container`.
    #[must_use]
    pub fn container(mut self, container: impl Into<String>) -> Self {
        self.container = Some(container.into());
        self
    }

    /// Sets `interval_seconds`.
    #[must_use]
    pub fn interval_seconds(mut self, interval_seconds: impl Into<i32>) -> Self {
        self.interval_seconds = Some(interval_seconds.into());
        self
    }

    /// Sets `path`.
    #[must_use]
    pub fn path(mut self, path: impl Into<String>) -> Self {
        self.path = Some(path.into());
        self
    }

    /// Sets `ref`.
    #[must_use]
    pub fn r#ref(mut self, r#ref: impl Into<GitRef>) -> Self {
        self.r#ref = Some(r#ref.into());
        self
    }

    /// Sets `sync_policy`.
    #[must_use]
    pub fn sync_policy(mut self, sync_policy: impl Into<SyncPolicy>) -> Self {
        self.sync_policy = Some(sync_policy.into());
        self
    }
}

impl crate::models::codec::Decode for GitImageSource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("baseUrl")?;
        let field_1 = fields.optional("container")?;
        let field_2 = fields.required("credential")?;
        let field_3 = fields.optional("intervalSeconds")?;
        let field_4 = fields.optional("path")?;
        let field_5 = fields.required("provider")?;
        let field_6 = fields.optional("ref")?;
        let field_7 = fields.required("repository")?;
        let field_8 = fields.optional("syncPolicy")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_url: field_0,
            container: field_1,
            credential: field_2,
            interval_seconds: field_3,
            path: field_4,
            provider: field_5,
            r#ref: field_6,
            repository: field_7,
            sync_policy: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GitImageSource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "baseUrl", &self.base_url)?;
        crate::models::codec::put_some(out, "container", &self.container)?;
        out.put("credential", &self.credential)?;
        crate::models::codec::put_some(out, "intervalSeconds", &self.interval_seconds)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        out.put("provider", &self.provider)?;
        crate::models::codec::put_some(out, "ref", &self.r#ref)?;
        out.put("repository", &self.repository)?;
        crate::models::codec::put_some(out, "syncPolicy", &self.sync_policy)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GitImageSource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GitImageSource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
