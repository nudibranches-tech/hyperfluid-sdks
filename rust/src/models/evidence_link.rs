// this file is @generated
use super::{evidence_link_kind::EvidenceLinkKind, resource_ref::ResourceRef};

/// Where the UI sends the user to see what a step saw. Filled by the server
/// from the step's stored target: the model never writes a URL.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EvidenceLink {
    pub from: Option<chrono::DateTime<chrono::Utc>>,

    pub kind: EvidenceLinkKind,

    pub pod: Option<String>,

    pub resource: ResourceRef,

    pub search: Option<String>,

    pub to: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EvidenceLink {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<EvidenceLinkKind>, resource: ResourceRef) -> Self {
        Self {
            from: None,
            kind: kind.into(),
            pod: None,
            resource,
            search: None,
            to: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EvidenceLink {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("from")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.optional("pod")?;
        let field_3 = fields.required("resource")?;
        let field_4 = fields.optional("search")?;
        let field_5 = fields.optional("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            kind: field_1,
            pod: field_2,
            resource: field_3,
            search: field_4,
            to: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EvidenceLink {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "from", &self.from)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "pod", &self.pod)?;
        out.put("resource", &self.resource)?;
        crate::models::codec::put_some(out, "search", &self.search)?;
        crate::models::codec::put_some(out, "to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EvidenceLink {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EvidenceLink {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
