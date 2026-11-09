// this file is @generated

/// Any ArgoCD/Flux/Helm marker detected. Deleting here is almost
/// always pointless — the GitOps reconciler will recreate the CRD
/// on its next sync.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CrdOwnerGitopsVariant {
    pub kind: String,

    /// Best-effort app / release identifier (ArgoCD app name, Helm
    /// release name, Flux kustomization). `None` if the marker is a
    /// bare `managed-by` label without a qualifying annotation.
    pub reference: Option<String>,

    pub tool: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrdOwnerGitopsVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(tool: impl Into<String>) -> Self {
        Self {
            kind: "gitops".into(),
            reference: None,
            tool: tool.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CrdOwnerGitopsVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.optional("reference")?;
        let field_2 = fields.required("tool")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            reference: field_1,
            tool: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CrdOwnerGitopsVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "reference", &self.reference)?;
        out.put("tool", &self.tool)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CrdOwnerGitopsVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CrdOwnerGitopsVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
