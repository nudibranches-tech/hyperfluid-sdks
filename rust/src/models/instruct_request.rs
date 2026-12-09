// this file is @generated
use super::{
    instruct_scope::InstructScope, instruct_target::InstructTarget, proposal_kind::ProposalKind,
};

/// "Tell the Builder what to change".
#[derive(Clone, Debug, PartialEq)]
pub struct InstructRequest {
    pub kind: Option<Option<ProposalKind>>,

    pub scope: Option<Option<InstructScope>>,

    pub target: Option<Option<InstructTarget>>,

    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(text: impl Into<String>) -> Self {
        Self {
            kind: None,
            scope: None,
            target: None,
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `kind`.
    #[must_use]
    pub fn kind(mut self, kind: impl Into<ProposalKind>) -> Self {
        self.kind = Some(Some(kind.into()));
        self
    }

    /// Sends `kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_kind(mut self) -> Self {
        self.kind = Some(None);
        self
    }

    /// Sets `scope`.
    #[must_use]
    pub fn scope(mut self, scope: impl Into<InstructScope>) -> Self {
        self.scope = Some(Some(scope.into()));
        self
    }

    /// Sends `scope` as `null`, clearing it.
    #[must_use]
    pub fn clear_scope(mut self) -> Self {
        self.scope = Some(None);
        self
    }

    /// Sets `target`.
    #[must_use]
    pub fn target(mut self, target: impl Into<InstructTarget>) -> Self {
        self.target = Some(Some(target.into()));
        self
    }

    /// Sends `target` as `null`, clearing it.
    #[must_use]
    pub fn clear_target(mut self) -> Self {
        self.target = Some(None);
        self
    }
}

impl crate::models::codec::Decode for InstructRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("kind")?;
        let field_1 = fields.nullable("scope")?;
        let field_2 = fields.nullable("target")?;
        let field_3 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            scope: field_1,
            target: field_2,
            text: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::put_some(out, "scope", &self.scope)?;
        crate::models::codec::put_some(out, "target", &self.target)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
