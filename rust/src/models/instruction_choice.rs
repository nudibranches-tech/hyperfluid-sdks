// this file is @generated
use super::{choice_need::ChoiceNeed, needed_approval::NeededApproval};

/// One way the Builder offers to go ("Use the institute's model"), with what it would need
/// approved.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstructionChoice {
    /// An estimate: the approvals the resources in `needs` would add to the version's under the
    /// catalog's rules, as they read now; empty: none expected. The gate of "Put in use" reads the
    /// version the instruction actually writes.
    pub approvals: Vec<NeededApproval>,

    /// The instruction it sends to the Builder, word for word, as picking it sends it: show it
    /// before the person picks. Absent for a "not now" choice.
    pub instruction: Option<String>,

    /// A few words the person picks it by.
    pub label: String,

    /// Leave it for a later version: nothing changes now.
    pub later: bool,

    /// The resources it would add, as the Builder said; what its instruction ends up writing may
    /// differ.
    pub needs: Vec<ChoiceNeed>,

    /// The same estimate in the requester's words ("Needs the administrators: Apps that use an AI
    /// model are checked by the administrators."); empty: no approval expected.
    pub verdict: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructionChoice {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approvals: Vec<NeededApproval>,
        label: impl Into<String>,
        later: bool,
        needs: Vec<ChoiceNeed>,
        verdict: Vec<String>,
    ) -> Self {
        Self {
            approvals,
            instruction: None,
            label: label.into(),
            later,
            needs,
            verdict,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstructionChoice {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approvals")?;
        let field_1 = fields.optional("instruction")?;
        let field_2 = fields.required("label")?;
        let field_3 = fields.required("later")?;
        let field_4 = fields.required("needs")?;
        let field_5 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            approvals: field_0,
            instruction: field_1,
            label: field_2,
            later: field_3,
            needs: field_4,
            verdict: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructionChoice {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approvals", &self.approvals)?;
        crate::models::codec::put_some(out, "instruction", &self.instruction)?;
        out.put("label", &self.label)?;
        out.put("later", &self.later)?;
        out.put("needs", &self.needs)?;
        out.put("verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructionChoice {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructionChoice {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
