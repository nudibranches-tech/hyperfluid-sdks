// this file is @generated
use super::argocd_source_kind::ArgocdSourceKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdSourceInfo {
    pub chart: Option<String>,

    pub kind: ArgocdSourceKind,

    pub multi_source: bool,

    pub original_revision: Option<String>,

    pub path: Option<String>,

    /// Without userinfo, query or fragment.
    pub repo_url: String,

    pub synced_revision: Option<String>,

    pub target_revision: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdSourceInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: impl Into<ArgocdSourceKind>,
        multi_source: bool,
        repo_url: impl Into<String>,
        target_revision: impl Into<String>,
    ) -> Self {
        Self {
            chart: None,
            kind: kind.into(),
            multi_source,
            original_revision: None,
            path: None,
            repo_url: repo_url.into(),
            synced_revision: None,
            target_revision: target_revision.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdSourceInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("chart")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("multi_source")?;
        let field_3 = fields.optional("original_revision")?;
        let field_4 = fields.optional("path")?;
        let field_5 = fields.required("repo_url")?;
        let field_6 = fields.optional("synced_revision")?;
        let field_7 = fields.required("target_revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            chart: field_0,
            kind: field_1,
            multi_source: field_2,
            original_revision: field_3,
            path: field_4,
            repo_url: field_5,
            synced_revision: field_6,
            target_revision: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdSourceInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "chart", &self.chart)?;
        out.put("kind", &self.kind)?;
        out.put("multi_source", &self.multi_source)?;
        crate::models::codec::put_some(out, "original_revision", &self.original_revision)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        out.put("repo_url", &self.repo_url)?;
        crate::models::codec::put_some(out, "synced_revision", &self.synced_revision)?;
        out.put("target_revision", &self.target_revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdSourceInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdSourceInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
