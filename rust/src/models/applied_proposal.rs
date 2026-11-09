// this file is @generated

/// Result of persisting an [`OntologyProposal`] — counts only, not the
/// created rows themselves (the caller re-lists if it needs them). An
/// existing `api_name` (object type or link type) is skipped rather than
/// failing the whole batch, so re-applying a proposal after editing it is
/// safe.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AppliedProposal {
    pub link_types_created: i64,

    pub link_types_skipped: i64,

    pub object_types_created: i64,

    pub object_types_skipped: i64,

    pub properties_created: i64,

    /// Properties dropped by the apply-side sanitation (invalid `api_name`,
    /// or belonging to a dropped object type).
    pub properties_skipped: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppliedProposal {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        link_types_created: i64,
        link_types_skipped: i64,
        object_types_created: i64,
        object_types_skipped: i64,
        properties_created: i64,
        properties_skipped: i64,
    ) -> Self {
        Self {
            link_types_created,
            link_types_skipped,
            object_types_created,
            object_types_skipped,
            properties_created,
            properties_skipped,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AppliedProposal {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("link_types_created")?;
        let field_1 = fields.required("link_types_skipped")?;
        let field_2 = fields.required("object_types_created")?;
        let field_3 = fields.required("object_types_skipped")?;
        let field_4 = fields.required("properties_created")?;
        let field_5 = fields.required("properties_skipped")?;
        let rest = fields.rest()?;
        Ok(Self {
            link_types_created: field_0,
            link_types_skipped: field_1,
            object_types_created: field_2,
            object_types_skipped: field_3,
            properties_created: field_4,
            properties_skipped: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AppliedProposal {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("link_types_created", &self.link_types_created)?;
        out.put("link_types_skipped", &self.link_types_skipped)?;
        out.put("object_types_created", &self.object_types_created)?;
        out.put("object_types_skipped", &self.object_types_skipped)?;
        out.put("properties_created", &self.properties_created)?;
        out.put("properties_skipped", &self.properties_skipped)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AppliedProposal {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AppliedProposal {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
