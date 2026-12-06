// this file is @generated
use super::{planned_effect::PlannedEffect, principal_ref::PrincipalRef};

/// One write approving would make.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlannedWrite {
    /// The end of what the slot holds today.
    pub current_ends_at: Option<chrono::DateTime<chrono::Utc>>,

    pub effect: PlannedEffect,

    /// When the access would end if approved now; `None` has no end.
    pub ends_at: Option<chrono::DateTime<chrono::Utc>>,

    pub principal: PrincipalRef,

    /// `None` is organization-wide.
    pub scope_path: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlannedWrite {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(effect: impl Into<PlannedEffect>, principal: PrincipalRef) -> Self {
        Self {
            current_ends_at: None,
            effect: effect.into(),
            ends_at: None,
            principal,
            scope_path: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlannedWrite {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("current_ends_at")?;
        let field_1 = fields.required("effect")?;
        let field_2 = fields.optional("ends_at")?;
        let field_3 = fields.required("principal")?;
        let field_4 = fields.optional("scope_path")?;
        let rest = fields.rest()?;
        Ok(Self {
            current_ends_at: field_0,
            effect: field_1,
            ends_at: field_2,
            principal: field_3,
            scope_path: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlannedWrite {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "current_ends_at", &self.current_ends_at)?;
        out.put("effect", &self.effect)?;
        crate::models::codec::put_some(out, "ends_at", &self.ends_at)?;
        out.put("principal", &self.principal)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlannedWrite {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlannedWrite {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
