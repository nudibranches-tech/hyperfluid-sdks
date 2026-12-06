// this file is @generated

/// A member acknowledged a change of access made outside a request (ADR-0077
/// cycle 2, B15). The note the member wrote is untrusted text and stays in the
/// change's record, never here.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DirectAccessChangeAcknowledgedLog {
    /// `users.id` of the member who acknowledged.
    pub acknowledged_by: uuid::Uuid,

    /// `user:<id>` or `service_account:<id>` of whoever made the change; absent
    /// for a change of the platform.
    pub actor: Option<String>,

    /// What changed, as `direct_access_changed` names it.
    pub change: String,

    /// The `direct_access_events` row that was acknowledged; the same id the
    /// `direct_access_changed` event of that change carries.
    pub change_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DirectAccessChangeAcknowledgedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        acknowledged_by: uuid::Uuid,
        change: impl Into<String>,
        change_id: uuid::Uuid,
        organization_id: uuid::Uuid,
    ) -> Self {
        Self {
            acknowledged_by,
            actor: None,
            change: change.into(),
            change_id,
            organization_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DirectAccessChangeAcknowledgedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("acknowledged_by")?;
        let field_1 = fields.optional("actor")?;
        let field_2 = fields.required("change")?;
        let field_3 = fields.required("change_id")?;
        let field_4 = fields.required("organization_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            acknowledged_by: field_0,
            actor: field_1,
            change: field_2,
            change_id: field_3,
            organization_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DirectAccessChangeAcknowledgedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("acknowledged_by", &self.acknowledged_by)?;
        crate::models::codec::put_some(out, "actor", &self.actor)?;
        out.put("change", &self.change)?;
        out.put("change_id", &self.change_id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DirectAccessChangeAcknowledgedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DirectAccessChangeAcknowledgedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
