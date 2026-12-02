// this file is @generated
use super::argocd_field_change::ArgocdFieldChange;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdResourceDiff {
    pub changes: Vec<ArgocdFieldChange>,

    pub container_app_id: Option<uuid::Uuid>,

    pub group: String,

    pub kind: String,

    pub name: String,

    pub namespace: String,

    /// A Secret: it differs, and nothing of it is shown.
    pub secret: bool,

    /// The resource has more changes than were kept.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdResourceDiff {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        changes: Vec<ArgocdFieldChange>,
        group: impl Into<String>,
        kind: impl Into<String>,
        name: impl Into<String>,
        namespace: impl Into<String>,
        secret: bool,
        truncated: bool,
    ) -> Self {
        Self {
            changes,
            container_app_id: None,
            group: group.into(),
            kind: kind.into(),
            name: name.into(),
            namespace: namespace.into(),
            secret,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdResourceDiff {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("changes")?;
        let field_1 = fields.optional("container_app_id")?;
        let field_2 = fields.required("group")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("namespace")?;
        let field_6 = fields.required("secret")?;
        let field_7 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            changes: field_0,
            container_app_id: field_1,
            group: field_2,
            kind: field_3,
            name: field_4,
            namespace: field_5,
            secret: field_6,
            truncated: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdResourceDiff {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("changes", &self.changes)?;
        crate::models::codec::put_some(out, "container_app_id", &self.container_app_id)?;
        out.put("group", &self.group)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        out.put("secret", &self.secret)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdResourceDiff {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdResourceDiff {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
