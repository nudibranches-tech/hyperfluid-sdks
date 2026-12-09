// this file is @generated
use super::{environment_kind::EnvironmentKind, pin_action::PinAction};

/// One row of the pin ledger (append-only): which release an environment took, from which, who
/// put it there and when. A release that was in Production and is not now is Replaced.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PinLedgerRow {
    pub action: PinAction,

    pub at: chrono::DateTime<chrono::Utc>,

    /// Absent on a row recovered from history that did not name the person.
    pub by: Option<uuid::Uuid>,

    pub environment: EnvironmentKind,

    pub from_number: Option<i32>,

    /// The release the environment ran before; absent on its first pin.
    pub from_release_id: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub reason: Option<String>,

    pub release_id: uuid::Uuid,

    pub release_number: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PinLedgerRow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<PinAction>,
        at: chrono::DateTime<chrono::Utc>,
        environment: impl Into<EnvironmentKind>,
        id: uuid::Uuid,
        release_id: uuid::Uuid,
    ) -> Self {
        Self {
            action: action.into(),
            at,
            by: None,
            environment: environment.into(),
            from_number: None,
            from_release_id: None,
            id,
            reason: None,
            release_id,
            release_number: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PinLedgerRow {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("at")?;
        let field_2 = fields.optional("by")?;
        let field_3 = fields.required("environment")?;
        let field_4 = fields.optional("from_number")?;
        let field_5 = fields.optional("from_release_id")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.optional("reason")?;
        let field_8 = fields.required("release_id")?;
        let field_9 = fields.optional("release_number")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            at: field_1,
            by: field_2,
            environment: field_3,
            from_number: field_4,
            from_release_id: field_5,
            id: field_6,
            reason: field_7,
            release_id: field_8,
            release_number: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PinLedgerRow {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "by", &self.by)?;
        out.put("environment", &self.environment)?;
        crate::models::codec::put_some(out, "from_number", &self.from_number)?;
        crate::models::codec::put_some(out, "from_release_id", &self.from_release_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("release_id", &self.release_id)?;
        crate::models::codec::put_some(out, "release_number", &self.release_number)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PinLedgerRow {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PinLedgerRow {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
