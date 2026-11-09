// this file is @generated
use super::ontology_proposal::OntologyProposal;

/// Body for `POST /ontology/apply` — the reviewed proposal plus the
/// grounding (data dock/catalog/schema) every object type it creates is
/// stamped with.
#[derive(Clone, Debug, PartialEq)]
pub struct ApplyOntologyProposalRequest {
    pub catalog: String,

    pub data_dock_id: uuid::Uuid,

    pub proposal: OntologyProposal,

    pub schema: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApplyOntologyProposalRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        catalog: impl Into<String>,
        data_dock_id: uuid::Uuid,
        proposal: OntologyProposal,
        schema: impl Into<String>,
    ) -> Self {
        Self {
            catalog: catalog.into(),
            data_dock_id,
            proposal,
            schema: schema.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApplyOntologyProposalRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catalog")?;
        let field_1 = fields.required("data_dock_id")?;
        let field_2 = fields.required("proposal")?;
        let field_3 = fields.required("schema")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog: field_0,
            data_dock_id: field_1,
            proposal: field_2,
            schema: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApplyOntologyProposalRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catalog", &self.catalog)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("proposal", &self.proposal)?;
        out.put("schema", &self.schema)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApplyOntologyProposalRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApplyOntologyProposalRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
