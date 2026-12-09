// this file is @generated
use super::{
    arch_deployment::ArchDeployment, architecture_facts::ArchitectureFacts, change_ref::ChangeRef,
    invariant_result::InvariantResult,
};

/// What `GET …/products/{id}/architecture` answers.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Architecture {
    pub before: Option<ArchitectureFacts>,

    pub change: Option<ChangeRef>,

    pub deployments: Vec<ArchDeployment>,

    pub facts: ArchitectureFacts,

    /// The Guardrails of the Plan of the Change that made this version, or of the Change asked.
    pub guardrails: Vec<InvariantResult>,

    pub guardrails_from: Option<ChangeRef>,

    /// The Spec version read; absent for a Change.
    pub version: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Architecture {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        deployments: Vec<ArchDeployment>,
        facts: ArchitectureFacts,
        guardrails: Vec<InvariantResult>,
    ) -> Self {
        Self {
            before: None,
            change: None,
            deployments,
            facts,
            guardrails,
            guardrails_from: None,
            version: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Architecture {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("before")?;
        let field_1 = fields.optional("change")?;
        let field_2 = fields.required("deployments")?;
        let field_3 = fields.required("facts")?;
        let field_4 = fields.required("guardrails")?;
        let field_5 = fields.optional("guardrails_from")?;
        let field_6 = fields.optional("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            before: field_0,
            change: field_1,
            deployments: field_2,
            facts: field_3,
            guardrails: field_4,
            guardrails_from: field_5,
            version: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Architecture {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "before", &self.before)?;
        crate::models::codec::put_some(out, "change", &self.change)?;
        out.put("deployments", &self.deployments)?;
        out.put("facts", &self.facts)?;
        out.put("guardrails", &self.guardrails)?;
        crate::models::codec::put_some(out, "guardrails_from", &self.guardrails_from)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Architecture {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Architecture {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
