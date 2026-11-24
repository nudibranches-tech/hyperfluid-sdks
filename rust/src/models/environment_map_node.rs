// this file is @generated
use super::service_link_kind::ServiceLinkKind;

/// One service node in the environment map — a linkable resource of a known
/// kind.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EnvironmentMapNode {
    /// Whether the service has an internet-facing endpoint (public ingress /
    /// external endpoint), so the map can flag it.
    pub exposed: bool,

    /// The resource's console id, so the UI can deep-link to its detail page.
    /// `null` for a workstation the caller does not own: its name is public to
    /// the environment (the link's own name carries it), the page is not.
    pub id: Option<uuid::Uuid>,

    pub kind: ServiceLinkKind,

    /// The resource's slug (matches the operator's pod selector).
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnvironmentMapNode {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(exposed: bool, kind: impl Into<ServiceLinkKind>, name: impl Into<String>) -> Self {
        Self {
            exposed,
            id: None,
            kind: kind.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EnvironmentMapNode {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("exposed")?;
        let field_1 = fields.optional("id")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            exposed: field_0,
            id: field_1,
            kind: field_2,
            name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnvironmentMapNode {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("exposed", &self.exposed)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnvironmentMapNode {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnvironmentMapNode {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
