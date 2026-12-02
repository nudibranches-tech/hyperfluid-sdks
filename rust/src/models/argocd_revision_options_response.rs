// this file is @generated
use super::argocd_source_kind::ArgocdSourceKind;

/// The names the revision of an application may be changed to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdRevisionOptionsResponse {
    pub branches: Vec<String>,

    /// What the application tracks now.
    pub current: String,

    pub kind: ArgocdSourceKind,

    /// `false` when Argo CD refused to list: the client offers free text.
    pub listable: bool,

    /// What it tracked before Hyperfluid changed it, while a change is open.
    pub original: Option<String>,

    pub tags: Vec<String>,

    /// Chart versions or OCI tags.
    pub versions: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdRevisionOptionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branches: Vec<String>,
        current: impl Into<String>,
        kind: impl Into<ArgocdSourceKind>,
        listable: bool,
        tags: Vec<String>,
        versions: Vec<String>,
    ) -> Self {
        Self {
            branches,
            current: current.into(),
            kind: kind.into(),
            listable,
            original: None,
            tags,
            versions,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdRevisionOptionsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branches")?;
        let field_1 = fields.required("current")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("listable")?;
        let field_4 = fields.optional("original")?;
        let field_5 = fields.required("tags")?;
        let field_6 = fields.required("versions")?;
        let rest = fields.rest()?;
        Ok(Self {
            branches: field_0,
            current: field_1,
            kind: field_2,
            listable: field_3,
            original: field_4,
            tags: field_5,
            versions: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdRevisionOptionsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branches", &self.branches)?;
        out.put("current", &self.current)?;
        out.put("kind", &self.kind)?;
        out.put("listable", &self.listable)?;
        crate::models::codec::put_some(out, "original", &self.original)?;
        out.put("tags", &self.tags)?;
        out.put("versions", &self.versions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdRevisionOptionsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdRevisionOptionsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
