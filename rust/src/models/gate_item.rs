// this file is @generated
use super::{gate_approver::GateApprover, needed_approval::NeededApproval};

/// One approval a version needs, with the approvals that answer it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GateItem {
    /// The approvals that count, oldest first.
    pub approved_by: Vec<GateApprover>,

    pub met: bool,

    pub needed: NeededApproval,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GateItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(approved_by: Vec<GateApprover>, met: bool, needed: NeededApproval) -> Self {
        Self {
            approved_by,
            met,
            needed,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GateItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approved_by")?;
        let field_1 = fields.required("met")?;
        let field_2 = fields.required("needed")?;
        let rest = fields.rest()?;
        Ok(Self {
            approved_by: field_0,
            met: field_1,
            needed: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GateItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approved_by", &self.approved_by)?;
        out.put("met", &self.met)?;
        out.put("needed", &self.needed)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GateItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GateItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
