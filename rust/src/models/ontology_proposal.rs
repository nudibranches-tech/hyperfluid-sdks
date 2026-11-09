// this file is @generated
use super::{proposed_link_type::ProposedLinkType, proposed_object_type::ProposedObjectType};

/// The full AI-proposed semantic model, returned by `generate` and the
/// request body `apply` persists (after the user has reviewed/edited it).
#[derive(Clone, Debug, PartialEq)]
pub struct OntologyProposal {
    pub link_types: Option<Vec<ProposedLinkType>>,

    /// Copilot commentary (assumptions, caveats), shown to the reviewer.
    pub notes: Option<String>,

    pub object_types: Vec<ProposedObjectType>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OntologyProposal {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(object_types: Vec<ProposedObjectType>) -> Self {
        Self {
            link_types: None,
            notes: None,
            object_types,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `link_types`.
    #[must_use]
    pub fn link_types(mut self, link_types: impl Into<Vec<ProposedLinkType>>) -> Self {
        self.link_types = Some(link_types.into());
        self
    }

    /// Sets `notes`.
    #[must_use]
    pub fn notes(mut self, notes: impl Into<String>) -> Self {
        self.notes = Some(notes.into());
        self
    }
}

impl crate::models::codec::Decode for OntologyProposal {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("link_types")?;
        let field_1 = fields.optional("notes")?;
        let field_2 = fields.required("object_types")?;
        let rest = fields.rest()?;
        Ok(Self {
            link_types: field_0,
            notes: field_1,
            object_types: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OntologyProposal {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "link_types", &self.link_types)?;
        crate::models::codec::put_some(out, "notes", &self.notes)?;
        out.put("object_types", &self.object_types)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OntologyProposal {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OntologyProposal {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
