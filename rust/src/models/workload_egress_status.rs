// this file is @generated
use super::{egress_mode::EgressMode, workload_item_status::WorkloadItemStatus};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkloadEgressStatus {
    /// Every attached list exists and every item of it is Accepted and held by the environment.
    pub compliant: bool,

    /// The workload's egress policy is in force in the `Enforced` mode.
    pub enforced: bool,

    /// Items of the attached lists and of what the environment applies. At most 200 are listed.
    pub items: Option<Vec<WorkloadItemStatus>>,

    pub missing_lists: Option<Vec<String>>,

    pub mode: EgressMode,

    pub observed_generation: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadEgressStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(compliant: bool, enforced: bool, mode: impl Into<EgressMode>) -> Self {
        Self {
            compliant,
            enforced,
            items: None,
            missing_lists: None,
            mode: mode.into(),
            observed_generation: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadEgressStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("compliant")?;
        let field_1 = fields.required("enforced")?;
        let field_2 = fields.optional("items")?;
        let field_3 = fields.optional("missingLists")?;
        let field_4 = fields.required("mode")?;
        let field_5 = fields.optional("observedGeneration")?;
        let rest = fields.rest()?;
        Ok(Self {
            compliant: field_0,
            enforced: field_1,
            items: field_2,
            missing_lists: field_3,
            mode: field_4,
            observed_generation: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadEgressStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("compliant", &self.compliant)?;
        out.put("enforced", &self.enforced)?;
        crate::models::codec::put_some(out, "items", &self.items)?;
        crate::models::codec::put_some(out, "missingLists", &self.missing_lists)?;
        out.put("mode", &self.mode)?;
        crate::models::codec::put_some(out, "observedGeneration", &self.observed_generation)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadEgressStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadEgressStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
