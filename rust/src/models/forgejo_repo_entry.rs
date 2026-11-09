// this file is @generated

/// A repository in the org's in-cluster Forgejo.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ForgejoRepoEntry {
    /// In-cluster git clone URL. Feed this directly to the workstation's
    /// `repository.url` — it routes to the forge over the cluster network with
    /// no external egress.
    ///
    /// Shape: `http://ca-{forge_container_app}.{forge_namespace}.svc.cluster.local:3000/{full_name}.git`
    pub clone_url: String,

    /// Default branch — pre-fills the branch picker as a sensible starting point.
    pub default_branch: String,

    /// Canonical `owner/name` identifier (e.g. `default/my-service`).
    pub full_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForgejoRepoEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clone_url: impl Into<String>,
        default_branch: impl Into<String>,
        full_name: impl Into<String>,
    ) -> Self {
        Self {
            clone_url: clone_url.into(),
            default_branch: default_branch.into(),
            full_name: full_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ForgejoRepoEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clone_url")?;
        let field_1 = fields.required("default_branch")?;
        let field_2 = fields.required("full_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            clone_url: field_0,
            default_branch: field_1,
            full_name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForgejoRepoEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clone_url", &self.clone_url)?;
        out.put("default_branch", &self.default_branch)?;
        out.put("full_name", &self.full_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ForgejoRepoEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ForgejoRepoEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
