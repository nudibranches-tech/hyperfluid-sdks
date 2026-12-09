// this file is @generated
use super::plan_doc::PlanDoc;

#[derive(Clone, Debug, PartialEq)]
pub struct EditPlanRequest {
    pub doc: PlanDoc,

    /// The hash of the Plan the caller edited: a Plan that moved since is 409 `plan_stale`.
    pub expected_hash: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EditPlanRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(doc: PlanDoc, expected_hash: impl Into<String>) -> Self {
        Self {
            doc,
            expected_hash: expected_hash.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EditPlanRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("doc")?;
        let field_1 = fields.required("expected_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            doc: field_0,
            expected_hash: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EditPlanRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("doc", &self.doc)?;
        out.put("expected_hash", &self.expected_hash)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EditPlanRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EditPlanRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
