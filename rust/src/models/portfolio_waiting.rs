// this file is @generated
use super::{assignee::Assignee, next_step::NextStep, resolved_approver::ResolvedApprover};

/// What a product waits for: its next step whoever takes it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PortfolioWaiting {
    /// On `review`: who gives each approval the catalog's rules still ask, each once.
    pub approvers: Vec<ResolvedApprover>,

    /// Since when it waits; absent when nothing records it.
    pub since: Option<chrono::DateTime<chrono::Utc>>,

    pub step: NextStep,

    /// Who must act (people and teams; the catalog's administrators are in `approvers`).
    pub who: Vec<Assignee>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PortfolioWaiting {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approvers: Vec<ResolvedApprover>,
        step: impl Into<NextStep>,
        who: Vec<Assignee>,
    ) -> Self {
        Self {
            approvers,
            since: None,
            step: step.into(),
            who,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PortfolioWaiting {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approvers")?;
        let field_1 = fields.optional("since")?;
        let field_2 = fields.required("step")?;
        let field_3 = fields.required("who")?;
        let rest = fields.rest()?;
        Ok(Self {
            approvers: field_0,
            since: field_1,
            step: field_2,
            who: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PortfolioWaiting {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approvers", &self.approvers)?;
        crate::models::codec::put_some(out, "since", &self.since)?;
        out.put("step", &self.step)?;
        out.put("who", &self.who)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PortfolioWaiting {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PortfolioWaiting {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
