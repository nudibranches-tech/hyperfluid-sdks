// this file is @generated

/// An environment was labelled, or its discoverability changed (ADR-0077
/// cycle 2, B22). The label is organizational metadata, never a guess.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EnvironmentClassifiedLog {
    /// `user:<id>` or `service_account:<id>` of whoever made the change.
    pub changed_by: String,

    /// The label after, absent when it was cleared.
    pub classification: Option<String>,

    pub discoverable: bool,

    pub harbor_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// The label before (`production`, `staging`, `development`, `regulated`),
    /// absent when the environment was unlabelled.
    pub previous_classification: Option<String>,

    pub previous_discoverable: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnvironmentClassifiedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        changed_by: impl Into<String>,
        discoverable: bool,
        harbor_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        previous_discoverable: bool,
    ) -> Self {
        Self {
            changed_by: changed_by.into(),
            classification: None,
            discoverable,
            harbor_id,
            organization_id,
            previous_classification: None,
            previous_discoverable,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EnvironmentClassifiedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("changed_by")?;
        let field_1 = fields.optional("classification")?;
        let field_2 = fields.required("discoverable")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.optional("previous_classification")?;
        let field_6 = fields.required("previous_discoverable")?;
        let rest = fields.rest()?;
        Ok(Self {
            changed_by: field_0,
            classification: field_1,
            discoverable: field_2,
            harbor_id: field_3,
            organization_id: field_4,
            previous_classification: field_5,
            previous_discoverable: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnvironmentClassifiedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("changed_by", &self.changed_by)?;
        crate::models::codec::put_some(out, "classification", &self.classification)?;
        out.put("discoverable", &self.discoverable)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(
            out,
            "previous_classification",
            &self.previous_classification,
        )?;
        out.put("previous_discoverable", &self.previous_discoverable)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnvironmentClassifiedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnvironmentClassifiedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
