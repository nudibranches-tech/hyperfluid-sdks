// this file is @generated
use super::spread_level::SpreadLevel;

/// How the instances of a workload are spread over the machines of its
/// placement (ADR-0070 D12), as the operator observed it. Never names a
/// machine.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkloadSpreadView {
    /// Instances running on a machine.
    pub instances: i32,

    pub level: Option<SpreadLevel>,

    /// Distinct machines they run on.
    pub machines: i32,

    pub pending_level: Option<SpreadLevel>,

    /// Two instances or more share a machine: "both instances run on the
    /// same machine".
    pub share_machine: bool,

    /// Instances waiting for a machine of their own (the required level).
    pub waiting: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadSpreadView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(instances: i32, machines: i32, share_machine: bool, waiting: i32) -> Self {
        Self {
            instances,
            level: None,
            machines,
            pending_level: None,
            share_machine,
            waiting,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadSpreadView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("instances")?;
        let field_1 = fields.optional("level")?;
        let field_2 = fields.required("machines")?;
        let field_3 = fields.optional("pending_level")?;
        let field_4 = fields.required("share_machine")?;
        let field_5 = fields.required("waiting")?;
        let rest = fields.rest()?;
        Ok(Self {
            instances: field_0,
            level: field_1,
            machines: field_2,
            pending_level: field_3,
            share_machine: field_4,
            waiting: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadSpreadView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("instances", &self.instances)?;
        crate::models::codec::put_some(out, "level", &self.level)?;
        out.put("machines", &self.machines)?;
        crate::models::codec::put_some(out, "pending_level", &self.pending_level)?;
        out.put("share_machine", &self.share_machine)?;
        out.put("waiting", &self.waiting)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadSpreadView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadSpreadView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
